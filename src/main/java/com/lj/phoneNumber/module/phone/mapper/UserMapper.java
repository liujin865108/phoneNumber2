package com.lj.phoneNumber.module.phone.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lj.phoneNumber.module.phone.entity.User;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}