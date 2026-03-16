package com.livestock.modules.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.base.entity.BaseEmployee;
import com.livestock.modules.base.mapper.BaseEmployeeMapper;
import com.livestock.modules.base.service.BaseEmployeeService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BaseEmployeeServiceImpl extends ServiceImpl<BaseEmployeeMapper, BaseEmployee> implements BaseEmployeeService {

    @Override
    public IPage<BaseEmployee> pageList(Integer pageNum, Integer pageSize, String empName, String position,
                                        String phone, Integer status) {
        LambdaQueryWrapper<BaseEmployee> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(empName), BaseEmployee::getEmpName, empName)
                .eq(StringUtils.hasText(position), BaseEmployee::getPosition, position)
                .like(StringUtils.hasText(phone), BaseEmployee::getPhone, phone)
                .eq(status != null, BaseEmployee::getStatus, status)
                .orderByDesc(BaseEmployee::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
