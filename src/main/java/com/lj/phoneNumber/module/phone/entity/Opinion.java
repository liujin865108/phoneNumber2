package com.lj.phoneNumber.module.phone.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 意见
 */
@Data
@TableName("order_opinion")
public class Opinion {
    @TableId(type = IdType.AUTO)
    private Long id;   
    private String opinion;// 意见
    private LocalDateTime cdt; // 创建时间
}