package com.livestock.modules.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.base.entity.BaseFarm;
import com.livestock.modules.base.mapper.BaseFarmMapper;
import com.livestock.modules.base.service.BaseFarmService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BaseFarmServiceImpl extends ServiceImpl<BaseFarmMapper, BaseFarm> implements BaseFarmService {

    @Override
    public IPage<BaseFarm> pageList(Integer pageNum, Integer pageSize, String farmName, String breedCategory, Integer status) {
        LambdaQueryWrapper<BaseFarm> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(farmName), BaseFarm::getFarmName, farmName)
                .eq(StringUtils.hasText(breedCategory), BaseFarm::getBreedCategory, breedCategory)
                .eq(status != null, BaseFarm::getStatus, status)
                .orderByDesc(BaseFarm::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
