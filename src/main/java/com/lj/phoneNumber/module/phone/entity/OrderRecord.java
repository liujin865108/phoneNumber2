package com.lj.phoneNumber.module.phone.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 清洗订单记录
 */
@Data
@TableName("order_record")
public class OrderRecord {
    @TableId(type = IdType.AUTO)
    private Long id;            // ID
    private Long userId;        // 用户ID
    private String filename;    // 文件名
    private Integer total;      // 总订单数
    private Integer success;    // 成功数
    private Integer fail;       // 失败数
    private LocalDateTime createTime; // 创建时间
}