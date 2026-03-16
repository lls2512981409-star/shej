package com.livestock.modules.base.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.livestock.modules.base.entity.BaseLivestock;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BaseLivestockMapper extends BaseMapper<BaseLivestock> {
}
