package com.lj.phoneNumber.module.phone.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.*;

/**
 * 通用型Excel手机号清洗工具（按字段名自动识别）
 */
public class ExcelPhoneCleaner {
	private static String failSheetName="无效号码";
    // 手机号字段关键词（支持多语言/多写法）
    private static final List<String> PHONE_KEYWORDS = Arrays.asList(
            "电话", "手机", "收货电话", "收货手机", "联系电话", "联系手机",
            "收货人电话", "收货人手机", "买家电话", "买家手机", "tel", "phone", "mobile"
    );

    /**
     * 核心方法：清洗Excel中所有手机号列，其他列原封不动
     * @param is 原始Excel文件
     * @param outputStream 导出流
     * @return 清洗统计：total-总条数, success-有效手机号数
     */
    public static Map<String, Integer> cleanExcelPhone(InputStream is, OutputStream outputStream) throws Exception {
        // 统计数据
        int totalPhoneCount = 0;
        int successPhoneCount = 0;

        // 1. 读取原始Excel
        try (Workbook workbook = new XSSFWorkbook(is)) {

        	List<Integer> failRowNums=new ArrayList<Integer>();
        	Sheet failSheet = null;//记录清洗失败数据
            // 遍历所有Sheet（兼容多Sheet的Excel）
            for (int sheetIndex = 0; sheetIndex < workbook.getNumberOfSheets(); sheetIndex++) {
                Sheet sheet = workbook.getSheetAt(sheetIndex);
                if(sheet.getSheetName().equals(failSheetName))
                	continue;
                if (sheet.getLastRowNum() == 0) continue; // 空Sheet跳过
                boolean isWriteHeade=false;//表头行是否已经复制到清洗失败sheet
                // 2. 第一步：识别所有手机号列的索引
                Row headerRow = sheet.getRow(0); // 表头行（默认第一行）
                List<Integer> phoneColumnIndexes = findPhoneColumns(headerRow);

                if (phoneColumnIndexes.isEmpty()) continue; // 无手机号列，直接跳过

                // 3. 第二步：遍历所有行，清洗手机号列
                for (int rowNum = 1; rowNum <= sheet.getLastRowNum(); rowNum++) {
                    Row row = sheet.getRow(rowNum);
                    if (row == null) continue;

                    boolean cleanSucess=false;//此行是否清洗成功
                    // 遍历所有手机号列，逐个清洗
                    for (int colIndex : phoneColumnIndexes) {
                        Cell phoneCell = row.getCell(colIndex);
                        if (phoneCell == null) continue;

                        totalPhoneCount++;
                        String rawPhone = getCellValue(phoneCell);
                        String cleanPhone = PhoneCleanUtils.cleanPhone(rawPhone);

                        // 替换为清洗后的值
                        if (cleanPhone != null) {
                        	cleanSucess=true;
                            phoneCell.setCellValue(cleanPhone);
                            if (PhoneCleanUtils.isValidPhone(cleanPhone)) 
                                successPhoneCount++;
                        }
                        else 
                        	failRowNums.add(row.getRowNum());
                    }
                    if(!cleanSucess) {//清洗失败复制此次行至“清洗失败”sheet
                    	if(failSheet==null) 
                    		failSheet = workbook.createSheet(failSheetName);
                    	if(!isWriteHeade) {//复制表头行
                    		Row row0=failSheet.createRow(failSheet.getLastRowNum()+1);
                    		copyRowCells(headerRow, row0);
                    		isWriteHeade=true;
                    	}
                    	Row rown=failSheet.createRow(failSheet.getLastRowNum()+1);
                    	copyRowCells(row, rown);
                    }
                }
                if(!failRowNums.isEmpty()) {
                	int[] intArray = failRowNums.stream().mapToInt(Integer::intValue).toArray();
                	deleteRowsCompletely(sheet, intArray);
//                	for(Row sourceRow:failRows) {
//                		sheet.removeRow(sourceRow);
//                	}
                	failRowNums.clear();
                }
            }
            
            // 4. 第三步：导出清洗后的Excel（其他列完全保留）
            workbook.write(outputStream);
            workbook.close();
            is.close();
        }
        catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
        finally {
        	outputStream.close();
        }

        // 返回统计结果
        Map<String, Integer> result;
		result = new HashMap<>();
		result.put("total", totalPhoneCount);
		result.put("success", successPhoneCount);
		result.put("fail", totalPhoneCount - successPhoneCount);
        return result;
    }
    
