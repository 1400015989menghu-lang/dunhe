/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils;

import java.math.BigDecimal;
import java.text.ParseException;

public class MoneyUtils {
    public static long parse(String money) throws ParseException {
        int i;
        boolean isPositiveNumber = true;
        if (Double.valueOf(money) < 0.0) {
            isPositiveNumber = false;
            money = money.replace("-", "");
        }
        long data = 0L;
        int dotCount = 0;
        int floatCount = 0;
        if (money == null) {
            return 0L;
        }
        int size = money.length();
        for (i = 0; i < size; ++i) {
            char c = money.charAt(i);
            if (c >= '0' && c <= '9') {
                if (dotCount > 0) {
                    floatCount = (byte)(floatCount + 1);
                }
                if (floatCount > 2) {
                    throw new ParseException("format error: " + money, i);
                }
                data = data * 10L + (long)(c - 48);
                continue;
            }
            if (c == '.') {
                if ((dotCount = (int)((byte)(dotCount + 1))) <= 1) continue;
                throw new ParseException("format error: " + money, i);
            }
            throw new ParseException("format error: " + money, i);
        }
        for (i = 2; i > floatCount; --i) {
            data *= 10L;
        }
        if (!isPositiveNumber) {
            data *= -1L;
        }
        return data;
    }

    public static String format(long money) {
        boolean isPositiveNumber = true;
        if (money < 0L) {
            isPositiveNumber = false;
            money = Math.abs(money);
        }
        int idx = 32;
        if (money < 0L) {
            return null;
        }
        char[] data = new char[32];
        data[--idx] = (char)(money % 10L + 48L);
        data[--idx] = (char)((money /= 10L) % 10L + 48L);
        data[--idx] = 46;
        if ((money /= 10L) > 0L) {
            while (money > 0L) {
                data[--idx] = (char)(money % 10L + 48L);
                money /= 10L;
            }
        } else {
            data[--idx] = 48;
        }
        String formatStr = new String(data, idx, 32 - idx);
        if (!isPositiveNumber) {
            formatStr = "-" + formatStr;
        }
        return formatStr;
    }

    public static BigDecimal convert(long money) {
        return new BigDecimal(MoneyUtils.format(money));
    }
}

