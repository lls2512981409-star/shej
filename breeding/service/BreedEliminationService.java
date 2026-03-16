package com.livestock.modules.breeding.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.breeding.entity.BreedElimination;

public interface BreedEliminationService extends IService<BreedElimination> {

    IPage<BreedElimination> pageList(Integer pageNum, Integer pageSize,
                                     Long batchId, String earTag);
}
