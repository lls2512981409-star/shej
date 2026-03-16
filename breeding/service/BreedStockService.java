package com.livestock.modules.breeding.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.breeding.entity.BreedStock;

import java.time.LocalDate;

public interface BreedStockService extends IService<BreedStock> {

    IPage<BreedStock> pageList(Integer pageNum, Integer pageSize,
                               Long batchId, Long farmId, LocalDate snapshotDate);
}
