package com.lj.phoneNumber.module.phone.controller;

import com.lj.phoneNumber.common.utils.PageUtils;
import com.lj.phoneNumber.common.utils.R;
import com.lj.phoneNumber.module.phone.service.OpinionService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.util.Map;

/**
 * 订单清洗控制器
 */
@RestController
@RequestMapping("/bus/orders/opinions")
public class OpinionController {

    @Resource
    private OpinionService opinionService;

	@GetMapping("/list")
    public R list(@RequestParam Map<String, Object> params) throws Exception{
    	R r=R.ok();
        PageUtils page = opinionService.queryPage(params);
        return r.put("page", page);
    }
    
    /***
	 * 保存意见
	 */
    @PostMapping("/saveOpinion")
    public R saveOpinion(@RequestParam("opinion") String opinion) throws Exception{
    	opinionService.saveOpinion(opinion);
        return R.ok();
    }
    
}
