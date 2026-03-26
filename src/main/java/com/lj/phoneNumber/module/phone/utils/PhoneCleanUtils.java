package com.lj.phoneNumber.module.phone.utils;

import java.util.regex.Pattern;

/**
 * 手机号清洗核心工具
 */
public class PhoneCleanUtils {

    // 手机号正则（11位数字，1开头）
    private static final Pattern PHONE_PATTERN = Pattern.compile("1[3-9]\\d{9}");

    /**
     * 清洗手机号：去除所有非数字字符，提取11位有效手机号
     */
    public static String cleanPhone(String rawPhone) {
        if (rawPhone == null || rawPhone.trim().isEmpty()) {
            return null;
        }

        // 第一步：去除所有非数字字符（保留0-9）
        String pureNum = rawPhone.replaceAll("[^0-9]", "");

        // 第二步：处理86/086前缀
        if (pureNum.startsWith("86")) {
            pureNum = pureNum.substring(2);
        } else if (pureNum.startsWith("086")) {
            pureNum = pureNum.substring(3);
        }
        if(pureNum.length()!=11)
        	return null;
        // 第三步：提取11位有效手机号
//        Matcher matcher = PHONE_PATTERN.matcher(pureNum);
//        if (matcher.find()) {
//            return matcher.group();
//        }

        // 无有效手机号
        return pureNum;
    }

    /**
     * 验证是否为有效手机号
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }
}