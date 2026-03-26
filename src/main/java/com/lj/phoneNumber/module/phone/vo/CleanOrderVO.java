package com.lj.phoneNumber.module.phone.vo;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * 清洗后订单导出VO
 */
@Data
public class CleanOrderVO {
    @ExcelProperty(value="订单编号",index = 0)
    private String orderNo;     // 订单编号

    @ExcelProperty(value="买家姓名",index = 1)
    private String buyerName;   // 买家名称
    
    @ExcelProperty(value="买家手机号",index = 2)
    private String cleanPhone;  // 清洗后手机号
    
    @ExcelProperty(value="原始号码",index = 3)
    private String rawPhone;    // 原始手机号

    @ExcelProperty(value="收货地址",index = 4)
    private String address;    // 收货地址
    
    private Boolean status;//手机号码是否有效  true-有效 false-无线

}