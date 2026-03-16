package com.livestock.modules.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.livestock.modules.base.entity.BaseEmployee;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BaseEmployeeMapper extends BaseMapper<BaseEmployee> {
}
