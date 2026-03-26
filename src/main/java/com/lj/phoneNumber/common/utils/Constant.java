/**
 * Copyright (c) 2016-2019  All rights reserved.
 *
 * 
 *
 * 版权所有，侵权必究！
 */
package com.lj.phoneNumber.common.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 常量
 *
 */
@Component
public class Constant {

	/**
	 * 超级管理员ID
	 */
	public static final int SUPER_ADMIN = 1;
	/**
	 * 当前页码
	 */
	public static final String PAGE = "page";
	/**
	 * 每页显示记录数
	 */
	public static final String LIMIT = "limit";
	/**
	 * 排序字段
	 */
	public static final String ORDER_FIELD = "sidx";
	/**
	 * 排序方式
	 */
	public static final String ORDER = "order";
	/**
	 * 升序
	 */
	public static final String ASC = "asc";
	/**
	 * msg_classification表中点击该类别就清除所有红点的ID
	 */
	public static final Long[] MsgClassificationForSignAll = { 1L, 2L, 3L };
	/**
	 * msg_classification表中系统类
	 */
	public static final Long MsgClassificationForSystemNoticeId = 1L;
	/**
	 * 系统秘密抄送的邮件列表
	 */
	public static final String MAIL_BLIND_CC_STR = "Chen.Enjoy@inventec.com.cn;Zhang.Martin@inventec.com.cn";

    public static final int BATCH_SIZE = 50;

	/**
	 * 表sys_config的标识字段param_key
	 *
	 * @author
	 * @email
	 * @date 2016年11月15日 下午1:24:29
	 */
	public enum SysConfigParamKey {

		/**
		 * 存app首页导航图片
		 */
		APPIMGNAV("appMainNavImg"),
		/**
		 * 存app首页导航菜单
		 */
		APPMENU("customMenu"),
		/**
		 * 配置申诉通知的人
		 */
		APPEALNOTICE("appealNotice"),
		/**
		 * 保存APP更新信息
		 */
		APPUPDATEINFO("appUpdateInfo");

		private String name;

		SysConfigParamKey(String name) {
			this.name = name;
		}

		public String getName() {
			return name;
		}
	}

	/**
	 * 图片后缀
	 */
	public static final String IMG_SUFFIX = ".jpg";
	/**
	 * 静态文件加载目录
	 */
	public static String PATH_MAIN;

	//@Value("${filePath}")
	public void setPathMain(String pathMain) {
		Constant.PATH_MAIN = pathMain;
	}

	/**
	 * 文件地址
	 *
	 * @author
	 * @email
	 * @date 2016年11月15日 下午1:24:29
	 */
	public enum UploadPath {

		/**
		 * 首页轮播的导航的图片
		 */
		NAVIMG("appHomeNavImg/"),
		/**
		 * 用户头像
		 */
		USERIMG("userImg/"),
		/**
		 * 上传的申诉反馈
		 */
		APPEAL("appAppealImg/"),
		/**
		 * 放apk的目录
		 */
		APK("apk/"),
		/**
		 * 上传的文章的主图
		 */
		ARTICLE("article/mainImg/"),
		/**
		 * 上传的会议室图片
		 */
		CROOMIMG("croomImg/"),
		/**
		 * app消息对话图片
		 */
		MESSAGEDIALOGUE("image/messagedialogue"),
		/**
		 * app建议反馈图片
		 */
		FEEDBACK("image/feedback");
		

		private String name;

		UploadPath(String name) {
			this.name = name;
		}

		public String getName() {
			return name;
		}
	}

	/**
	 * 删除标识
	 *
	 * @author
	 * @email
	 * @date 2016年11月15日 下午1:24:29
	 */
	public enum DeleteFlag {

		/**
		 * 未删除
		 */
		NOTDELETED(0),
		/**
		 * 已删除
		 */
		DELETED(-1);

		private int value;

		DeleteFlag(int value) {
			this.value = value;
		}

		public int getValue() {
			return value;
		}
	}

	/**
	 * 申诉信息的状态
	 *
	 * @author
	 * @email
	 */
	public enum AppealStatus {

		/**
		 * 未读
		 */
		UNREAD("未读"),
		/**
		 * 已读
		 */
		READ("已读"),
		/**
		 * 已回复
		 */
		REPLIED("已回复");

		private String name;

		AppealStatus(String name) {
			this.name = name;
		}

		public String getName() {
			return name;
		}
	}

	/**
	 * 消息发送状态
	 *
	 * @author
	 * @email
	 */
	public enum SendFlag {

		/**
		 * 未发送
		 */
		NOTSEND(0),
		/**
		 * 已发送
		 */
		SENT(1);

		private int value;

		SendFlag(int value) {
			this.value = value;
		}

		public int getValue() {
			return value;
		}
	}

	/**
	 * 消息阅读状态
	 *
	 * @author
	 * @email
	 */
	public enum ReadFlag {

		/**
		 * 未阅读
		 */
		UNDREAD(0),
		/**
		 * 已阅读
		 */
		READ(1);

		private int value;

		ReadFlag(int value) {
			this.value = value;
		}

		public int getValue() {
			return value;
		}
	}

	/**
	 * 登录类型
	 *
	 * @author
	 * @email
	 * @date 2019年12月10日 下午1:24:29
	 */
	public enum LoginType {

		/**
		 * PC端
		 */
		PC(1L),
		/**
		 * 移动端
		 */
		MOBILE(2L),

		/**
		 * 应用
		 */
		APP(3L);

		private Long value;

		LoginType(Long value) {
			this.value = value;
		}

		public Long getValue() {
			return value;
		}
	}

	/**
	 * 菜单类型
	 *
	 * @author chenshun
	 * @email sunlightcs@gmail.com
	 * @date 2016年11月15日 下午1:24:29
	 */
	public enum MenuType {
		/**
		 * 目录
		 */
		CATALOG(0),
		/**
		 * 菜单
		 */
		MENU(1),
		/**
		 * 按钮
		 */
		BUTTON(2);

		private int value;

		MenuType(int value) {
			this.value = value;
		}

		public int getValue() {
			return value;
		}
	}

	/**
	 * 定时任务状态
	 *
	 * @author chenshun
	 * @email sunlightcs@gmail.com
	 * @date 2016年12月3日 上午12:07:22
	 */
	public enum ScheduleStatus {
		/**
		 * 正常
		 */
		NORMAL(0),
		/**
		 * 暂停
		 */
		PAUSE(1);

		private int value;

		ScheduleStatus(int value) {
			this.value = value;
		}

		public int getValue() {
			return value;
		}
	}
	
	/**
	 * 处理状态
	 *
	 * @author
	 * @email
	 */
	public enum HandleStatus {

		/**
		 * 未处理
		 */
		UNHANDLE("未处理"),
		/**
		 * 已处理
		 */
		HANDLE("已处理");

		private String name;

		HandleStatus(String name) {
			this.name = name;
		}

		public String getName() {
			return name;
		}
	}
	
	/**
	 * 推送目标类型
	 *
	 * @author
	 * @email
	 */
	public enum PushTargetType {
		APP("APP用户"),
		ORG("指定组织结构"),
		GROUP("指定组");
		private String name;
		PushTargetType(String name) {
			this.name = name;
		}
		public String getName() {
			return name;
		}
	}

    /**
     *  MDM数据状态
     */
    public enum MdmStatus {
        UNKNOW("0"),//位置
        ADD("1"),//新增
        UPDATE("2"),//修改
        FORBID("3");//禁用

        private String value;

        MdmStatus(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }
    }
	

}