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
@TableName("epi_immune")
public class EpiImmune extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private Long livestockId;

    private Long batchId;

    private String earTag;

    private String vaccineType;

    private String dose;

    private LocalDate immuneDate;

    private LocalDate nextImmuneDate;

    private Long operatorId;

    private String result;

    private String remark;
}
