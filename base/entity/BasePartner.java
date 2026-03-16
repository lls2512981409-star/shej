package com.livestock.modules.base.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_partner")
public class BasePartner extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String partnerName;

    private String partnerType;

    private String category;

    private String contact;

    private String phone;

    private String address;

    private String creditLevel;

    private String settlementType;

    private Integer status;
}
