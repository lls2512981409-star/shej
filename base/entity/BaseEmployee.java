package com.livestock.modules.base.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.livestock.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_employee")
public class BaseEmployee extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String empName;

    private String gender;

    private String phone;

    private String idCard;

    private String position;

    private Long farmId;

    private Long userId;

    private Integer status;

    private LocalDate entryDate;
}
