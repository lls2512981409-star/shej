package com.livestock.modules.breeding.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("breed_growth")
public class BreedGrowth extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long livestockId;

    private Long batchId;

    private LocalDate recordDate;

    private BigDecimal weight;

    private BigDecimal bodyLength;

    private String healthStatus;

    private Long recorderId;
}
