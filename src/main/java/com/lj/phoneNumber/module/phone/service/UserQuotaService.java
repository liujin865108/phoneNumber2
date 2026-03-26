package com.lj.phoneNumber.module.phone.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.phoneNumber.module.phone.entity.UserQuota;

public interface UserQuotaService extends IService<UserQuota> {
    /**
     * 获取或创建当日限额记录
     */
    UserQuota getOrCreate(Long userId);

    /**
     * 增加已用次数
     */
    void addUsedCount(Long userId, Integer count);
}