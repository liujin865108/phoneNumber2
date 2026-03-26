package com.lj.phoneNumber.module.phone.controller;

import cn.hutool.core.util.RandomUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.lj.phoneNumber.common.utils.R;
import com.lj.phoneNumber.module.phone.entity.SmsCode;
import com.lj.phoneNumber.module.phone.mapper.SmsCodeMapper;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.time.LocalDateTime;

/**
 * 短信验证码控制器
 */
@RestController
@RequestMapping("/sms")
public class SmsController {

    @Resource
    private SmsCodeMapper smsCodeMapper;

    /**
     * 发送验证码
     */
    @PostMapping("/send")
    public R sendCode(@RequestParam String phone) {
        try {
            // 1. 生成6位验证码
            String code = RandomUtil.randomNumbers(6);

            // 2. 模拟发送短信（真实环境替换为阿里云/腾讯云短信API）
            System.out.println("向手机号【" + phone + "】发送验证码：" + code);

            // 3. 保存验证码（5分钟过期）
            SmsCode smsCode = new SmsCode();
            smsCode.setPhone(phone);
            smsCode.setCode(code);
            smsCode.setExpireTime(LocalDateTime.now().plusMinutes(5));

            // 先删除旧验证码
            smsCodeMapper.delete(new LambdaQueryWrapper<SmsCode>()
                    .eq(SmsCode::getPhone, phone));
            // 保存新验证码
            smsCodeMapper.insert(smsCode);

            return R.error("验证码发送成功");
        } catch (Exception e) {
            return R.error("验证码发送失败：" + e.getMessage());
        }
    }
}