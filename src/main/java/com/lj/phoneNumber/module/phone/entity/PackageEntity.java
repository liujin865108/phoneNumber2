package com.lj.phoneNumber.module.phone.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 会员套餐
 */
@Data
@TableName("package")
public class PackageEntity {
    @TableId(type = IdType.AUTO)
    private Integer id;         // 套餐ID
    private String name;        // 套餐名称
    private BigDecimal price;   // 价格
    private Integer dailyLimit; // 每日限额
    private Integer days;       // 有效期（天）
}