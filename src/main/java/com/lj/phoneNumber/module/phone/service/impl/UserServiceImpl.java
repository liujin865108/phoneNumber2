package com.lj.phoneNumber.module.phone.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.phoneNumber.module.phone.entity.User;
import com.lj.phoneNumber.module.phone.mapper.UserMapper;
import com.lj.phoneNumber.module.phone.service.UserService;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User getByPhone(String phone) {
        return baseMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getPhone, phone));
    }

    @Override
    public User register(String phone) {
        User user = new User();
        user.setPhone(phone);
        user.setNickname("用户" + phone.substring(7));
        user.setVipType(0); // 默认免费版
        user.setVipExpire(null);
        user.setCreateTime(LocalDateTime.now());
        baseMapper.insert(user);
        return user;
    }
}