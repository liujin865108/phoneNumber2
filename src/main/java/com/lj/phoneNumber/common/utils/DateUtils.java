package com.lj.phoneNumber.common.utils;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.time.DateFormatUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DayOfWeek;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalField;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 * 日期处理
 *
 * @author Mark sunlightcs@gmail.com
 */
public class DateUtils extends org.apache.commons.lang3.time.DateUtils{
	/** 时间格式(yyyy-MM-dd) */
	public final static String DATE_PATTERN = "yyyy-MM-dd";
	/** 时间格式(yyyy-MM-dd HH:mm:ss) */
	public final static String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
	private static String[] parsePatterns = {
            "yyyy-MM-dd", "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm", "yyyy-MM", 
            "yyyy/MM/dd", "yyyy/MM/dd HH:mm:ss", "yyyy/MM/dd HH:mm", "yyyy/MM",
            "yyyy.MM.dd", "yyyy.MM.dd HH:mm:ss", "yyyy.MM.dd HH:mm", "yyyy.MM"};
	
	/**
	 * 获取当天开始时间(如 2021-10-28 00:00:00)
	 *
	 **/
	public static String getDayStartTime() {
		SimpleDateFormat df = new SimpleDateFormat(DATE_PATTERN);
		String day=df.format(new Date())+" 00:00:00";
		return day;
	}

	/**
	 * 获取当天结束时间(如 2021-10-28 23:59:59)
	 *
	 **/
	public static String getDayEndTime() {
		SimpleDateFormat df = new SimpleDateFormat(DATE_PATTERN);
		String day=df.format(new Date())+" 23:59:59";
		return day;
	}
	
