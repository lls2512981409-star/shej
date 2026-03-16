package com.livestock.modules.epidemic.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("epi_disinfect")
public class EpiDisinfect extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long farmId;

    private String type;

    private String drugName;

    private String method;

    private LocalDate recordDate;

    private Long operatorId;

    private String remark;
}
