package com.livestock.modules.breeding.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.breeding.entity.BreedGrowth;

public interface BreedGrowthService extends IService<BreedGrowth> {

    IPage<BreedGrowth> pageList(Integer pageNum, Integer pageSize,
                                Long batchId, Long livestockId);
}
