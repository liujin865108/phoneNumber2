package com.lj.phoneNumber.module.phone.controller;

import com.lj.phoneNumber.common.utils.R;
import com.lj.phoneNumber.config.JwtUtils;
import com.lj.phoneNumber.module.phone.mapper.PackageMapper;
import com.lj.phoneNumber.module.phone.service.OrderCleanService;
import com.lj.phoneNumber.module.phone.service.UserQuotaService;
import com.lj.phoneNumber.module.phone.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 订单清洗控制器
 */
@RestController
@RequestMapping("/bus/orders")
public class OrderCleanController {

    @Resource
    private OrderCleanService orderCleanService;

    @Resource
    private UserService userService;

    @Resource
    private UserQuotaService userQuotaService;

    @Resource
    private PackageMapper packageMapper;

    @Resource
    private JwtUtils jwtUtils;
    private static final Logger log = LoggerFactory.getLogger(OrderCleanController.class);

    /**
     * 订单清洗核心接口
     */
    @PostMapping("/clean")
    public R cleanOrder(@RequestParam MultipartFile file,HttpServletRequest request,HttpServletResponse response) throws Exception {
    		return orderCleanService.clean(file);
//            // 1. 解析token获取用户信息
//            Long userId = jwtUtils.getUserIdFromToken(token);
//            User user = userService.getById(userId);
//
//            // 2. 获取用户套餐限额
//            PackageEntity pkg = packageMapper.selectById(user.getVipType() + 1);
//            if (pkg == null) {
//                pkg = packageMapper.selectById(1); // 默认免费版
//            }
//            int dailyLimit = pkg.getDailyLimit();
//
//            
//    		String fileName=file.getOriginalFilename();//上传的文件名称带后缀
//    		//解析上传的Excel
//            List<OrderExcelDTO> orderList = orderCleanService.parseExcel(file);
//            String path=FileUploadUtils.upload(file);
//            List<CleanOrderVO> cleanList = orderCleanService.cleanOrderData(orderList);
//            String extension = FilenameUtils.getExtension(fileName);
//            String cleanFilePath=path.replace("."+extension, "")+"_clean."+extension;
//            orderCleanService.write(FileUploadUtils.getDefaultBaseDir()+"/"+cleanFilePath,cleanList);
            
//            int totalCount = orderList.size();
//
//            // 4. 校验今日限额
//            UserQuota quota = userQuotaService.getOrCreate(userId);
//            if (quota.getUsedCount() + totalCount > dailyLimit) {
//                return R.error("今日清洗次数已达上限，请升级会员套餐");
//            }

            // 5. 清洗订单数据
           
            //EasyExcel.write(FileUploadUtils.getDefaultBaseDir()+"/"+cleanFilePath, CleanOrderVO.class).sheet("清洗结果").doWrite(cleanList);
//            // 6. 统计成功/失败数
//            int successCount = (int) cleanList.stream()
//                    .filter(vo -> "有效".equals(vo.getStatus()))
//                    .count();
//            int failCount = totalCount - successCount;
//
//            // 7. 更新今日使用次数
//            userQuotaService.addUsedCount(userId, totalCount);
//
//            // 8. 保存清洗记录
//            orderCleanService.saveCleanRecord(userId, file.getOriginalFilename(), totalCount, successCount, failCount);

            // 9. 导出清洗结果
//            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//            response.setCharacterEncoding("utf-8");
//            String fileName = URLEncoder.encode("订单清洗结果", "UTF-8").replaceAll("\\+", "%20");
//            response.setHeader("Content-Disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
//
//            EasyExcel.write(response.getOutputStream(), CleanOrderVO.class)
//                    .sheet("清洗结果")
//                    .doWrite(cleanList);
    }
    
}
