package com.livestock.modules.base.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_dict_type")
public class BaseDictType extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String dictName;

    private String dictCode;

    private Integer status;

    private String remark;
}
