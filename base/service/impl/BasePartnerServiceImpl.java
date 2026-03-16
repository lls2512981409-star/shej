package com.livestock.modules.base.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.livestock.modules.base.entity.BasePartner;
import com.livestock.modules.base.mapper.BasePartnerMapper;
import com.livestock.modules.base.service.BasePartnerService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class BasePartnerServiceImpl extends ServiceImpl<BasePartnerMapper, BasePartner> implements BasePartnerService {

    @Override
    public IPage<BasePartner> pageList(Integer pageNum, Integer pageSize, String partnerName, String partnerType,
                                       String category, Integer status) {
        LambdaQueryWrapper<BasePartner> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasText(partnerName), BasePartner::getPartnerName, partnerName)
                .eq(StringUtils.hasText(partnerType), BasePartner::getPartnerType, partnerType)
                .eq(StringUtils.hasText(category), BasePartner::getCategory, category)
                .eq(status != null, BasePartner::getStatus, status)
                .orderByDesc(BasePartner::getCreateTime);
        return page(new Page<>(pageNum, pageSize), wrapper);
    }
}
