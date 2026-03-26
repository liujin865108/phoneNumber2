package com.lj.phoneNumber.module.phone.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户表
 */
@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;                // 用户ID
    private String phone;           // 手机号
    private String nickname;        // 昵称
    private Integer vipType;        // 会员类型：0免费 1基础 2高级 3团长
    private LocalDateTime vipExpire;// 会员过期时间
    private LocalDateTime createTime; // 创建时间
}
