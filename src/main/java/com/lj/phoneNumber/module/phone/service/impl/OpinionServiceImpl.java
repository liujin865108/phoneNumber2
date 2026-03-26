package com.lj.phoneNumber.module.phone.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.phoneNumber.common.utils.PageUtils;
import com.lj.phoneNumber.common.utils.Query;
import com.lj.phoneNumber.module.phone.entity.Opinion;
import com.lj.phoneNumber.module.phone.mapper.OpinionMapper;
import com.lj.phoneNumber.module.phone.service.OpinionService;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class OpinionServiceImpl extends ServiceImpl<OpinionMapper, Opinion> implements OpinionService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		IPage<Opinion> page = this.page(
                new Query<Opinion>().getPage(params),
                new QueryWrapper<Opinion>()
                .orderByDesc("id")
        );
        return new PageUtils(page);
	}

	@Override
	public void saveOpinion(String opinion) {
		if(!StringUtils.isEmpty(opinion)) {
			Opinion op=new Opinion();
			op.setCdt(LocalDateTime.now());
			op.setOpinion(opinion);
			this.save(op);
		}
	}

}
