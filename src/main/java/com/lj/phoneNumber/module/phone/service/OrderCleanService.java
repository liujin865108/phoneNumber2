package com.lj.phoneNumber.module.phone.service;

import org.springframework.web.multipart.MultipartFile;

import com.lj.phoneNumber.common.utils.R;
import com.lj.phoneNumber.module.phone.vo.CleanOrderVO;

import java.io.IOException;
import java.util.List;

public interface OrderCleanService {
	void write(String path, List<CleanOrderVO> cleanList) throws IOException, Exception;
	R clean(MultipartFile file) throws Exception;
}