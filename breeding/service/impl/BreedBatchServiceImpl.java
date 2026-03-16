package com.livestock.modules.breeding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.breeding.entity.BreedBatch;
import com.livestock.modules.breeding.mapper.BreedBatchMapper;
import com.livestock.modules.breeding.service.BreedBatchService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BreedBatchServiceImpl extends ServiceImpl<BreedBatchMapper, BreedBatch> implements BreedBatchService {

    @Override
    public IPage<BreedBatch> pageList(Integer pageNum, Integer pageSize,
                                      String batchNo, Long farmId, String species, String status) {
        LambdaQueryWrapper<BreedBatch> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(batchNo), BreedBatch::getBatchNo, batchNo)
                .eq(farmId != null, BreedBatch::getFarmId, farmId)
                .eq(StringUtils.hasText(species), BreedBatch::getSpecies, species)
                .eq(StringUtils.hasText(status), BreedBatch::getStatus, status)
                .orderByDesc(BreedBatch::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
