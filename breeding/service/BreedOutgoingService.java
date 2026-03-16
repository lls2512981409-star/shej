package com.livestock.modules.breeding.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.breeding.entity.BreedOutgoing;

import java.time.LocalDate;

public interface BreedOutgoingService extends IService<BreedOutgoing> {

    IPage<BreedOutgoing> pageList(Integer pageNum, Integer pageSize,
                                  Long batchId, String earTag,
                                  LocalDate outDateStart, LocalDate outDateEnd);
}
