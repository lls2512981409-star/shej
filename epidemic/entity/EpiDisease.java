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
@TableName("epi_disease")
public class EpiDisease extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long livestockId;

    private String earTag;

    private Long batchId;

    private LocalDate onsetDate;

    private String symptoms;

    private String diagnosis;

    private String treatment;

    private String drugName;

    private String drugDose;

    private String cureStatus;

    private Long doctorId;
}
