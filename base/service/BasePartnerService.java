package com.livestock.modules.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.base.entity.BasePartner;

public interface BasePartnerService extends IService<BasePartner> {

    IPage<BasePartner> pageList(Integer pageNum, Integer pageSize, String partnerName, String partnerType,
                                String category, Integer status);
}
