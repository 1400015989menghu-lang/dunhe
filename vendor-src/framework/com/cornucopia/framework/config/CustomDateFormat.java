/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.util.StdDateFormat
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.framework.config;

import com.cornucopia.framework.utils.DatetimeUtils;
import com.fasterxml.jackson.databind.util.StdDateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

public class CustomDateFormat
extends StdDateFormat {
    private static final Logger log = LoggerFactory.getLogger(CustomDateFormat.class);
    private static final long serialVersionUID = 4085191310103943257L;
    private static final int DATE_LENGTH10 = 10;
    private static final int DATE_LENGTH16 = 16;
    private static final int DATE_LENGTH19 = 19;
    private static final int DATE_LENGTH23 = 23;
    private static final int DATE_LENGTH24 = 24;
    public static final StdDateFormat INSTANCE = new CustomDateFormat();

    public void setTimeZone(TimeZone tz) {
        super.setTimeZone(TimeZone.getTimeZone("GMT+8"));
    }

    public StdDateFormat clone() {
        return new CustomDateFormat();
    }

    public Date parse(String dateStr) {
        ParsePosition pos = new ParsePosition(0);
        SimpleDateFormat sdf = null;
        if (!StringUtils.hasLength((String)dateStr)) {
            return null;
        }
        try {
            if (dateStr.length() == 10) {
                return new Date((long)DatetimeUtils.parseDate(dateStr) * 86400000L);
            }
            if (dateStr.length() == 16) {
                sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                return sdf.parse(dateStr, pos);
            }
            if (dateStr.length() == 19) {
                return new Date(DatetimeUtils.parseDatetime(dateStr));
            }
            if (dateStr.length() == 23) {
                sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                return sdf.parse(dateStr, pos);
            }
            if (dateStr.length() == 24) {
                sdf = new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ssZ");
                return sdf.parse(dateStr, pos);
            }
        }
        catch (ParseException e) {
            log.error("program error", (Throwable)e);
        }
        return super.parse(dateStr, pos);
    }

    public Date parse(String dateStr, ParsePosition pos) {
        SimpleDateFormat sdf = null;
        if (!StringUtils.hasLength((String)dateStr)) {
            return null;
        }
        try {
            if (dateStr.length() == 10) {
                return new Date((long)DatetimeUtils.parseDate(dateStr) * 86400000L);
            }
            if (dateStr.length() == 16) {
                sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
                return sdf.parse(dateStr, pos);
            }
            if (dateStr.length() == 19) {
                return new Date(DatetimeUtils.parseDatetime(dateStr));
            }
            if (dateStr.length() == 23) {
                sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
                return sdf.parse(dateStr, pos);
            }
        }
        catch (ParseException e) {
            log.error("program error", (Throwable)e);
        }
        return super.parse(dateStr, pos);
    }

    public StringBuffer format(Date date, StringBuffer toAppendTo, FieldPosition fieldPosition) {
        return new StringBuffer(date != null ? DatetimeUtils.formatDatetime(date.getTime()) : "");
    }
}

