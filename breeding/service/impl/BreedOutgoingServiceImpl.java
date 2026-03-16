package com.livestock.modules.breeding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.breeding.entity.BreedOutgoing;
import com.livestock.modules.breeding.mapper.BreedOutgoingMapper;
import com.livestock.modules.breeding.service.BreedOutgoingService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDate;

@Service
public class BreedOutgoingServiceImpl extends ServiceImpl<BreedOutgoingMapper, BreedOutgoing> implements BreedOutgoingService {

    @Override
    public IPage<BreedOutgoing> pageList(Integer pageNum, Integer pageSize,
                                         Long batchId, String earTag,
                                         LocalDate outDateStart, LocalDate outDateEnd) {
        LambdaQueryWrapper<BreedOutgoing> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(batchId != null, BreedOutgoing::getBatchId, batchId)
                .like(StringUtils.hasText(earTag), BreedOutgoing::getEarTag, earTag)
                .ge(outDateStart != null, BreedOutgoing::getOutDate, outDateStart)
                .le(outDateEnd != null, BreedOutgoing::getOutDate, outDateEnd)
                .orderByDesc(BreedOutgoing::getOutDate);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
