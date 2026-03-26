package com.lj.phoneNumber.module.phone.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.lj.phoneNumber.common.utils.FileUploadUtils;

import java.io.*;
import java.net.URLEncoder;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;

@RestController
public class DownloadController {

    @PostMapping("/bus/download")
    public void download(HttpServletResponse response, @RequestBody Map<String, Object> params) {
        // 要下载的文件路径
        File file = new File(FileUploadUtils.getDefaultBaseDir()+"/"+params.get("path"));

        // 设置响应头
        response.setContentType("application/octet-stream");
        response.setCharacterEncoding("UTF-8");
        String fileName=params.get("path").toString();
        try {
            fileName = URLEncoder.encode(fileName, "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName);

        // 写出文件
        try (InputStream in = new FileInputStream(file);
             OutputStream out = response.getOutputStream()) {

            byte[] buf = new byte[1024 * 8];
            int len;
            while ((len = in.read(buf)) != -1) {
                out.write(buf, 0, len);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}