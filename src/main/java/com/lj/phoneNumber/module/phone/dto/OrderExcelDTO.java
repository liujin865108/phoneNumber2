package com.lj.phoneNumber.module.phone.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 订单Excel导入DTO
 */
@Data
public class OrderExcelDTO {
    @ExcelProperty(index = 0)
    private String orderNo;     // 订单编号
    @ExcelProperty(index = 1)
    private String buyerName;   // 买家名称
    @ExcelProperty(index = 2)
    private String rawPhone;    // 原始手机号
    @ExcelProperty(index = 3)
    private String address;     // 收货地址
}