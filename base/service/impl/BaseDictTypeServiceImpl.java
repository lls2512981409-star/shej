package com.livestock.modules.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.base.entity.BaseDictType;
import com.livestock.modules.base.mapper.BaseDictTypeMapper;
import com.livestock.modules.base.service.BaseDictTypeService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BaseDictTypeServiceImpl extends ServiceImpl<BaseDictTypeMapper, BaseDictType> implements BaseDictTypeService {

    @Override
    public IPage<BaseDictType> pageList(Integer pageNum, Integer pageSize, String dictName) {
        LambdaQueryWrapper<BaseDictType> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(dictName), BaseDictType::getDictName, dictName)
                .orderByDesc(BaseDictType::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
