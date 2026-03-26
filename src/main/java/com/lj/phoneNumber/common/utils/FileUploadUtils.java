package com.lj.phoneNumber.common.utils;


import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import com.lj.phoneNumber.common.exception.RRException;
import com.lj.phoneNumber.config.ProjectConfig;




/**
 * 文件上传工具类
 * 
 * 
 */
public class FileUploadUtils
{
	private static int counter = 0;
    /**
     * 默认大小 50M
     */
    public static final long DEFAULT_MAX_SIZE = 50 * 1024 * 1024;

    /**
     * 默认的文件名最大长度 100
     */
    public static final int DEFAULT_FILE_NAME_LENGTH = 100;

    /**
     * 默认上传的地址
     */
    private static String defaultBaseDir = ProjectConfig.getProfile();

    public static void setDefaultBaseDir(String defaultBaseDir)
    {
        FileUploadUtils.defaultBaseDir = defaultBaseDir;
    }

    public static String getDefaultBaseDir()
    {
        return defaultBaseDir;
    }

    /**
     * 以默认配置进行文件上传
     *
     * @param file 上传的文件
     * @return 文件名称
     * @throws IOException 
     * @throws IllegalStateException 
     * @throws Exception
     */
    public static final String upload(MultipartFile file) throws Exception 
    {
        assertAllowed(file, MimeTypeUtils.DEFAULT_ALLOWED_EXTENSION);
        String path = extractFilename(file);
        File desc = getAbsoluteFile(path);
        file.transferTo(desc);
        return path;
    }
    public static final File getAbsoluteFile(String fileName) throws IOException
    {
        File desc = new File(defaultBaseDir + File.separator + fileName);

        if (!desc.getParentFile().exists())
        {
            desc.getParentFile().mkdirs();
        }
        if (!desc.exists())
        {
            desc.createNewFile();
        }
        return desc;
    }
    
    /**
     * 编码文件名
     */
    public static final String extractFilename(MultipartFile file)
    {
        String fileName = file.getOriginalFilename();
        String extension = getExtension(file);
        fileName = DateUtils.datePath() + "/"+fileName.replace("."+extension, "")+"_"+ encodingFilename(fileName) + "." + extension;
        return fileName;
    }
    
    /**
     * 编码文件名
     */
    public static final String encodingFilename(String fileName)
    {
        fileName = fileName.replace("_", " ");
        fileName = Md5Utils.hash(fileName + System.nanoTime() + counter++);
        return fileName;
    }
    
    /***
     * 文件大小和类型校验
     * @param file
     * @param allowedExtension
     * @throws RRException
     */
    public static final void assertAllowed(MultipartFile file, String[] allowedExtension)
            throws RRException
    {
        long size = file.getSize();
        if (size > DEFAULT_MAX_SIZE)
        {
            throw new RRException("文件大小超出限制,最大"+(DEFAULT_MAX_SIZE / 1024 / 1024)+"MB");
        }

        String extension = getExtension(file);
        if (!isAllowedExtension(extension, allowedExtension))
        {
        	throw new RRException("不允许的文件类型");
        }
    }
    
    /**
     * 文件类型校验
     *
     * @param extension
     * @param allowedExtension
     * @return
     */
    public static final boolean isAllowedExtension(String extension, String[] allowedExtension)
    {
        for (String str : allowedExtension)
        {
            if (str.equalsIgnoreCase(extension))
            {
                return true;
            }
        }
        return false;
    }
    
    /**
     * 获取文件名的后缀
     * 
     * @param file 表单文件
     * @return 后缀名
     */
    public static final String getExtension(MultipartFile file)
    {
        String extension = FilenameUtils.getExtension(file.getOriginalFilename());
        if (StringUtils.isEmpty(extension))
        {
            extension = MimeTypeUtils.getExtension(file.getContentType());
        }
        return extension;
    }
    
    // 将 #RRGGBB 转为 RGB 三字节
    public static byte[] hexToRgb(String hex) {
        String s = hex.startsWith("#") ? hex.substring(1) : hex;
        if (s.length() != 6) throw new IllegalArgumentException("需要 #RRGGBB 格式");
        int r = Integer.parseInt(s.substring(0, 2), 16);
        int g = Integer.parseInt(s.substring(2, 4), 16);
        int b = Integer.parseInt(s.substring(4, 6), 16);
        return new byte[]{(byte) r, (byte) g, (byte) b};
    }

}