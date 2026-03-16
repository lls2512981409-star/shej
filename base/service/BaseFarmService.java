package com.livestock.modules.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.base.entity.BaseFarm;

public interface BaseFarmService extends IService<BaseFarm> {

    IPage<BaseFarm> pageList(Integer pageNum, Integer pageSize, String farmName, String breedCategory, Integer status);
}
