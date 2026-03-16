package com.livestock.modules.base.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_farm")
public class BaseFarm extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String farmName;

    private String address;

    private String breedCategory;

    private Integer scale;

    private String contact;

    private Integer status;

    private String remark;
}
