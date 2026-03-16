package com.livestock.modules.breeding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.breeding.entity.BreedFeed;
import com.livestock.modules.breeding.mapper.BreedFeedMapper;
import com.livestock.modules.breeding.service.BreedFeedService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BreedFeedServiceImpl extends ServiceImpl<BreedFeedMapper, BreedFeed> implements BreedFeedService {

    @Override
    public IPage<BreedFeed> pageList(Integer pageNum, Integer pageSize,
                                     Long batchId, LocalDate feedDateStart, LocalDate feedDateEnd) {
        LambdaQueryWrapper<BreedFeed> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(batchId != null, BreedFeed::getBatchId, batchId)
                .ge(feedDateStart != null, BreedFeed::getFeedDate, feedDateStart)
                .le(feedDateEnd != null, BreedFeed::getFeedDate, feedDateEnd)
                .orderByDesc(BreedFeed::getFeedDate);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
