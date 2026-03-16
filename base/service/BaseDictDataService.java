package com.livestock.modules.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.base.entity.BaseDictData;

import java.util.List;

public interface BaseDictDataService extends IService<BaseDictData> {

    IPage<BaseDictData> pageList(Integer pageNum, Integer pageSize, Long dictTypeId);

    List<BaseDictData> listByDictCode(String dictCode);
}
