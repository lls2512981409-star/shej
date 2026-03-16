package com.livestock.modules.breeding.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("breed_batch")
public class BreedBatch extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String batchNo;

    private Long farmId;

    private String species;

    private String breed;

    private LocalDate entryDate;

    private LocalDate plannedOutDate;

    private Integer quantity;

    private String status;
}
