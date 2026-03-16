package com.livestock.modules.epidemic.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.epidemic.entity.EpiAntibody;

public interface EpiAntibodyService extends IService<EpiAntibody> {

    IPage<EpiAntibody> pageList(Integer pageNum, Integer pageSize,
                                Long batchId, String testItem);
}
