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
@TableName("breed_elimination")
public class BreedElimination extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long livestockId;

    private String earTag;

    private Long batchId;

    private String reason;

    private String disposalMethod;

    private LocalDate disposalDate;

    private Long operatorId;

    private String imageUrl;
}