	/**
     * 日期格式化 日期格式为：yyyy-MM-dd
     * @param date  日期
     * @return  返回yyyy-MM-dd格式日期
     */
	public static String format(Date date) {
        return format(date, DATE_PATTERN);
    }
	/***
	 * 字符串转日期 
	 * @param date yyyy-MM-dd
	 * @return
	 */
	public static Date dateParse(String date) {
		Date d=null;
		if(date!=null&&date.length()>0) {
			SimpleDateFormat df = new SimpleDateFormat(DATE_PATTERN);
			try {
				d=df.parse(date);
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return d;
	}
    /**
     * 日期格式化 日期格式为：yyyy-MM-dd
     * @param date  日期
     * @param pattern  格式，如：DateUtils.DATE_TIME_PATTERN
     * @return  返回yyyy-MM-dd格式日期
     */
    public static String format(Date date, String pattern) {
        if(date != null){
            SimpleDateFormat df = new SimpleDateFormat(pattern);
            return df.format(date);
        }
        return null;
    }

    /**
     * 日期路径 即年/月/日 如2018/08/08
     */
    public static final String datePath()
    {
        Date now = new Date();
        return DateFormatUtils.format(now, "yyyy/MM/dd");
    }

    
    /**
     * 日期型字符串转化为日期 格式
     */
    public static Date parseDate(Object str)
    {
        if (str == null)
        {
            return null;
        }
        try
        {
            return parseDate(str.toString(), parsePatterns);
        }
        catch (ParseException e)
        {
            return null;
        }
    }

    /**
     * 获取当年的第一天
     * @param
     * @return
     */
    public static Date getCurrYearFirst(){
        Calendar currCal=Calendar.getInstance();
        int currentYear = currCal.get(Calendar.YEAR);
        return getYearFirst(currentYear);
    }
    /**
     * 获取某年第一天日期
     * @param year 年份
     * @return Date
     */
    public static Date getYearFirst(int year){
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.set(Calendar.YEAR, year);
        Date currYearFirst = calendar.getTime();
        return currYearFirst;
    }

    /**
     * 获取指定时间当天最晚时刻 23:59:59:999
     * @param date
     * @return
     * @throws Exception
     */
    public static Date getMaxCurrentDate(Date date)throws Exception {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String formatDate = format.format(date);
        Calendar cal = Calendar.getInstance();
        cal.setTime(format.parse(formatDate));
        cal.add(Calendar.DAY_OF_YEAR,1);
        return new Date(cal.getTime().getTime()-1);
    }
    
    /***
     * 获取两时间相差多少天
     * @param startTime
     * @param endTime
     * @return
     */
    public static long dateDiff(Date startTime, Date endTime){  
		long nd = 1000*24*60*60;//一天的毫秒数  
		//获得两个时间的毫秒时间差异  
		long diff = endTime.getTime() - startTime.getTime();  
		long day = diff/nd;//计算差多少天  
		return day;
	}
    
    /***
     * 获取当月第一天日期
     * @param dateTime yyyy-MM-dd
     * @return yyyy-MM-dd
     * @throws ParseException
     */
	public static String getMonthFirstDay(String dateTime) throws ParseException{
		SimpleDateFormat simpleDateFormat=new SimpleDateFormat(DATE_PATTERN);
		Date date =simpleDateFormat.parse(dateTime);
	    Calendar calendar=Calendar.getInstance();
	    calendar.setTime(date);
	    calendar.set(Calendar.DAY_OF_MONTH,calendar.getActualMinimum(Calendar.DAY_OF_MONTH));
	    return simpleDateFormat.format(calendar.getTime());
	}
	/***
     * 获取当月第一天日期
     * @param dateTime yyyy-MM-dd
     * @return yyyy-MM-dd
     * @throws ParseException
     */
	public static String getMonthFirstDay(Date date) {
		SimpleDateFormat simpleDateFormat=new SimpleDateFormat(DATE_PATTERN);
		Calendar calendar=Calendar.getInstance();
	    calendar.setTime(date);
	    calendar.set(Calendar.DAY_OF_MONTH,calendar.getActualMinimum(Calendar.DAY_OF_MONTH));
	    return simpleDateFormat.format(calendar.getTime());
	}
	
	/***
     * 获取当月最后一天日期
     * @param dateTime yyyy-MM-dd
     * @return yyyy-MM-dd
     * @throws ParseException
     */
	public static String getMonthLastDay(String dateTime) throws ParseException{
		Calendar calendar=Calendar.getInstance();
		Date date=null;
		SimpleDateFormat simpleDateFormat=new SimpleDateFormat(DATE_PATTERN);
		date=simpleDateFormat.parse(dateTime) ;
		calendar.setTime(date);
		calendar.set(Calendar.DAY_OF_MONTH,calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
		//获得当月的最后一天日期 2020-12-31
		String endDate=simpleDateFormat.format(calendar.getTime());
		return endDate;
	}
	/***
	 * 获取当月最后一天日期
	 * @param dateTime yyyy-MM-dd
	 * @return yyyy-MM-dd
	 * @throws ParseException
	 */
	public static String getMonthLastDay(Date date) throws ParseException{
		Calendar calendar=Calendar.getInstance();
		SimpleDateFormat simpleDateFormat=new SimpleDateFormat(DATE_PATTERN);
		calendar.setTime(date);
		calendar.set(Calendar.DAY_OF_MONTH,calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
		//获得当月的最后一天日期 2020-12-31
		String endDate=simpleDateFormat.format(calendar.getTime());
		return endDate;
	}

    /**
     * 获取当天开始时间(如 2021-10-28 00:00:00)
     *
     **/
    public static String getDayStartTime(Date date) {
        SimpleDateFormat df = new SimpleDateFormat(DATE_PATTERN);
        String day=df.format(date)+" 00:00:00";
        return day;
    }

    /**
     * 获取当天结束时间(如 2021-10-28 23:59:59)
     *
     **/
    public static String getDayEndTime(Date date) {
        SimpleDateFormat df = new SimpleDateFormat(DATE_PATTERN);
        String day=df.format(date)+" 23:59:59";
        return day;
    }
	
    
	public static void main(String[] args) {
		//sdf.parse("")
		System.out.println("yyyy-mm-dd".substring(5,10));
	}
	
	/**
	 * 根据日期获取属于本年第几周
	 * @param date
	 * @return
	 */
	private static int getWeek(Date date) {
	    Calendar cal = Calendar.getInstance();
	    cal.setFirstDayOfWeek(Calendar.MONDAY);
	    cal.setTime(date);
	    int week = cal.get(Calendar.WEEK_OF_YEAR);
	    return week;
	}
	
	/***
	 * 获取本周第一天日期
	 * @param dayStr yyyy-MM-dd
	 * @return yyyy-MM-dd
	 */
	public static String getFirstDayOfWeek(String dayStr) {
		java.time.LocalDate now = java.time.LocalDate.parse(dayStr);
		java.time.LocalDate firstDayOfWeek = now.with(DayOfWeek.MONDAY);
        int year = firstDayOfWeek.getYear();
        int month = firstDayOfWeek.getMonthValue();
        int day = firstDayOfWeek.getDayOfMonth();
		return year + "-" + month + "-" + day;
	}
	
	/***
	 * 获取指定月份包含哪些周，如getWeeksInMonth(2025,7)返回[27, 28, 29, 30, 31]
	 * @param year 2025
	 * @param month 7
	 * @return
	 */
	public static List<Integer> getWeeksInMonth(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        java.time.LocalDate start = yearMonth.atDay(1);
        java.time.LocalDate end = yearMonth.atEndOfMonth();
        // 获取基于ISO标准的周字段
        TemporalField weekOfYear = WeekFields.ISO.weekOfWeekBasedYear();
        Set<Integer> weekSet = new TreeSet<>();
        // 遍历月份中的每一天
        java.time.LocalDate date = start;
        while (!date.isAfter(end)) {
            // 获取当前日期所在的ISO周数
            int weekNumber = date.get(weekOfYear);
            weekSet.add(weekNumber);
            date = date.plusDays(1);
        }
        return new ArrayList<>(weekSet);
    }
	
	/**
	 * 获取某年的第N周属于几月，如getMonthOfWeek(2025,27)返回7,说明2025的第27周属于7月
	 * @param year 
	 * @param targetWeek
	 * @return
	 */
	public static int getMonthOfWeek(int year,int targetWeek) {
        // 计算目标周的星期四（ISO标准）
		java.time.LocalDate thursday = java.time.LocalDate.of(year, 1, 1)
            .with(IsoFields.WEEK_BASED_YEAR, year)       // 设置ISO周的年
            .with(IsoFields.WEEK_OF_WEEK_BASED_YEAR, targetWeek) // 设置周数
            .with(ChronoField.DAY_OF_WEEK, 4);           // 设为周四（4=周四）
        int monthValue = thursday.getMonthValue();
        return monthValue;
    }
	
	/***
	 * 获取某年第N周的第一天日期
	 * @param year
	 * @param week
	 * @return yyyy-MM-dd
	 */
	public static String getFirstDayOfWeek(int year,int week) {
		// 使用ISO标准周定义（周一作为每周的第一天）
        WeekFields weekFields = WeekFields.ISO;
        // 计算该年第27周的第一天（周一）
        java.time.LocalDate fOfWeek = java.time.LocalDate.of(year, 1, 1)
                .with(weekFields.weekOfYear(), week)
                .with(weekFields.dayOfWeek(), 1); // 1代表周一
        java.time.format.DateTimeFormatter customFormatter = java.time.format.DateTimeFormatter.ofPattern(DATE_PATTERN);
        return fOfWeek.format(customFormatter);
	}
}