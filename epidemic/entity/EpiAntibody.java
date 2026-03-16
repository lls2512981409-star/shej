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
@TableName("epi_antibody")
public class EpiAntibody extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long livestockId;

    private Long batchId;

    private LocalDate testDate;

    private String testItem;

    private String result;

    private String standardLevel;

    private Integer isQualified;

    private String remark;
}
