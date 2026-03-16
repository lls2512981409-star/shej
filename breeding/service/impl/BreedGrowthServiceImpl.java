package com.livestock.modules.breeding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.breeding.entity.BreedGrowth;
import com.livestock.modules.breeding.mapper.BreedGrowthMapper;
import com.livestock.modules.breeding.service.BreedGrowthService;
import org.springframework.stereotype.Service;

@Service
public class BreedGrowthServiceImpl extends ServiceImpl<BreedGrowthMapper, BreedGrowth> implements BreedGrowthService {

    @Override
    public IPage<BreedGrowth> pageList(Integer pageNum, Integer pageSize,
                                       Long batchId, Long livestockId) {
        LambdaQueryWrapper<BreedGrowth> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(batchId != null, BreedGrowth::getBatchId, batchId)
                .eq(livestockId != null, BreedGrowth::getLivestockId, livestockId)
                .orderByDesc(BreedGrowth::getRecordDate);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
