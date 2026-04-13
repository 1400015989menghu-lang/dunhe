/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.core.convert.converter.Converter
 */
package com.cornucopia.framework.config;

import com.cornucopia.framework.utils.DatetimeUtils;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.springframework.core.convert.converter.Converter;

public class CustomStringToDateConverter
implements Converter<String, Date> {
    private static final String FIGURE_DASH = "-";
    private static final String PLUS = "+";
    private static final String COLON = ":";
    private static final String REGEX = "^\\d+$";
    private static final Integer DATE_LENGTH24 = 24;

    public Date convert(String value) {
        if (value == null || value.trim().length() == 0) {
            return null;
        }
        value = value.trim();
        System.err.println(value);
        try {
            if (value.contains(FIGURE_DASH)) {
                if (value.contains(COLON)) {
                    return new Date(DatetimeUtils.parseDatetime(value));
                }
                return new Date((long)DatetimeUtils.parseDate(value) * 86400000L);
            }
            if (value.matches(REGEX)) {
                Long lDate = Long.valueOf(value);
                return new Date(lDate);
            }
        }
        catch (Exception e) {
            if (value.contains(PLUS) && value.length() == DATE_LENGTH24.intValue()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'hh:mm:ssZ");
                return sdf.parse(value, new ParsePosition(0));
            }
            throw new RuntimeException(String.format("parser %s to Date fail", value));
        }
        throw new RuntimeException(String.format("parser %s to Date fail", value));
    }
}

