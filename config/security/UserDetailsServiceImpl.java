package com.livestock.config.security;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.livestock.common.exception.BusinessException;
import com.livestock.modules.system.entity.SysMenu;
import com.livestock.modules.system.entity.SysUser;
import com.livestock.modules.system.mapper.SysMenuMapper;
import com.livestock.modules.system.mapper.SysRoleMapper;
import com.livestock.modules.system.mapper.SysUserMapper;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Resource
    private SysUserMapper userMapper;
    @Resource
    private SysRoleMapper roleMapper;
    @Resource
    private SysMenuMapper menuMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = userMapper.selectOne(
                new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在: " + username);
        }
        if (user.getStatus() != null && user.getStatus() == 1) {
            throw new BusinessException("用户已被禁用");
        }
        Set<String> roleKeys = new HashSet<>(roleMapper.selectRoleKeysByUserId(user.getId()));
        Set<String> permissions;
        if (roleKeys.contains("admin")) {
            List<SysMenu> allMenus = menuMapper.selectList(
                    new LambdaQueryWrapper<SysMenu>().isNotNull(SysMenu::getPerms).ne(SysMenu::getPerms, ""));
            permissions = allMenus.stream()
                    .map(SysMenu::getPerms)
                    .filter(StringUtils::hasText)
                    .collect(Collectors.toSet());
            permissions.add("*:*:*");
        } else {
            permissions = new HashSet<>(menuMapper.selectPermsByUserId(user.getId()));
        }
        return new LoginUser(user, permissions, roleKeys);
    }
}
