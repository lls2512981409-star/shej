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
@TableName("breed_outgoing")
public class BreedOutgoing extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long batchId;

    private Long livestockId;

    private String earTag;

    private LocalDate outDate;

    private BigDecimal outWeight;

    private Integer outQuantity;

    private Long buyerId;

    private BigDecimal unitPrice;

    private BigDecimal totalPrice;

    private Long operatorId;
}
