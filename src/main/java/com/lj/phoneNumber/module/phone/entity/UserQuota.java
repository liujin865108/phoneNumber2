package com.lj.phoneNumber.module.phone.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;

/**
 * 用户每日使用限额
 */
@Data
@TableName("user_quota")
public class UserQuota {
    @TableId(type = IdType.AUTO)
    private Long id;            // ID
    private Long userId;        // 用户ID
    private LocalDate date;     // 日期
    private Integer usedCount;  // 已用次数
}