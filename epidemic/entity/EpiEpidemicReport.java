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
@TableName("epi_epidemic_report")
public class EpiEpidemicReport extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long farmId;

    private Long batchId;

    private LocalDate reportDate;

    private String scope;

    private String symptoms;

    private String measure;

    private Long reporterId;

    private String status;
}
