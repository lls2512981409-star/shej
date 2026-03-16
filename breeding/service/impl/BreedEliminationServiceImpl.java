package com.livestock.modules.breeding.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.breeding.entity.BreedElimination;
import com.livestock.modules.breeding.mapper.BreedEliminationMapper;
import com.livestock.modules.breeding.service.BreedEliminationService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BreedEliminationServiceImpl extends ServiceImpl<BreedEliminationMapper, BreedElimination> implements BreedEliminationService {

    @Override
    public IPage<BreedElimination> pageList(Integer pageNum, Integer pageSize,
                                            Long batchId, String earTag) {
        LambdaQueryWrapper<BreedElimination> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(batchId != null, BreedElimination::getBatchId, batchId)
                .like(StringUtils.hasText(earTag), BreedElimination::getEarTag, earTag)
                .orderByDesc(BreedElimination::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
