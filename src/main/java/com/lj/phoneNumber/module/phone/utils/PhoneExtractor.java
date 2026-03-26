package com.lj.phoneNumber.module.phone.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 从杂乱文本中提取 11 位手机号码
 */
public class PhoneExtractor {

    // 匹配 11 位手机号（1开头，第二位 3-9）
    private static final Pattern PHONE_PATTERN = Pattern.compile("1[3-9]\\d{9}");

    /**
     * 从杂乱文本中提取所有 11 位手机号
     */
    public static List<String> extractPhones(String messyText) {
        List<String> phones = new ArrayList<>();
        if (messyText == null || messyText.length()==0) {
            return phones;
        }

        // 第一步：先把所有非数字、非字母的字符去掉（只留数字）
        String onlyDigits = messyText.replaceAll("[^0-9]", "");

        // 第二步：从纯数字串中匹配所有 11 位手机号
        Matcher matcher = PHONE_PATTERN.matcher(onlyDigits);
        while (matcher.find()) {
            String phone = matcher.group();
            if (!phones.contains(phone)) { // 去重
                phones.add(phone);
            }
        }

        return phones;
    }

    // 测试
    public static void main(String[] args) {
        String text = "用户1：张三 电话:1381[23456]78，备用：139_8888/7777；另一个号码是+86137**66665555，还有+086136-9999-0000";

        List<String> phones = extractPhones(text);
        System.out.println(phones);
        // 输出：[13812345678, 13988887777, 13766665555, 13699990000]
    }
    
}