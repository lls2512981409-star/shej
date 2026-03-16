package com.livestock.modules.breeding.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.breeding.entity.BreedFeed;

import java.time.LocalDate;

public interface BreedFeedService extends IService<BreedFeed> {

    IPage<BreedFeed> pageList(Integer pageNum, Integer pageSize,
                              Long batchId, LocalDate feedDateStart, LocalDate feedDateEnd);
}
