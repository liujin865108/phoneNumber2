package com.lj.phoneNumber.module.phone.service;


import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lj.phoneNumber.common.utils.PageUtils;
import com.lj.phoneNumber.module.phone.entity.MobileNumber;

public interface MobileNumberService extends IService<MobileNumber> {
	PageUtils queryPage(Map<String, Object> params);
	List<String> saveMobileNumber(String content);
}