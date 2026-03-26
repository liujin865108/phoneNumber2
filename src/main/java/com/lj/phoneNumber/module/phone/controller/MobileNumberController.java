package com.lj.phoneNumber.module.phone.controller;

import com.lj.phoneNumber.common.utils.PageUtils;
import com.lj.phoneNumber.common.utils.R;
import com.lj.phoneNumber.module.phone.service.MobileNumberService;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

/**
 * 订单清洗控制器
 */
@RestController
@RequestMapping("/bus/orders/mobileNumbers")
public class MobileNumberController {

    @Resource
    private MobileNumberService mobileNumberService;

	@GetMapping("/list")
    public R list(@RequestParam Map<String, Object> params) throws Exception{
    	R r=R.ok();
        PageUtils page = mobileNumberService.queryPage(params);
        return r.put("page", page);
    }
    
    @PostMapping("/extract")
    public void extract(@RequestBody Map<String, Object> params,HttpServletResponse response) throws Exception{
    	List<String> list=mobileNumberService.saveMobileNumber((String)params.get("content"));
    	if(params.get("exportType").equals("Excel")) {
    		// 3. 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            String fileName = URLEncoder.encode("提取结果.xlsx", "utf-8").replaceAll("\\+", "%20");
            response.setHeader("Content-Disposition", "attachment;filename*=utf-8''" + fileName);
            response.setCharacterEncoding("UTF-8");

            // 4. 输出 Excel 流
            try (OutputStream out = response.getOutputStream();
            	XSSFWorkbook workbook = new XSSFWorkbook();) {
        		XSSFSheet sheet = workbook.createSheet("提取结果");
        		int rownum=0;
        		for(String str:list) {
        			XSSFRow row=sheet.createRow(rownum);
        			XSSFCell cell=row.createCell(0);
        			cell.setCellValue(str);
        			rownum++;
    			}
                workbook.write(out);
                workbook.close();
                out.flush();
            }
    	}
    	else {
    		StringBuilder sb = new StringBuilder();
    		String txtContent="";
    		String symbol=(String)params.get("symbol");
    		if(symbol.equals(",")||symbol.equals(";")) {
    			txtContent= String.join((String)params.get("symbol"), list);
    		}
    		else {
    			for(String str:list) {
    				sb.append(str).append("\r\n");
    			}
    			txtContent=sb.toString();
    		}
    		
    		// 2. 设置响应头（关键：告诉浏览器这是下载文件）
            response.setContentType("text/plain;charset=UTF-8");
            // 处理中文文件名乱码
            String fileName = URLEncoder.encode("提取结果.txt", "utf-8").replaceAll("\\+", "%20");
            response.setHeader("Content-Disposition", "attachment;filename*=utf-8''" + fileName);
            response.setCharacterEncoding("UTF-8");

            // 3. 输出文件流
            try (OutputStream out = response.getOutputStream()) {
                out.write(txtContent.getBytes(StandardCharsets.UTF_8));
                out.flush();
            }
    	}
    }
}
