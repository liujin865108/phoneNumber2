package com.lj.phoneNumber.module.phone.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.phoneNumber.common.utils.PageUtils;
import com.lj.phoneNumber.common.utils.Query;
import com.lj.phoneNumber.module.phone.entity.MobileNumber;
import com.lj.phoneNumber.module.phone.mapper.MobileNumberMapper;
import com.lj.phoneNumber.module.phone.service.MobileNumberService;
import com.lj.phoneNumber.module.phone.utils.PhoneExtractor;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class MobileNumberServiceImpl extends ServiceImpl<MobileNumberMapper, MobileNumber> implements MobileNumberService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		IPage<MobileNumber> page = this.page(
                new Query<MobileNumber>().getPage(params),
                new QueryWrapper<MobileNumber>()
                .orderByDesc("id")
        );
        return new PageUtils(page);
	}

	@Override
	public List<String> saveMobileNumber(String content) {
		List<String> list=PhoneExtractor.extractPhones(content);
		String result = String.join(",", list);
		MobileNumber mobile=new MobileNumber();
		mobile.setCdt(LocalDateTime.now());
		mobile.setContent(content);
		mobile.setClean_content(result);
		this.save(mobile);
		return list;
	}

}
