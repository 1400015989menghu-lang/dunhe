/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.framework.utils;

import com.cornucopia.framework.utils.DateformatPattern;
import com.cornucopia.framework.utils.DatetimeUtils;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

public class DateUtils {
    private static final Logger log = LoggerFactory.getLogger(DateUtils.class);
    private static final String HourStr = "\u5c0f\u65f6";
    private static final String MinuteStr = "\u5206\u949f";
    private static final String SecondsStr = "\u79d2";
    private static final String DayStr = "\u5929";
    public static final int RAW_OFFSET = TimeZone.getDefault().getRawOffset();
    public static final String PATTERN_STANDARD08W = "yyyyMMdd";
    public static final String PATTERN_STANDARD08X = "HH:mm:ss";
    public static final String PATTERN_STANDARD12W = "yyyyMMddHHmm";
    public static final String PATTERN_STANDARD14W = "yyyyMMddHHmmss";
    public static final String PATTERN_STANDARD17W = "yyyyMMddHHmmssSSS";
    public static final String PATTERN_STANDARD10H = "yyyy-MM-dd";
    public static final String PATTERN_STANDARD16H = "yyyy-MM-dd HH:mm";
    public static final String PATTERN_STANDARD19H = "yyyy-MM-dd HH:mm:ss";
    public static final String PATTERN_STANDARD10X = "yyyy/MM/dd";
    public static final String PATTERN_STANDARD16X = "yyyy/MM/dd HH:mm";
    public static final String PATTERN_STANDARD19X = "yyyy/MM/dd HH:mm:ss";

    public static String getHours(Long seconds) {
        String hours = "";
        if (seconds == null) {
            return hours;
        }
        int usedMinutes = seconds.intValue() / 60;
        int surplusSeconds = seconds.intValue() % 60;
        if (usedMinutes >= 60) {
            int hour = usedMinutes / 60;
            if (hour >= 24) {
                int day = hour / 24;
                hour %= 24;
                hours = hours + day + DayStr;
            }
            usedMinutes %= 60;
            hours = hours + hour + HourStr;
        }
        if (usedMinutes > 0) {
            hours = hours + usedMinutes + MinuteStr;
        }
        if (!StringUtils.hasText((String)(hours = hours + (surplusSeconds > 0 ? surplusSeconds + SecondsStr : "")))) {
            hours = hours + "0\u5206\u949f";
        }
        return hours;
    }

