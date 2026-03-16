package com.livestock.modules.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.base.entity.BaseDictType;

public interface BaseDictTypeService extends IService<BaseDictType> {

    IPage<BaseDictType> pageList(Integer pageNum, Integer pageSize, String dictName);
}