    /**
     * 彻底删除指定行（无空白行）
     * @param sheet 目标sheet
     * @param rowIndex 要删除的行号（从0开始）
     */
    public static void deleteRowCompletely(Sheet sheet, int rowIndex) {
        // 1. 先清空行内容（避免残留样式）
        Row row = sheet.getRow(rowIndex);
        if (row != null) {
            sheet.removeRow(row);
        }

        // 2. 获取最后一行的行号
        int lastRowNum = sheet.getLastRowNum();

        // 3. 如果删除的不是最后一行，将后续行向上移动1行
        if (rowIndex >= 0 && rowIndex < lastRowNum) {
            // 参数说明：
            // startRow: 从哪一行开始移动
            // endRow: 移动到哪一行
            // n: 移动的行数（负数向上，正数向下）
            sheet.shiftRows(rowIndex + 1, lastRowNum, -1);
        }

        // 4. 如果删除的是最后一行，直接移除（避免空行）
        if (rowIndex == lastRowNum && row != null) {
            sheet.removeRow(row);
        }
    }
    
    /**
     * 批量删除多行（按行号列表，需倒序删除，避免行号错乱）
     * @param sheet 目标sheet
     * @param rowIndexes 要删除的行号列表（例如：[3,1,5]）
     */
    public static void deleteRowsCompletely(Sheet sheet, int[] rowIndexes) {
        // 先排序（倒序），避免删除前面行后，后面行号偏移
        java.util.Arrays.sort(rowIndexes);
        for (int i = rowIndexes.length - 1; i >= 0; i--) {
            deleteRowCompletely(sheet, rowIndexes[i]);
        }
    }
    

    /**
     * 复制行的所有单元格（保留样式、值、公式）
     * @param sourceRow 源行
     * @param targetRow 目标行
     */
    public static void copyRowCells(Row sourceRow, Row targetRow) {
        // 获取源行的单元格迭代器
        for (int cellIndex = sourceRow.getFirstCellNum(); cellIndex <= sourceRow.getLastCellNum(); cellIndex++) {
            Cell sourceCell = sourceRow.getCell(cellIndex);
            if (sourceCell == null) {
                continue;
            }

            // 创建目标单元格
            Cell targetCell = targetRow.createCell(cellIndex);

            // 复制单元格样式
            targetCell.setCellStyle(sourceCell.getCellStyle());

            // 复制单元格值（区分不同单元格类型）
            switch (sourceCell.getCellType()) {
                case STRING:
                    targetCell.setCellValue(sourceCell.getStringCellValue());
                    break;
                case NUMERIC:
                    if (DateUtil.isCellDateFormatted(sourceCell)) {
                        targetCell.setCellValue(sourceCell.getDateCellValue());
                    } else {
                        targetCell.setCellValue(sourceCell.getNumericCellValue());
                    }
                    break;
                case BOOLEAN:
                    targetCell.setCellValue(sourceCell.getBooleanCellValue());
                    break;
                case FORMULA:
                    targetCell.setCellFormula(sourceCell.getCellFormula());
                    break;
                case BLANK:
                    targetCell.setBlank();
                    break;
                default:
                    targetCell.setCellValue(sourceCell.getStringCellValue());
            }
        }
    }
    
    /**
     * 自动识别手机号列：扫描表头，匹配含「电话/手机」的列
     */
    public static List<Integer> findPhoneColumns(Row headerRow) {
        List<Integer> phoneColumns = new ArrayList<>();
        if (headerRow == null) return phoneColumns;

        // 遍历所有表头单元格
        for (int colIndex = 0; colIndex < headerRow.getLastCellNum(); colIndex++) {
            Cell cell = headerRow.getCell(colIndex);
            if (cell == null) continue;

            String headerText = getCellValue(cell).toLowerCase().replaceAll("\\s", "");
            // 匹配关键词
            for (String keyword : PHONE_KEYWORDS) {
                if (headerText.contains(keyword.toLowerCase())) {
                    phoneColumns.add(colIndex);
                    break; // 一个列只匹配一次
                }
            }
        }
        return phoneColumns;
    }

    /**
     * 通用单元格值获取（兼容所有数据类型）
     */
    public static String getCellValue(Cell cell) {
        if (cell == null) return "";

        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().trim();
            case NUMERIC:
                // 处理数字型手机号（避免科学计数法）
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                } else {
                    cell.setCellType(CellType.STRING);
                    return cell.getStringCellValue().trim();
                }
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }
}