    public static java.util.Date transferLongToDate(String dateFormat, Long millSec) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
        java.util.Date date = new java.util.Date(millSec);
        return sdf.parse(sdf.format(date));
    }

    public static String getParkDays(Long minutes) {
        String days = "";
        if (minutes == null) {
            return days;
        }
        int usedHours = minutes.intValue() / 60;
        int surplusMinutes = minutes.intValue() % 60;
        if (usedHours >= 24) {
            int day = usedHours / 24;
            usedHours %= 24;
            days = days + day + DayStr;
        }
        if (usedHours > 0) {
            days = days + usedHours + HourStr;
        }
        if (!StringUtils.hasText((String)(days = days + (surplusMinutes > 0 ? surplusMinutes + MinuteStr : "")))) {
            days = days + "0\u5206\u949f";
        }
        return days;
    }

    public static String dateToStr(java.util.Date date, String type) {
        if (date == null) {
            return null;
        }
        if (!StringUtils.hasText((String)type)) {
            type = DateformatPattern.DEFAULT.getPattern();
        }
        SimpleDateFormat format = new SimpleDateFormat(type);
        return format.format(date);
    }

    public static java.util.Date strToDate(String str, String type) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat(type);
        return format.parse(str);
    }

    public static java.util.Date strToDate(String str) throws ParseException {
        if (str != null && !"".equals(str.trim())) {
            if (str.matches("\\d{14}")) {
                return DateUtils.strToDate(str, PATTERN_STANDARD14W);
            }
            if (str.matches("\\d{4}-\\d{2}-\\d{2}\\s\\d{2}:\\d{2}:\\d{2}")) {
                return DateUtils.strToDate(str, PATTERN_STANDARD19H);
            }
            if (str.matches("\\d{4}-\\d{2}-\\d{2}")) {
                return DateUtils.strToDate(str, PATTERN_STANDARD10H);
            }
            if (str.matches("\\d{4}-\\d{2}")) {
                return DateUtils.strToDate(str, "yyyy-MM");
            }
        }
        return null;
    }

    public static int getDayNum(java.util.Date sTime, java.util.Date eTime) {
        return DateUtils.getDayNum(sTime, eTime, false);
    }

    public static int getDayNum(java.util.Date sTime, java.util.Date eTime, boolean ignoreHour) {
        Long day = 0L;
        if (ignoreHour) {
            day = eTime.getTime() / 86400000L - sTime.getTime() / 86400000L + 1L;
            return day.intValue();
        }
        day = (eTime.getTime() - sTime.getTime()) / 86400000L;
        return day.intValue();
    }

    public static java.util.Date getDateAfter(java.util.Date d, int day) {
        Calendar now = Calendar.getInstance();
        now.setTime(d);
        now.set(5, now.get(5) + day);
        return now.getTime();
    }

    public static java.util.Date getHourAfter(java.util.Date d, int hour) {
        Calendar now = Calendar.getInstance();
        now.setTime(d);
        now.set(10, now.get(10) + hour);
        return now.getTime();
    }

    public static java.util.Date getMinutesAfter(java.util.Date d, int minutes) {
        Calendar now = Calendar.getInstance();
        now.setTime(d);
        now.set(12, now.get(12) + minutes);
        return now.getTime();
    }

    public static java.util.Date getTime(java.util.Date date) throws Exception {
        String ts = DateUtils.formatDate(date, PATTERN_STANDARD08X);
        if (ts.equals("23:59:59")) {
            ts = "00:00:00";
        }
        return DateUtils.string2Date(ts, PATTERN_STANDARD08X);
    }

    public static int getMinute(java.util.Date start, java.util.Date end) {
        if (start == null || end == null) {
            return 0;
        }
        int a = 60000;
        long l = end.getTime() - start.getTime();
        int min = (int)(l / (long)a);
        if (l % (long)a > 0L) {
            ++min;
        }
        return Math.abs(min);
    }

    public static int getMinute(String entryTime, String ExitTime, String pattern) throws Exception {
        try {
            java.util.Date exitDate = DateUtils.string2Date(ExitTime, pattern);
            java.util.Date entryDate = DateUtils.string2Date(entryTime, pattern);
            int parkMinutes = DateUtils.getMinute(entryDate, exitDate);
            return parkMinutes;
        }
        catch (Exception e) {
            throw new Exception("\u4f20\u53c2\u6709\u8bef\uff01");
        }
    }

    public static int getMinuteWithAfter(java.util.Date start, java.util.Date end) {
        if (start == null || end == null) {
            return 0;
        }
        int a = 60000;
        if (!end.after(start)) {
            end = DateUtils.getDateAfter(end, 1);
        }
        long l = end.getTime() - start.getTime();
        int min = (int)(l / (long)a);
        if (l % (long)a > 0L) {
            ++min;
        }
        return Math.abs(min);
    }

    public static List<String> getDateToList(java.util.Date start, java.util.Date end) {
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        ArrayList<String> list = new ArrayList<String>();
        java.util.Date date = start;
        int max = 0;
        try {
            max = DateUtils.getDayNum(df.parse(df.format(start)), df.parse(df.format(end)));
        }
        catch (ParseException e) {
            log.error("program error", (Throwable)e);
        }
        for (int i = 0; i <= max; ++i) {
            date = DateUtils.getDateAfter(start, i);
            list.add(df.format(date));
        }
        return list;
    }

    public static Integer getWeek(String date) {
        SimpleDateFormat sf = new SimpleDateFormat(PATTERN_STANDARD10H);
        Integer result = -1;
        try {
            result = DateUtils.getWeek(sf.parse(date));
        }
        catch (ParseException e) {
            log.error("program error", (Throwable)e);
        }
        return result;
    }

    public static Integer getWeek(java.util.Date date) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        return cal.get(7);
    }

    public static long compareDate(String sDate1, String sDate2) {
        DateFormat dateFormat = DateFormat.getDateInstance();
        java.util.Date date1 = null;
        java.util.Date date2 = null;
        try {
            date1 = dateFormat.parse(sDate1);
            date2 = dateFormat.parse(sDate2);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in compareDate()");
            System.err.println("sDate1:" + sDate1);
            System.err.println("sDate2:" + sDate2);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return 0L;
        }
        long dif = 0L;
        long lDate2 = date2.getTime();
        long lDate1 = date1.getTime();
        dif = (lDate2 - lDate1) / 1000L / 60L / 60L / 24L;
        return dif;
    }

    public static long compareDate(java.util.Date sDate1, java.util.Date sDate2) {
        long dif = 0L;
        long lDate2 = sDate2.getTime();
        long lDate1 = sDate1.getTime();
        dif = (lDate2 - lDate1) / 1000L;
        return dif;
    }

    public static String getCurrentDate() {
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        String s = df.format(new java.util.Date());
        return s;
    }

    public static String getCurrentDateTime() {
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD16H);
        String s = df.format(new java.util.Date());
        return s;
    }

    public static String getCurrentTimeStamp() {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS");
        String s = df.format(new java.util.Date());
        return s;
    }

    public static String getTimeStampString(long l) {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss SSS");
        String s = df.format(l);
        return s;
    }

    public static String getDateStrByTimeStamp(long l) {
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD19H);
        String s = df.format(l);
        return s;
    }

    public static String getCurrentDay() {
        SimpleDateFormat df = new SimpleDateFormat("d");
        String day = df.format(new java.util.Date());
        return day;
    }

    public static String getCurrentMonth() {
        SimpleDateFormat df = new SimpleDateFormat("M");
        String month = df.format(new java.util.Date());
        return month;
    }

    public static String getCurrentTime() {
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD19H);
        return df.format(new java.util.Date());
    }

    public static String getCurrentYear() {
        SimpleDateFormat df = new SimpleDateFormat("yyyy");
        return df.format(new java.util.Date());
    }

    public static String getCurrentWeek() {
        SimpleDateFormat df = new SimpleDateFormat("ww");
        return df.format(new java.util.Date());
    }

    public static String getCurrentWeek(String date, String flag) {
        SimpleDateFormat df = new SimpleDateFormat(flag);
        return df.format(DateUtils.getDateD(date));
    }

    public static String[] getDate(int periodType, String year, String period) {
        String[] dates = new String[]{DateUtils.getCurrentDate(), DateUtils.getCurrentDate()};
        if (periodType != 0 && periodType != 1) {
            System.err.println("Error period type in DateUtil.getDate().");
            System.err.println("Period type(0-1):" + periodType);
            return dates;
        }
        int intYear = 2000;
        try {
            intYear = Integer.parseInt(year);
            if (intYear < 1900 || intYear > 3000) {
                System.err.println("Invalid year in DateUtility.getDate().");
                System.err.println("Year(1900-3000):" + year);
                return dates;
            }
        }
        catch (NumberFormatException e) {
            System.err.println("Invalid year in DateUtility.getDate().");
            System.err.println("Year:" + year);
            return dates;
        }
        int intPeriod = 1;
        try {
            intPeriod = Integer.parseInt(period);
            if (periodType == 0) {
                if (intPeriod < 1 || intPeriod > 4) {
                    System.err.println("Invalid season in DateUtility.getDate().");
                    System.err.println("Season(1-4):" + period);
                    return dates;
                }
            } else if (intPeriod < 1 || intPeriod > 12) {
                System.err.println("Invalid month in DateUtility.getDate().");
                System.err.println("Month(1-12):" + period);
                return dates;
            }
        }
        catch (NumberFormatException e) {
            System.err.println("Invalid period in DateUtility.getDate().");
            System.err.println("Period:" + period);
            return dates;
        }
        if (periodType == 0) {
            switch (intPeriod) {
                case 1: {
                    dates[0] = year + "-1-1";
                    dates[1] = year + "-3-31";
                    break;
                }
                case 2: {
                    dates[0] = year + "-4-1";
                    dates[1] = year + "-6-30";
                    break;
                }
                case 3: {
                    dates[0] = year + "-7-1";
                    dates[1] = year + "-9-30";
                    break;
                }
                case 4: {
                    dates[0] = year + "-10-1";
                    dates[1] = year + "-12-31";
                }
            }
        } else {
            switch (intPeriod) {
                case 1: {
                    dates[0] = year + "-1-1";
                    dates[1] = year + "-1-31";
                    break;
                }
                case 2: {
                    dates[0] = year + "-2-1";
                    if (intYear % 400 == 0 || intYear % 4 == 0 && intYear % 100 != 0) {
                        dates[1] = year + "-2-29";
                        break;
                    }
                    dates[1] = year + "-2-28";
                    break;
                }
                case 3: {
                    dates[0] = year + "-3-1";
                    dates[1] = year + "-3-31";
                    break;
                }
                case 4: {
                    dates[0] = year + "-4-1";
                    dates[1] = year + "-4-30";
                    break;
                }
                case 5: {
                    dates[0] = year + "-5-1";
                    dates[1] = year + "-5-31";
                    break;
                }
                case 6: {
                    dates[0] = year + "-6-1";
                    dates[1] = year + "-6-30";
                    break;
                }
                case 7: {
                    dates[0] = year + "-7-1";
                    dates[1] = year + "-7-31";
                    break;
                }
                case 8: {
                    dates[0] = year + "-8-1";
                    dates[1] = year + "-8-31";
                    break;
                }
                case 9: {
                    dates[0] = year + "-9-1";
                    dates[1] = year + "-9-30";
                    break;
                }
                case 10: {
                    dates[0] = year + "-10-1";
                    dates[1] = year + "-10-31";
                    break;
                }
                case 11: {
                    dates[0] = year + "-11-1";
                    dates[1] = year + "-11-30";
                    break;
                }
                case 12: {
                    dates[0] = year + "-12-1";
                    dates[1] = year + "-12-31";
                }
            }
        }
        return dates;
    }

    public static String getDateBeforeAMonth() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        calendar.add(5, 1);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-M-d");
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getBeforMonth() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM");
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getMonthFirstDay() {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM");
        String s = df.format(calendar.getTime()) + "-01 00:00:00";
        return s;
    }

    public static String getDateAfterAMonth() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, 1);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-M-d");
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getFirstDateOfMonth() {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-M-");
        String s = df.format(new java.util.Date());
        s = s + "1";
        return s;
    }

    public static boolean validateDate(String date, int type) {
        boolean valid = true;
        DateFormat dateFormat = DateFormat.getDateInstance();
        switch (type) {
            case 0: {
                break;
            }
            case 1: {
                date = date + "-1";
            }
        }
        try {
            dateFormat.parse(date);
        }
        catch (ParseException e) {
            valid = false;
            System.err.println("Invalid date format:" + date);
            log.error("program error", (Throwable)e);
        }
        return valid;
    }

    public static String getCurrentQuarter() {
        String quarter = null;
        Calendar mydate = Calendar.getInstance();
        Double dd = new Double(Math.floor((double)mydate.get(2) / 3.0));
        switch (dd.intValue()) {
            case 0: {
                quarter = "1";
                break;
            }
            case 1: {
                quarter = "2";
                break;
            }
            case 2: {
                quarter = "3";
                break;
            }
            case 3: {
                quarter = "4";
            }
        }
        return quarter;
    }

    public static String getQuarterByDay(String sDate1) {
        String quarter = "";
        DateFormat dateFormat = DateFormat.getDateInstance();
        java.util.Date date1 = null;
        try {
            date1 = dateFormat.parse(sDate1);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in getQuarterByDay()");
            System.err.println("sDate1:" + sDate1);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return "";
        }
        Calendar mydate = Calendar.getInstance();
        mydate.setTime(date1);
        Double dd = new Double(Math.floor((double)mydate.get(2) / 3.0));
        switch (dd.intValue()) {
            case 0: {
                quarter = "1";
                break;
            }
            case 1: {
                quarter = "2";
                break;
            }
            case 2: {
                quarter = "3";
                break;
            }
            case 3: {
                quarter = "4";
            }
        }
        return quarter;
    }

    public static String getDate(int dif) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, dif);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-M-d");
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getDate(String aDate, int dif) {
        DateFormat dateFormat = DateFormat.getDateInstance();
        java.util.Date date = null;
        try {
            date = dateFormat.parse(aDate);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in getDate()");
            System.err.println("aDate:" + aDate);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, dif);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-M-d");
        String s = df.format(calendar.getTime());
        return s;
    }

    public static java.util.Date getDate(Object o) {
        if (o == null) {
            return null;
        }
        if (o instanceof java.util.Date) {
            return (java.util.Date)o;
        }
        if (o instanceof Long) {
            return new java.util.Date((Long)o);
        }
        if (o instanceof String) {
            try {
                return DateUtils.strToDate((String)o);
            }
            catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    public static String getDateBeforeAMonth(String aDate) {
        DateFormat dateFormat = DateFormat.getDateInstance();
        java.util.Date date1 = null;
        try {
            date1 = dateFormat.parse(aDate);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in getDateBeforeAMonth(String)");
            System.err.println("aDate:" + aDate);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date1);
        calendar.add(2, -1);
        calendar.add(5, 1);
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getDateAfterMonth(String aDate) {
        DateFormat dateFormat = DateFormat.getDateInstance();
        java.util.Date date1 = null;
        try {
            date1 = dateFormat.parse(aDate);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in getDateBeforeAMonth(String)");
            System.err.println("aDate:" + aDate);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date1);
        calendar.add(2, 1);
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getDateAfterMonth(String aDate, int n) {
        DateFormat dateFormat = DateFormat.getDateInstance();
        java.util.Date date1 = null;
        try {
            date1 = dateFormat.parse(aDate);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in getDateBeforeAMonth(String)");
            System.err.println("aDate:" + aDate);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date1);
        calendar.add(2, 1);
        calendar.set(5, n);
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getAfterMonthDay(String aDate, int n) {
        DateFormat dateFormat = DateFormat.getDateInstance();
        java.util.Date date1 = null;
        try {
            date1 = dateFormat.parse(aDate);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in getDateBeforeAMonth(String)");
            System.err.println("aDate:" + aDate);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date1);
        calendar.add(2, n);
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        String s = df.format(calendar.getTime());
        return s;
    }

    public static int getLastDate(String selectDate) {
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        int dates = 0;
        Calendar calendar = Calendar.getInstance();
        try {
            java.util.Date date = df.parse(selectDate);
            calendar.setTime(date);
        }
        catch (ParseException parseException) {
            // empty catch block
        }
        int year = calendar.get(1);
        System.out.println(calendar.get(2));
        switch (calendar.get(2) + 1) {
            case 1: {
                dates = 31;
                break;
            }
            case 2: {
                if (year % 400 == 0 || year % 4 == 0 && year % 100 != 0) {
                    dates = 29;
                    break;
                }
                dates = 28;
                break;
            }
            case 3: {
                dates = 31;
                break;
            }
            case 4: {
                dates = 30;
                break;
            }
            case 5: {
                dates = 31;
                break;
            }
            case 6: {
                dates = 30;
                break;
            }
            case 7: {
                dates = 31;
                break;
            }
            case 8: {
                dates = 31;
                break;
            }
            case 9: {
                dates = 30;
                break;
            }
            case 10: {
                dates = 31;
                break;
            }
            case 11: {
                dates = 30;
                break;
            }
            case 12: {
                dates = 31;
            }
        }
        return dates;
    }

    public static String getNextDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, 1);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-M-d");
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getPreviousDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-M-d");
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getPreDate() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -1);
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        String s = df.format(calendar.getTime());
        return s;
    }

    public static java.util.Date getPreDate(java.util.Date date) {
        if (date == null) {
            date = new java.util.Date();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, -1);
        return calendar.getTime();
    }

    public static java.util.Date getPreDate(java.util.Date date, int days) {
        if (date == null) {
            date = new java.util.Date();
        }
        if (days < 0) {
            days = -days;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, -days);
        return calendar.getTime();
    }

    public static String changeDateFormat(String oldValue) {
        String newValue = new String("2000.01.01");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");
        DateFormat df = DateFormat.getDateInstance();
        java.util.Date temp = null;
        try {
            temp = df.parse(oldValue);
        }
        catch (ParseException e) {
            System.err.println("Catch invalid date format in method changeDateFormat(String oldValue) in class DateUtility.");
            System.err.println("Your input parameter:oldValue(" + oldValue + ")");
        }
        newValue = sdf.format(temp);
        return newValue;
    }

    public static Date constructDate(String aDay, String aHour, String aMinute, String aSecond) {
        int second;
        int minute;
        int hour;
        Date sDate = null;
        java.util.Date uDate = null;
        DateFormat dateFormat = DateFormat.getDateInstance();
        try {
            uDate = dateFormat.parse(aDay);
            hour = Integer.parseInt(aHour);
            minute = Integer.parseInt(aMinute);
            second = Integer.parseInt(aSecond);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in DateUtility");
            System.err.println("aDay:" + aDay);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        catch (NumberFormatException e) {
            System.err.println("Application log:Catch Exception in DateUtility");
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(uDate);
        calendar.set(11, hour);
        calendar.set(12, minute);
        calendar.set(13, second);
        uDate = calendar.getTime();
        sDate = new Date(uDate.getTime());
        return sDate;
    }

    public static Date constructDate(String aDay) {
        return DateUtils.constructDate(aDay, "0", "0", "0");
    }

    public static Timestamp constructTimestamp(String aDay, String aHour, String aMinute, String aSecond) {
        int second;
        int minute;
        int hour;
        Timestamp timestamp = null;
        java.util.Date uDate = null;
        DateFormat dateFormat = DateFormat.getDateInstance();
        try {
            uDate = dateFormat.parse(aDay);
            hour = Integer.parseInt(aHour);
            minute = Integer.parseInt(aMinute);
            second = Integer.parseInt(aSecond);
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in DateUtility");
            System.err.println("aDay:" + aDay);
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        catch (NumberFormatException e) {
            System.err.println("Application log:Catch Exception in DateUtility");
            System.err.println(e.getMessage());
            log.error("program error", (Throwable)e);
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(uDate);
        calendar.set(11, hour);
        calendar.set(12, minute);
        calendar.set(13, second);
        uDate = calendar.getTime();
        timestamp = new Timestamp(uDate.getTime());
        return timestamp;
    }

    public static Timestamp constructTimestamp(String aTime) {
        Timestamp timestamp = null;
        SimpleDateFormat dateFormat = new SimpleDateFormat(PATTERN_STANDARD19H);
        try {
            timestamp = new Timestamp(dateFormat.parse(aTime).getTime());
        }
        catch (ParseException e) {
            System.err.println("Application log:Catch Exception in DateUtility");
            System.err.println("aTime:" + aTime);
            log.error("program error", (Throwable)e);
            return null;
        }
        return timestamp;
    }

    public static String getFirstDateOfLastMonth() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, -1);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-");
        String s = df.format(calendar.getTime());
        s = s + "01";
        return s;
    }

    public static String getLastDateOfLastMonth() {
        DateFormat dateFormat = DateFormat.getDateInstance();
        java.util.Date uDate = null;
        try {
            uDate = dateFormat.parse(DateUtils.getFirstDateOfMonth());
        }
        catch (ParseException e) {
            System.err.println("Application log: Catch Exception in DateUtility");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(uDate);
        calendar.add(5, -1);
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String[] getSameOfLastYear(String curBegin, String curEnd) {
        String[] last = new String[]{Integer.parseInt(curBegin.substring(0, 4)) - 1 + curBegin.substring(4), Integer.parseInt(curEnd.substring(0, 4)) - 1 + curEnd.substring(4)};
        return last;
    }

    public static String formatDate(java.util.Date aDate, String formatString) {
        if (aDate == null) {
            return "";
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(aDate);
        SimpleDateFormat df = new SimpleDateFormat(formatString);
        String s = df.format(calendar.getTime());
        return s;
    }

    public static String getDay(String s) {
        SimpleDateFormat dateFormatter = new SimpleDateFormat(PATTERN_STANDARD10H);
        SimpleDateFormat dayFormatter = new SimpleDateFormat("EEE");
        ParsePosition pos = new ParsePosition(0);
        java.util.Date giveDate = dateFormatter.parse(s, pos);
        return dayFormatter.format(giveDate).toString();
    }

    public static java.util.Date getDateD(String s) {
        SimpleDateFormat dateFormatter = new SimpleDateFormat(PATTERN_STANDARD10H);
        ParsePosition pos = new ParsePosition(0);
        return dateFormatter.parse(s, pos);
    }

    public static java.util.Date getDayD(String s) {
        SimpleDateFormat dayFormatter = new SimpleDateFormat("EEE");
        ParsePosition pos = new ParsePosition(0);
        return dayFormatter.parse(s, pos);
    }

    public static java.util.Date getTimeD(String s) {
        SimpleDateFormat timeFormatter = new SimpleDateFormat(PATTERN_STANDARD08X);
        ParsePosition pos = new ParsePosition(0);
        return timeFormatter.parse(s, pos);
    }

    public static java.util.Date getDateTimeD(String s) {
        SimpleDateFormat timeFormatter = new SimpleDateFormat(PATTERN_STANDARD19H);
        ParsePosition pos = new ParsePosition(0);
        return timeFormatter.parse(s, pos);
    }

    public static String getDateOfWeek(int num) {
        Calendar calendar = Calendar.getInstance();
        int dayOfWeek = calendar.get(7) - 1;
        if (num < 1) {
            num = 1;
        }
        if (num > 7) {
            num = 7;
        }
        calendar.add(5, num - dayOfWeek);
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        return df.format(calendar.getTime());
    }

    public static String getDateOfMonth(int num) {
        int days;
        Calendar calendar = Calendar.getInstance();
        calendar.set(5, 1);
        if (num < 1) {
            num = 1;
        }
        if (num > (days = calendar.getActualMaximum(5))) {
            num = days;
        }
        calendar.add(5, num - 1);
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD10H);
        return df.format(calendar.getTime());
    }

    public static Long getLongDate(String strDate) {
        Date date = Date.valueOf(strDate);
        Long lDate = new Long(date.getTime());
        return lDate;
    }

    public static Long getLongDate(String strDate, int iType) {
        Long retDate = null;
        switch (iType) {
            case 0: {
                retDate = DateUtils.getLongDate(strDate);
                break;
            }
            case 1: {
                retDate = new Long(Timestamp.valueOf(strDate).getTime());
                break;
            }
            case 2: {
                try {
                    SimpleDateFormat format = new SimpleDateFormat(PATTERN_STANDARD19H);
                    java.util.Date parse = format.parse(strDate);
                    return parse.getTime() / 1000L;
                }
                catch (Exception e) {
                    log.error("program error", (Throwable)e);
                    return 0L;
                }
            }
        }
        return retDate;
    }

    public static String getStrDate(Long lDate, int iType) {
        if (lDate == null) {
            return "";
        }
        java.util.Date date = new java.util.Date(lDate);
        SimpleDateFormat simpleDateFormat = null;
        switch (iType) {
            case 0: {
                simpleDateFormat = new SimpleDateFormat(PATTERN_STANDARD10H);
                break;
            }
            case 1: {
                simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH");
                break;
            }
            case 2: {
                simpleDateFormat = new SimpleDateFormat(PATTERN_STANDARD16H);
                break;
            }
            case 3: {
                simpleDateFormat = new SimpleDateFormat(PATTERN_STANDARD19H);
            }
        }
        String strDate = simpleDateFormat != null ? simpleDateFormat.format(date) : "";
        return strDate;
    }

    public static String getUsedTime(long l) {
        long ms;
        long s;
        long m;
        String str = "";
        long h = l / 3600000L;
        if (h > 0L) {
            str = str + h + HourStr;
        }
        if ((m = l % 3600000L / 60000L) > 0L) {
            str = str + m + MinuteStr;
        }
        if ((s = l % 3600000L % 60000L / 1000L) > 0L) {
            str = str + s + SecondsStr;
        }
        if ((ms = l % 1000L) > 0L) {
            str = str + ms + "\u6beb\u79d2";
        }
        return str;
    }

    public static java.util.Date addMinutes(java.util.Date date, int min) {
        if (date == null) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(12, min);
        return cal.getTime();
    }

    public static java.util.Date getPreWeekOfDate(java.util.Date currentDate) {
        if (currentDate == null) {
            currentDate = new java.util.Date();
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentDate);
        calendar.add(3, -1);
        return calendar.getTime();
    }

    public static java.util.Date getFirstDayOfMonth() {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, 0);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime();
    }

    public static List<String> getMonthOfYear(String year) {
        ArrayList<String> list = new ArrayList<String>();
        for (int i = 1; i <= 12; ++i) {
            list.add(year + (i < 10 ? "-0" + i : "-" + i));
        }
        return list;
    }

    public static String[] getMonthDate(String year, String month) {
        String[] dates = new String[]{DateUtils.getCurrentDate(), DateUtils.getCurrentDate()};
        int intYear = 2000;
        try {
            intYear = Integer.parseInt(year);
            if (intYear < 1900 || intYear > 3000) {
                System.err.println("Invalid year in DateUtility.getDate().");
                System.err.println("Year(1900-3000):" + year);
                return dates;
            }
        }
        catch (NumberFormatException e) {
            System.err.println("Invalid year in DateUtility.getDate().");
            System.err.println("Year:" + year);
            return dates;
        }
        int intMonth = 1;
        try {
            intMonth = Integer.parseInt(month);
            if (intMonth < 1 || intMonth > 12) {
                System.err.println("Invalid month in DateUtility.getDate().");
                System.err.println("Month(1-12):" + month);
                return dates;
            }
        }
        catch (NumberFormatException e) {
            System.err.println("Invalid month in DateUtility.getDate().");
            System.err.println("month:" + month);
            return dates;
        }
        switch (intMonth) {
            case 1: {
                dates[0] = year + "-01-01 00:00:00";
                dates[1] = year + "-01-31 23:59:59";
                break;
            }
            case 2: {
                dates[0] = year + "-02-01 00:00:00";
                if (intYear % 400 == 0 || intYear % 4 == 0 && intYear % 100 != 0) {
                    dates[1] = year + "-02-29 23:59:59";
                    break;
                }
                dates[1] = year + "-02-28 23:59:59";
                break;
            }
            case 3: {
                dates[0] = year + "-03-01 00:00:00";
                dates[1] = year + "-03-31 23:59:59";
                break;
            }
            case 4: {
                dates[0] = year + "-04-01 00:00:00";
                dates[1] = year + "-04-30 23:59:59";
                break;
            }
            case 5: {
                dates[0] = year + "-05-01 00:00:00";
                dates[1] = year + "-05-31 23:59:59";
                break;
            }
            case 6: {
                dates[0] = year + "-06-01 00:00:00";
                dates[1] = year + "-06-30 23:59:59";
                break;
            }
            case 7: {
                dates[0] = year + "-07-01 00:00:00";
                dates[1] = year + "-07-31 23:59:59";
                break;
            }
            case 8: {
                dates[0] = year + "-08-01 00:00:00";
                dates[1] = year + "-08-31 23:59:59";
                break;
            }
            case 9: {
                dates[0] = year + "-09-01 00:00:00";
                dates[1] = year + "-09-30 23:59:59";
                break;
            }
            case 10: {
                dates[0] = year + "-10-01 00:00:00";
                dates[1] = year + "-10-31 23:59:59";
                break;
            }
            case 11: {
                dates[0] = year + "-11-01 00:00:00";
                dates[1] = year + "-11-30 23:59:59";
                break;
            }
            case 12: {
                dates[0] = year + "-12-01 00:00:00";
                dates[1] = year + "-12-31 23:59:59";
            }
        }
        return dates;
    }

    public static java.util.Date wipeSeconds(Object date) {
        if (date == null) {
            return null;
        }
        try {
            String pattern = PATTERN_STANDARD12W;
            if (date instanceof String) {
                return DateUtils.strToDate((String)date, PATTERN_STANDARD12W);
            }
            if (date instanceof java.util.Date) {
                return DateUtils.strToDate(DateUtils.dateToStr((java.util.Date)date, PATTERN_STANDARD12W), PATTERN_STANDARD12W);
            }
        }
        catch (ParseException e) {
            log.error("program error", (Throwable)e);
        }
        return null;
    }

    public static boolean checkTimeBetween(java.util.Date sTime, java.util.Date eTime, java.util.Date nTime) throws Exception {
        boolean result = false;
        SimpleDateFormat df = new SimpleDateFormat(PATTERN_STANDARD08X);
        if (eTime.compareTo(sTime) == 0) {
            throw new Exception("sTime is equal to eTime!");
        }
        if (eTime.before(sTime)) {
            java.util.Date tmp1 = df.parse("00:00:00");
            java.util.Date tmp2 = df.parse("24:00:00");
            if (nTime.compareTo(sTime) >= 0 && nTime.compareTo(tmp2) < 0 || nTime.compareTo(tmp1) >= 0 && nTime.compareTo(eTime) < 0) {
                result = true;
            }
        } else if (nTime.compareTo(sTime) >= 0 && nTime.compareTo(eTime) < 0) {
            result = true;
        }
        return result;
    }

    public static String date2String(java.util.Date date, String pattern) {
        if (date == null) {
            throw new IllegalArgumentException("timestamp null illegal");
        }
        pattern = pattern == null || pattern.equals("") ? PATTERN_STANDARD19H : pattern;
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(date);
    }

    public static java.util.Date string2Date(String strDate, String pattern) {
        if (strDate == null || strDate.equals("")) {
            throw new RuntimeException("strDate is null");
        }
        pattern = pattern == null || pattern.equals("") ? PATTERN_STANDARD19H : pattern;
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        java.util.Date date = null;
        try {
            date = sdf.parse(strDate);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
        return date;
    }

    public static String getCurrentTime(String format) {
        SimpleDateFormat formatDate = new SimpleDateFormat(format);
        String date = formatDate.format(new java.util.Date());
        return date;
    }

    public static String getWantDate(String dateStr, String wantFormat) {
        if (!"".equals(dateStr) && dateStr != null) {
            String pattern = PATTERN_STANDARD14W;
            int len = dateStr.length();
            switch (len) {
                case 8: {
                    pattern = PATTERN_STANDARD08W;
                    break;
                }
                case 12: {
                    pattern = PATTERN_STANDARD12W;
                    break;
                }
                case 14: {
                    pattern = PATTERN_STANDARD14W;
                    break;
                }
                case 17: {
                    pattern = PATTERN_STANDARD17W;
                    break;
                }
                case 10: {
                    pattern = dateStr.contains("-") ? PATTERN_STANDARD10H : PATTERN_STANDARD10X;
                    break;
                }
                case 16: {
                    pattern = dateStr.contains("-") ? PATTERN_STANDARD16H : PATTERN_STANDARD16X;
                    break;
                }
                case 19: {
                    pattern = dateStr.contains("-") ? PATTERN_STANDARD19H : PATTERN_STANDARD19X;
                    break;
                }
                default: {
                    pattern = PATTERN_STANDARD14W;
                }
            }
            SimpleDateFormat sdf = new SimpleDateFormat(wantFormat);
            try {
                SimpleDateFormat sdfStr = new SimpleDateFormat(pattern);
                java.util.Date date = sdfStr.parse(dateStr);
                dateStr = sdf.format(date);
            }
            catch (Exception e) {
                log.error("program error", (Throwable)e);
            }
        }
        return dateStr;
    }

    public static String getAfterTime(String dateStr, int minute) {
        String returnStr = "";
        try {
            String pattern = PATTERN_STANDARD14W;
            int len = dateStr.length();
            switch (len) {
                case 8: {
                    pattern = PATTERN_STANDARD08W;
                    break;
                }
                case 10: {
                    pattern = PATTERN_STANDARD10H;
                    break;
                }
                case 12: {
                    pattern = PATTERN_STANDARD12W;
                    break;
                }
                case 14: {
                    pattern = PATTERN_STANDARD14W;
                    break;
                }
                case 16: {
                    pattern = PATTERN_STANDARD16H;
                    break;
                }
                case 17: {
                    pattern = PATTERN_STANDARD17W;
                    break;
                }
                case 19: {
                    pattern = PATTERN_STANDARD19H;
                    break;
                }
                default: {
                    pattern = PATTERN_STANDARD14W;
                }
            }
            SimpleDateFormat formatDate = new SimpleDateFormat(pattern);
            java.util.Date date = null;
            date = formatDate.parse(dateStr);
            java.util.Date afterDate = new java.util.Date(date.getTime() + (long)(60000 * minute));
            returnStr = formatDate.format(afterDate);
        }
        catch (Exception e) {
            returnStr = dateStr;
            log.error("program error", (Throwable)e);
        }
        return returnStr;
    }

    public static String getBeforeTime(String dateStr, int minute) {
        String returnStr = "";
        try {
            String pattern = PATTERN_STANDARD14W;
            int len = dateStr.length();
            switch (len) {
                case 8: {
                    pattern = PATTERN_STANDARD08W;
                    break;
                }
                case 10: {
                    pattern = PATTERN_STANDARD10H;
                    break;
                }
                case 12: {
                    pattern = PATTERN_STANDARD12W;
                    break;
                }
                case 14: {
                    pattern = PATTERN_STANDARD14W;
                    break;
                }
                case 16: {
                    pattern = PATTERN_STANDARD16H;
                    break;
                }
                case 17: {
                    pattern = PATTERN_STANDARD17W;
                    break;
                }
                case 19: {
                    pattern = PATTERN_STANDARD19H;
                    break;
                }
                default: {
                    pattern = PATTERN_STANDARD14W;
                }
            }
            SimpleDateFormat formatDate = new SimpleDateFormat(pattern);
            java.util.Date date = null;
            date = formatDate.parse(dateStr);
            java.util.Date afterDate = new java.util.Date(date.getTime() - (long)(60000 * minute));
            returnStr = formatDate.format(afterDate);
        }
        catch (Exception e) {
            returnStr = dateStr;
            log.error("program error", (Throwable)e);
        }
        return returnStr;
    }

    public static java.util.Date getDayByDateStr(String dateStr) throws ParseException {
        java.util.Date date = DateUtils.strToDate(dateStr);
        if (date == null) {
            return null;
        }
        long time = date.getTime();
        int day = (int)((time + (long)RAW_OFFSET) / 86400000L);
        String formatDate = DatetimeUtils.formatDate(day);
        return DateUtils.strToDate(formatDate);
    }

    public static List<java.util.Date> getDayAndLaterDayByDateStr(String dateStr) throws ParseException {
        ArrayList<java.util.Date> list = new ArrayList<java.util.Date>();
        java.util.Date date = DateUtils.strToDate(dateStr);
        if (date == null) {
            return Collections.emptyList();
        }
        long time = date.getTime();
        int day = (int)((time + (long)RAW_OFFSET) / 86400000L);
        String formatDate = DatetimeUtils.formatDate(day);
        String formatDate2 = DatetimeUtils.formatDate(day + 1);
        list.add(DateUtils.strToDate(formatDate));
        list.add(DateUtils.strToDate(formatDate2));
        return list;
    }

    public static java.util.Date getMonthByDateStr(String dateStr) throws ParseException {
        java.util.Date date = DateUtils.strToDate(dateStr);
        if (date == null) {
            return null;
        }
        long time = date.getTime();
        int day = (int)((time + (long)RAW_OFFSET) / 86400000L);
        int month = DatetimeUtils.date2Month(day);
        String formatMonth = DatetimeUtils.formatMonth(month);
        return DateUtils.strToDate(formatMonth);
    }

    public static List<java.util.Date> getMonthAndLaterMonthByDateStr(String dateStr) throws ParseException {
        ArrayList<java.util.Date> list = new ArrayList<java.util.Date>();
        java.util.Date date = DateUtils.strToDate(dateStr);
        if (date == null) {
            throw new ParseException("\u65e5\u671f\u683c\u5f0f\u4e0d\u5408\u6cd5\uff1a" + dateStr, 0);
        }
        long time = date.getTime();
        int day = (int)((time + (long)RAW_OFFSET) / 86400000L);
        int month = DatetimeUtils.date2Month(day);
        String formatMonth = DatetimeUtils.formatMonth(month);
        String formatMonth2 = DatetimeUtils.formatMonth(month + 1);
        list.add(DateUtils.strToDate(formatMonth));
        list.add(DateUtils.strToDate(formatMonth2));
        return list;
    }

    public static String getLastDayOfMonth(int year, int month) {
        Calendar cal = Calendar.getInstance();
        cal.set(1, year);
        cal.set(2, month - 1);
        int lastDay = cal.getActualMaximum(5);
        cal.set(5, lastDay);
        SimpleDateFormat sdf = new SimpleDateFormat(PATTERN_STANDARD10H);
        String lastDayOfMonth = sdf.format(cal.getTime());
        return lastDayOfMonth;
    }

    public static java.util.Date eraseMillisecond(java.util.Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat(DateformatPattern.DEFAULT.getPattern());
        java.util.Date parse = null;
        try {
            parse = sdf.parse(sdf.format(date));
        }
        catch (ParseException e) {
            log.error("program error", (Throwable)e);
        }
        return parse;
    }

    public static boolean validate(String dateString) {
        Pattern p = Pattern.compile("\\d{4}+[-]\\d{1,2}+[-]\\d{1,2}+");
        Matcher m = p.matcher(dateString);
        if (!m.matches()) {
            return false;
        }
        String[] array = dateString.split("-");
        int year = Integer.valueOf(array[0]);
        int month = Integer.valueOf(array[1]);
        int day = Integer.valueOf(array[2]);
        if (month < 1 || month > 12) {
            return false;
        }
        int[] monthLengths = new int[]{0, 31, -1, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        monthLengths[2] = year % 4 == 0 && year % 100 != 0 || year % 400 == 0 ? 29 : 28;
        int monthLength = monthLengths[month];
        return day >= 1 && day <= monthLength;
    }

    public static boolean isDateCross(java.util.Date date1_1, java.util.Date date1_2, java.util.Date date2_1, java.util.Date date2_2) throws Exception {
        boolean flag = false;
        long l1_1 = date1_1.getTime();
        long l1_2 = date1_2.getTime();
        long l2_1 = date2_1.getTime();
        long l2_2 = date2_2.getTime();
        if (l1_1 > l1_2 || l2_1 > l2_2) {
            throw new Exception("Parameter error:date1_1 should not be great than date1_2 and date2_1 should not be great than date2_2");
        }
        if (l1_1 <= l2_1 && l2_1 <= l1_2 || l1_1 <= l2_2 && l2_2 <= l1_2 || l2_1 <= l1_1 && l1_1 <= l2_2 || l2_1 <= l1_2 && l1_2 <= l2_2) {
            flag = true;
        }
        return flag;
    }

    public static String getBeforeByHourTime(int ihour) {
        StringBuffer sb = new StringBuffer();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, calendar.get(11) - ihour);
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH");
        sb.append(df.format(calendar.getTime()));
        return sb.append(":00:00").toString();
    }

    public static String changePatternToOtherPattern(String dateStr, String currFormat, String wantFormat) {
        java.util.Date date = DateUtils.string2Date(dateStr, currFormat);
        return DateUtils.date2String(date, wantFormat);
    }

    public static String secondToDate(long second, String patten) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(second * 1000L);
        java.util.Date date = calendar.getTime();
        SimpleDateFormat format = new SimpleDateFormat(patten);
        String dateString = format.format(date);
        return dateString;
    }

    public static String getLastDayOfMonth(String pattern5) {
        String[] dateSplitArray = pattern5.split("-");
        String startDate = dateSplitArray[0] + "-" + dateSplitArray[1] + "-01";
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(DateUtils.string2Date(startDate, PATTERN_STANDARD10H));
        calendar.add(2, 1);
        calendar.add(5, -1);
        Integer month = calendar.get(2) + 1;
        String endDate = calendar.get(1) + "-" + (month < 10 ? "0" + month : month) + "-" + (calendar.get(5) < 10 ? "0" + calendar.get(5) : Integer.valueOf(calendar.get(5)));
        return endDate;
    }

    public static String getAMorPM(java.util.Date date) {
        GregorianCalendar ca = new GregorianCalendar();
        ca.setTime(date);
        return ca.get(9) == 1 ? "PM" : "AM";
    }
}

