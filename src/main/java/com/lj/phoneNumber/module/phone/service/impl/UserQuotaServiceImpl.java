package com.lj.phoneNumber.module.phone.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.phoneNumber.module.phone.entity.UserQuota;
import com.lj.phoneNumber.module.phone.mapper.UserQuotaMapper;
import com.lj.phoneNumber.module.phone.service.UserQuotaService;

import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class UserQuotaServiceImpl extends ServiceImpl<UserQuotaMapper, UserQuota> implements UserQuotaService {

    @Override
    public UserQuota getOrCreate(Long userId) {
        LocalDate today = LocalDate.now();
        // 查询今日记录
        UserQuota quota = baseMapper.selectOne(new LambdaQueryWrapper<UserQuota>()
                .eq(UserQuota::getUserId, userId)
                .eq(UserQuota::getDate, today));

        // 不存在则创建
        if (quota == null) {
            quota = new UserQuota();
            quota.setUserId(userId);
            quota.setDate(today);
            quota.setUsedCount(0);
            baseMapper.insert(quota);
        }
        return quota;
    }

    @Override
    public void addUsedCount(Long userId, Integer count) {
        UserQuota quota = getOrCreate(userId);
        quota.setUsedCount(quota.getUsedCount() + count);
        baseMapper.updateById(quota);
    }
}
