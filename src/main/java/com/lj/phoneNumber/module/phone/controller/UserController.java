package com.lj.phoneNumber.module.phone.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.lj.phoneNumber.common.utils.R;
import com.lj.phoneNumber.config.JwtUtils;
import com.lj.phoneNumber.module.phone.entity.PackageEntity;
import com.lj.phoneNumber.module.phone.entity.SmsCode;
import com.lj.phoneNumber.module.phone.entity.User;
import com.lj.phoneNumber.module.phone.entity.UserQuota;
import com.lj.phoneNumber.module.phone.mapper.PackageMapper;
import com.lj.phoneNumber.module.phone.mapper.SmsCodeMapper;
import com.lj.phoneNumber.module.phone.service.UserQuotaService;
import com.lj.phoneNumber.module.phone.service.UserService;

import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    @Resource
    private SmsCodeMapper smsCodeMapper;

    @Resource
    private JwtUtils jwtUtils;

    @Resource
    private UserQuotaService userQuotaService;

    @Resource
    private PackageMapper packageMapper;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public R login(@RequestParam String phone, @RequestParam String code) {
        // 1. 校验验证码
        SmsCode smsCode = smsCodeMapper.selectOne(new LambdaQueryWrapper<SmsCode>()
                .eq(SmsCode::getPhone, phone)
                .eq(SmsCode::getCode, code));

        if (smsCode == null) {
            return R.error("验证码错误");
        }

        // 2. 校验验证码是否过期
        if (smsCode.getExpireTime().isBefore(LocalDateTime.now())) {
            return R.error("验证码已过期");
        }

        // 3. 获取/创建用户
        User user = userService.getByPhone(phone);
        if (user == null) {
            user = userService.register(phone);
        }

        // 4. 生成JWT token
        String token = jwtUtils.generateToken(user.getId(), phone);

        return R.ok().put("token", token);
    }

    /**
     * 获取用户信息
     */
    @GetMapping("/info")
    public R getUserInfo(@RequestHeader String token) {
        try {
            // 1. 解析token获取用户ID
            Long userId = jwtUtils.getUserIdFromToken(token);
            User user = userService.getById(userId);

            // 2. 获取用户套餐
            PackageEntity pkg = packageMapper.selectById(user.getVipType() + 1);
            if (pkg == null) {
                pkg = packageMapper.selectById(1); // 默认免费版
            }

            // 3. 获取今日使用情况
            UserQuota quota = userQuotaService.getOrCreate(userId);

            // 4. 组装返回数据
            Map<String, Object> result = new HashMap<>();
            result.put("userId", userId);
            result.put("phone", user.getPhone());
            result.put("nickname", user.getNickname());
            result.put("vipType", user.getVipType());
            result.put("vipName", pkg.getName());
            result.put("vipExpire", user.getVipExpire());
            result.put("dailyLimit", pkg.getDailyLimit());
            result.put("usedCount", quota.getUsedCount());
            result.put("remainCount", pkg.getDailyLimit() - quota.getUsedCount());

            return R.ok().put("result", result);
        } catch (Exception e) {
            return R.error("获取用户信息失败：" + e.getMessage());
        }
    }

    /**
     * 获取会员套餐列表
     */
    @GetMapping("/packages")
    public R getPackages() {
        return R.ok().put("packages", packageMapper.selectList(null));
    }
}
