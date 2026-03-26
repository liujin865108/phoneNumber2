package com.lj.phoneNumber.module.phone.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.phoneNumber.module.phone.entity.User;

public interface UserService extends IService<User> {
    /**
     * 根据手机号获取用户
     */
    User getByPhone(String phone);

    /**
     * 注册新用户
     */
    User register(String phone);
}