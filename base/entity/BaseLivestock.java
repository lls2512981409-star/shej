package com.livestock.modules.base.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_livestock")
public class BaseLivestock extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String earTag;

    private Long batchId;

    private String breed;

    private String species;

    private Long farmId;

    private LocalDateTime entryTime;

    private BigDecimal initialWeight;

    private String source;

    private String status = "在栏";
}
