package com.livestock.modules.base.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.livestock.modules.base.entity.BaseEmployee;

public interface BaseEmployeeService extends IService<BaseEmployee> {

    IPage<BaseEmployee> pageList(Integer pageNum, Integer pageSize, String empName, String position,
                                 String phone, Integer status);
}
