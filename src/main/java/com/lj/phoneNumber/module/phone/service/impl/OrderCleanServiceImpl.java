package com.lj.phoneNumber.module.phone.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lj.phoneNumber.common.utils.FileUploadUtils;
import com.lj.phoneNumber.common.utils.R;
import com.lj.phoneNumber.module.phone.entity.OrderRecord;
import com.lj.phoneNumber.module.phone.mapper.OrderRecordMapper;
import com.lj.phoneNumber.module.phone.service.OrderCleanService;
import com.lj.phoneNumber.module.phone.utils.ExcelPhoneCleaner;
import com.lj.phoneNumber.module.phone.vo.CleanOrderVO;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.List;

@Service
public class OrderCleanServiceImpl  extends ServiceImpl<OrderRecordMapper, OrderRecord> implements OrderCleanService {

    @Override
    public R clean(MultipartFile file) throws Exception {
    	String fileName=file.getOriginalFilename();//上传的文件名称带后缀
    	String path=FileUploadUtils.upload(file);//保存原始文件
        String extension = FilenameUtils.getExtension(fileName);//文件后缀不带.
        String cleanFilePath=path.replace("."+extension, "")+"_clean."+extension;
        ExcelPhoneCleaner.cleanExcelPhone(new FileInputStream(FileUploadUtils.getDefaultBaseDir()+"/"+path), new FileOutputStream(FileUploadUtils.getDefaultBaseDir()+"/"+cleanFilePath));
    	return R.ok().put("path", cleanFilePath).put("fileName", fileName);
    }
    
	@Override
	public void write(String path, List<CleanOrderVO> cleanList) throws Exception {
    	try (XSSFWorkbook workbook = new XSSFWorkbook();
    		FileOutputStream outputStream = new FileOutputStream(path)) {
    		
    		//head
    		XSSFFont font0 = workbook.createFont();
            font0.setFontHeightInPoints((short) 14); // 设置字体大小
    		font0.setFontName("Arial"); // 设置字体名称
    		byte[] rgb0 = FileUploadUtils.hexToRgb("#000000");
            XSSFColor color0 = new XSSFColor(rgb0, null);
            font0.setColor(color0);
            
    		CellStyle cell0Style = workbook.createCellStyle();
            // 填充效果（全景填充）
    		cell0Style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
    		cell0Style.setVerticalAlignment(VerticalAlignment.CENTER);// 垂直居中
    		cell0Style.setAlignment(HorizontalAlignment.CENTER);
    		cell0Style.setBorderTop(BorderStyle.MEDIUM);
    		cell0Style.setBorderBottom(BorderStyle.MEDIUM);
    		cell0Style.setBorderLeft(BorderStyle.MEDIUM);
    		cell0Style.setBorderRight(BorderStyle.MEDIUM);
    		cell0Style.setFont(font0);
    		
    		XSSFFont font1 = workbook.createFont();
    		font1.setFontHeightInPoints((short) 12); // 设置字体大小
    		font1.setFontName("Arial"); // 设置字体名称
    		byte[] rgb1 = FileUploadUtils.hexToRgb("#000000");
            XSSFColor color1 = new XSSFColor(rgb1, null);
            font1.setColor(color1);
            
    		CellStyle cell1Style = workbook.createCellStyle();
            // 填充效果（全景填充）
    		cell1Style.setWrapText(true);
            cell1Style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            cell1Style.setVerticalAlignment(VerticalAlignment.CENTER);// 垂直居中
            cell1Style.setAlignment(HorizontalAlignment.CENTER);
            cell1Style.setBorderTop(BorderStyle.MEDIUM);
            cell1Style.setBorderBottom(BorderStyle.MEDIUM);
            cell1Style.setBorderLeft(BorderStyle.MEDIUM);
            cell1Style.setBorderRight(BorderStyle.MEDIUM);
            cell1Style.setFont(font1);
            
            XSSFFont font2 = workbook.createFont();
    		font2.setFontHeightInPoints((short) 12); // 设置字体大小
    		font2.setFontName("Arial"); // 设置字体名称
    		byte[] rgb2 = FileUploadUtils.hexToRgb("#F40717");
            XSSFColor color2 = new XSSFColor(rgb2, null);
            font2.setColor(color2);
            
    		CellStyle cell2Style = workbook.createCellStyle();
            // 填充效果（全景填充）
    		cell2Style.setWrapText(true);
    		cell2Style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
    		cell2Style.setVerticalAlignment(VerticalAlignment.CENTER);// 垂直居中
    		cell2Style.setAlignment(HorizontalAlignment.CENTER);
    		cell2Style.setBorderTop(BorderStyle.MEDIUM);
    		cell2Style.setBorderBottom(BorderStyle.MEDIUM);
    		cell2Style.setBorderLeft(BorderStyle.MEDIUM);
    		cell2Style.setBorderRight(BorderStyle.MEDIUM);
    		cell2Style.setFont(font2);
            
    		HashMap<String,Integer> cellWidthMap=new HashMap<String,Integer>();
            cellWidthMap.put("订单编号", 20 * 256);
            cellWidthMap.put("买家姓名", 15 * 256);
            cellWidthMap.put("买家手机号", 20 * 256);
            cellWidthMap.put("原始手机号", 20 * 256);
            cellWidthMap.put("收货地址", 35 * 256);
    		XSSFSheet sheet = (XSSFSheet)workbook.createSheet("清洗结果");
    		String[] heads=new String[] {"订单编号","买家姓名","买家手机号","原始手机号","收货地址"};
    		int rownum=0;
    		Row row0 = sheet.createRow(rownum++);//表头
    		int cellnum=0;
    		for(String head:heads) {
    			Cell cell=row0.createCell(cellnum++);
    			cell.setCellStyle(cell0Style);
                cell.setCellValue(head);
                sheet.setColumnWidth(cellnum-1, cellWidthMap.get(head));
    		}
    		for(CleanOrderVO vo:cleanList) {
    			String[] vals=new String[] {vo.getOrderNo(),vo.getBuyerName(),vo.getCleanPhone(),vo.getRawPhone(),vo.getAddress()};
    			Row row = sheet.createRow(rownum++);
    			cellnum=0;
    			for(String val:vals) {
    				Cell cell=row.createCell(cellnum++);
    				if(!vo.getStatus()&&cellnum==4)
    					cell.setCellStyle(cell2Style);
    				else
    					cell.setCellStyle(cell1Style);
    	            cell.setCellValue(val);
    			}
    		}
    		workbook.write(outputStream);
        } 
	}
}