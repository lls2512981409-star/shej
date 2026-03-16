package com.livestock.modules.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.base.entity.BaseLivestock;

public interface BaseLivestockService extends IService<BaseLivestock> {

    IPage<BaseLivestock> pageList(Integer pageNum, Integer pageSize, String earTag, String species, String breed,
                                  Long batchId, Long farmId, String status);
}
