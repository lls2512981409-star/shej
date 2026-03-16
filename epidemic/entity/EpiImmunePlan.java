package com.livestock.modules.epidemic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("epi_immune_plan")
public class EpiImmunePlan extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String species;

    private String stage;

    private String vaccineType;

    private Integer immuneDay;

    private String dose;

    private String remark;
}
