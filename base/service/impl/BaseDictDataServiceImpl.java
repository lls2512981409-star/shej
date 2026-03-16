package com.livestock.modules.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.base.entity.BaseDictData;
import com.livestock.modules.base.entity.BaseDictType;
import com.livestock.modules.base.mapper.BaseDictDataMapper;
import com.livestock.modules.base.mapper.BaseDictTypeMapper;
import com.livestock.modules.base.service.BaseDictDataService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class BaseDictDataServiceImpl extends ServiceImpl<BaseDictDataMapper, BaseDictData> implements BaseDictDataService {

    @Resource
    private BaseDictTypeMapper dictTypeMapper;

    @Override
    public IPage<BaseDictData> pageList(Integer pageNum, Integer pageSize, Long dictTypeId) {
        LambdaQueryWrapper<BaseDictData> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(dictTypeId != null, BaseDictData::getDictTypeId, dictTypeId)
                .orderByAsc(BaseDictData::getSort);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }

    @Override
    public List<BaseDictData> listByDictCode(String dictCode) {
        LambdaQueryWrapper<BaseDictType> typeWrapper = new LambdaQueryWrapper<>();
        typeWrapper.eq(BaseDictType::getDictCode, dictCode);
        BaseDictType dictType = dictTypeMapper.selectOne(typeWrapper);
        if (dictType == null) {
            return Collections.emptyList();
        }
        LambdaQueryWrapper<BaseDictData> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BaseDictData::getDictTypeId, dictType.getId())
                .eq(BaseDictData::getStatus, 1)
                .orderByAsc(BaseDictData::getSort);
        return list(wrapper);
    }
}
