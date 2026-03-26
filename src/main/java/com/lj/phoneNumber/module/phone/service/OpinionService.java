package com.lj.phoneNumber.module.phone.service;


import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.phoneNumber.common.utils.PageUtils;
import com.lj.phoneNumber.module.phone.entity.Opinion;

public interface OpinionService extends IService<Opinion> {
	PageUtils queryPage(Map<String, Object> params);
    void saveOpinion(String opinion);
}