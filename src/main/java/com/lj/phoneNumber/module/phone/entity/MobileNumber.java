package com.lj.phoneNumber.module.phone.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 手机号码提取
 */
@Data
@TableName("order_mobile_number")
public class MobileNumber {
    @TableId(type = IdType.AUTO)
    private Long id;   
    private String content;//原始文本
    private String clean_content;//提取的结果
    private LocalDateTime cdt; // 创建时间
}