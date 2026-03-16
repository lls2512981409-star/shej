package com.livestock.modules.breeding.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.breeding.entity.BreedBatch;

public interface BreedBatchService extends IService<BreedBatch> {

    IPage<BreedBatch> pageList(Integer pageNum, Integer pageSize,
                               String batchNo, Long farmId, String species, String status);
}
