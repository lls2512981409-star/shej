package com.livestock.modules.breeding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.breeding.entity.BreedStock;
import com.livestock.modules.breeding.mapper.BreedStockMapper;
import com.livestock.modules.breeding.service.BreedStockService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BreedStockServiceImpl extends ServiceImpl<BreedStockMapper, BreedStock> implements BreedStockService {

    @Override
    public IPage<BreedStock> pageList(Integer pageNum, Integer pageSize,
                                      Long batchId, Long farmId, LocalDate snapshotDate) {
        LambdaQueryWrapper<BreedStock> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(batchId != null, BreedStock::getBatchId, batchId)
                .eq(farmId != null, BreedStock::getFarmId, farmId)
                .eq(snapshotDate != null, BreedStock::getSnapshotDate, snapshotDate)
                .orderByDesc(BreedStock::getSnapshotDate);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
