package com.livestock.modules.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.base.entity.BaseLivestock;
import com.livestock.modules.base.mapper.BaseLivestockMapper;
import com.livestock.modules.base.service.BaseLivestockService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BaseLivestockServiceImpl extends ServiceImpl<BaseLivestockMapper, BaseLivestock> implements BaseLivestockService {

    @Override
    public IPage<BaseLivestock> pageList(Integer pageNum, Integer pageSize, String earTag, String species, String breed,
                                         Long batchId, Long farmId, String status) {
        LambdaQueryWrapper<BaseLivestock> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(earTag), BaseLivestock::getEarTag, earTag)
                .eq(StringUtils.hasText(species), BaseLivestock::getSpecies, species)
                .like(StringUtils.hasText(breed), BaseLivestock::getBreed, breed)
                .eq(batchId != null, BaseLivestock::getBatchId, batchId)
                .eq(farmId != null, BaseLivestock::getFarmId, farmId)
                .eq(StringUtils.hasText(status), BaseLivestock::getStatus, status)
                .orderByDesc(BaseLivestock::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
