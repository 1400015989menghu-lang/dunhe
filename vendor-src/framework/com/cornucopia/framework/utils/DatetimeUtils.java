/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils;

import java.text.ParseException;
import java.util.TimeZone;

public class DatetimeUtils {
    public static final int DATE_OFFSET_1970 = 719528;
    public static final int MONTH_OFFSET_1970 = 23640;
    public static final int RAW_OFFSET = TimeZone.getDefault().getRawOffset();
    private static final int DAY_SECOND = 86400;
    private static final char FIGURE_DASH = '-';
    private static final char COLON = ':';
    private static final char EMPTY = ' ';
    private static final int DATE_LENGTH10 = 10;
    private static final int DATE_LENGTH14 = 14;
    private static final int DATE_LENGTH19 = 19;
    private static final int YEAR_400 = 146097;
    private static final int YEAR_100 = 36524;
    private static final int YEAR_4 = 1461;
    private static final short[] DATE_OFFSET1 = new short[]{0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334, 365};
    private static final short[] DATE_OFFSET2 = new short[]{0, 31, 60, 91, 121, 152, 182, 213, 244, 274, 305, 335, 366};
    private static final int[] YEAR_OFFSET = new int[]{0, 366, 731, 1096, 1461, 1827, 2192, 2557, 2922, 3288, 3653, 4018, 4383, 4749, 5114, 5479, 5844, 6210, 6575, 6940, 7305, 7671, 8036, 8401, 8766, 9132, 9497, 9862, 10227, 10593, 10958, 11323, 11688, 12054, 12419, 12784, 13149, 13515, 13880, 14245, 14610, 14976, 15341, 15706, 16071, 16437, 16802, 17167, 17532, 17898, 18263, 18628, 18993, 19359, 19724, 20089, 20454, 20820, 21185, 21550, 21915, 22281, 22646, 23011, 23376, 23742, 24107, 24472, 24837, 25203, 25568, 25933, 26298, 26664, 27029, 27394, 27759, 28125, 28490, 28855, 29220, 29586, 29951, 30316, 30681, 31047, 31412, 31777, 32142, 32508, 32873, 33238, 33603, 33969, 34334, 34699, 35064, 35430, 35795, 36160, 36525, 36890, 37255, 37620, 37985, 38351, 38716, 39081, 39446, 39812, 40177, 40542, 40907, 41273, 41638, 42003, 42368, 42734, 43099, 43464, 43829, 44195, 44560, 44925, 45290, 45656, 46021, 46386, 46751, 47117, 47482, 47847, 48212, 48578, 48943, 49308, 49673, 50039, 50404, 50769, 51134, 51500, 51865, 52230, 52595, 52961, 53326, 53691, 54056, 54422, 54787, 55152, 55517, 55883, 56248, 56613, 56978, 57344, 57709, 58074, 58439, 58805, 59170, 59535, 59900, 60266, 60631, 60996, 61361, 61727, 62092, 62457, 62822, 63188, 63553, 63918, 64283, 64649, 65014, 65379, 65744, 66110, 66475, 66840, 67205, 67571, 67936, 68301, 68666, 69032, 69397, 69762, 70127, 70493, 70858, 71223, 71588, 71954, 72319, 72684, 73049, 73414, 73779, 74144, 74509, 74875, 75240, 75605, 75970, 76336, 76701, 77066, 77431, 77797, 78162, 78527, 78892, 79258, 79623, 79988, 80353, 80719, 81084, 81449, 81814, 82180, 82545, 82910, 83275, 83641, 84006, 84371, 84736, 85102, 85467, 85832, 86197, 86563, 86928, 87293, 87658, 88024, 88389, 88754, 89119, 89485, 89850, 90215, 90580, 90946, 91311, 91676, 92041, 92407, 92772, 93137, 93502, 93868, 94233, 94598, 94963, 95329, 95694, 96059, 96424, 96790, 97155, 97520, 97885, 98251, 98616, 98981, 99346, 99712, 100077, 100442, 100807, 101173, 101538, 101903, 102268, 102634, 102999, 103364, 103729, 104095, 104460, 104825, 105190, 105556, 105921, 106286, 106651, 107017, 107382, 107747, 108112, 108478, 108843, 109208, 109573, 109938, 110303, 110668, 111033, 111399, 111764, 112129, 112494, 112860, 113225, 113590, 113955, 114321, 114686, 115051, 115416, 115782, 116147, 116512, 116877, 117243, 117608, 117973, 118338, 118704, 119069, 119434, 119799, 120165, 120530, 120895, 121260, 121626, 121991, 122356, 122721, 123087, 123452, 123817, 124182, 124548, 124913, 125278, 125643, 126009, 126374, 126739, 127104, 127470, 127835, 128200, 128565, 128931, 129296, 129661, 130026, 130392, 130757, 131122, 131487, 131853, 132218, 132583, 132948, 133314, 133679, 134044, 134409, 134775, 135140, 135505, 135870, 136236, 136601, 136966, 137331, 137697, 138062, 138427, 138792, 139158, 139523, 139888, 140253, 140619, 140984, 141349, 141714, 142080, 142445, 142810, 143175, 143541, 143906, 144271, 144636, 145002, 145367, 145732};

    public static int getDate(long datetime) {
        datetime = (datetime + (long)RAW_OFFSET) / 1000L;
        return (int)datetime / 86400;
    }

    public static int getTime(long datetime) {
        datetime = (datetime + (long)RAW_OFFSET) / 1000L;
        return (int)datetime % 86400;
    }

    public static String formatDatetime(long timpstamp) {
        timpstamp = (timpstamp + (long)RAW_OFFSET) / 1000L;
        return DatetimeUtils.formatDate2((int)(timpstamp / 86400L) + 719528) + ' ' + DatetimeUtils.formatTime((int)(timpstamp % 86400L));
    }

    public static long parseDatetime(String datetime) throws ParseException {
        if (datetime == null || datetime.length() != 19 || datetime.charAt(10) != ' ') {
            throw new ParseException("format error: " + datetime, 0);
        }
        long time = DatetimeUtils.parseDate2(datetime.substring(0, 10));
        time = (time - 719528L) * 86400L + (long)DatetimeUtils.parseTime(datetime.substring(11));
        return time * 1000L - (long)RAW_OFFSET;
    }

    public static String formatDatetimeGap(long timpstamp) {
        timpstamp = (timpstamp + (long)RAW_OFFSET) / 1000L;
        return DatetimeUtils.formatDateGap2((int)(timpstamp / 86400L) + 719528) + DatetimeUtils.formatTimeGap((int)(timpstamp % 86400L));
    }

    public static long parseDatetimeGap(String datetime) throws ParseException {
        if (datetime == null || datetime.length() != 14) {
            throw new ParseException("format error: " + datetime, 0);
        }
        long time = DatetimeUtils.parseDateGap2(datetime.substring(0, 8));
        time = (time - 719528L) * 86400L + (long)DatetimeUtils.parseTimeGap(datetime.substring(8));
        return time * 1000L - (long)RAW_OFFSET;
    }

    public static String formatDate(int date) {
        return DatetimeUtils.formatDate2(719528 + date);
    }

    public static int parseDate(String date) throws ParseException {
        return DatetimeUtils.parseDate2(date) - 719528;
    }

    public static String formatDateGap(int date) {
        return DatetimeUtils.formatDateGap2(719528 + date);
    }

    public static int parseDateGap(String date) throws ParseException {
        return DatetimeUtils.parseDateGap2(date) - 719528;
    }

    public static String formatMonth(int month) {
        return DatetimeUtils.formatMonth2(month + 23640);
    }

    public static String formatMonthGap(int month) {
        return DatetimeUtils.formatMonthGap2(month + 23640);
    }

    public static int parseMonth(String month) throws ParseException {
        return DatetimeUtils.parseMonth2(month) - 23640;
    }

    public static int parseMonthGap(String month) throws ParseException {
        return DatetimeUtils.parseMonthGap2(month) - 23640;
    }

    public static long eraseTime(long timpstamp) {
        return (timpstamp + (long)RAW_OFFSET) / 86400000L * 86400000L - (long)RAW_OFFSET;
    }

    public static long date2Timestamp(int date) {
        return (long)date * 86400000L - (long)RAW_OFFSET;
    }

    public static int timestamp2Date(long timpstamp) {
        return (int)((timpstamp + (long)RAW_OFFSET) / 86400000L);
    }

    public static int timestamp2Second(long timpstamp) {
        return (int)((timpstamp + (long)RAW_OFFSET) / 1000L % 86400000L);
    }

    public static long month2Timestamp(int month) {
        return (long)(DatetimeUtils.month2Date2(month + 23640) - 719528) * 86400000L - (long)RAW_OFFSET;
    }

    public static int currentDate() {
        return DatetimeUtils.timestamp2Date(System.currentTimeMillis());
    }

    public static int currentMonth() {
        return DatetimeUtils.currentMonth2() - 23640;
    }

    public static int month2Date(int month) {
        return DatetimeUtils.month2Date2(month + 23640) - 719528;
    }

    public static int date2Month(int date) {
        return DatetimeUtils.date2Month2(date + 719528) - 23640;
    }

    public static int month2Date2(int month) {
        int year = month / 12;
        return DatetimeUtils.convertDate2(year, (month %= 12) + 1, 1);
    }

    public static int date2Month2(int date) {
        date = DatetimeUtils.convertDate2(date);
        return (date >> 16) * 12 + (date >> 8 & 0xFF) - 1;
    }

    public static String formatMonth2(int month) {
        int i;
        byte[] data = new byte[]{48, 48, 48, 48, 45, 48, 48};
        int year = month / 12;
        month %= 12;
        ++month;
        int formatYearIndex = 3;
        int formatMonthIndex = 6;
        for (i = formatYearIndex; i >= 0; --i) {
            data[i] = (byte)(year % 10 + 48);
            year /= 10;
        }
        for (i = formatMonthIndex; i >= 5; --i) {
            data[i] = (byte)(month % 10 + 48);
            month /= 10;
        }
        return new String(data);
    }

    public static String formatMonthGap2(int month) {
        int i;
        byte[] data = new byte[]{48, 48, 48, 48, 48, 48};
        int year = month / 12;
        month %= 12;
        ++month;
        int formatYearIndex = 3;
        int formatMonthIndex = 6;
        for (i = formatYearIndex; i >= 0; --i) {
            data[i] = (byte)(year % 10 + 48);
            year /= 10;
        }
        for (i = formatMonthIndex; i >= 4; --i) {
            data[i] = (byte)(month % 10 + 48);
            month /= 10;
        }
        return new String(data);
    }

    public static int parseMonth2(String month) throws ParseException {
        boolean formatError;
        int y = 0;
        int m = 0;
        if (month.length() != 7) {
            throw new ParseException("format error: " + month, 0);
        }
        if (month.charAt(4) != '-') {
            throw new ParseException("format error: " + month, 0);
        }
        for (int i = 0; i < 4; ++i) {
            char c = month.charAt(i);
            if (c > '9' || c < '0') {
                throw new ParseException("format error: " + month, i);
            }
            y = y * 10 + (c - 48);
        }
        char a = month.charAt(5);
        char b = month.charAt(6);
        boolean bl = formatError = a < '0' || a > '1' || a == '0' && (b < '1' || b > '9') || a == '1' && (b < '0' || b > '2');
        if (formatError) {
            throw new ParseException("format error: " + month, 0);
        }
        m = (a - 48) * 10 + (b - 48);
        return y * 12 + m - 1;
    }

    public static int parseMonthGap2(String month) throws ParseException {
        boolean formatError;
        int y = 0;
        int m = 0;
        if (month.length() != 6) {
            throw new ParseException("format error: " + month, 0);
        }
        for (int i = 0; i < 4; ++i) {
            char c = month.charAt(i);
            if (c > '9' || c < '0') {
                throw new ParseException("format error: " + month, i);
            }
            y = y * 10 + (c - 48);
        }
        char a = month.charAt(4);
        char b = month.charAt(5);
        boolean bl = formatError = a < '0' || a > '1' || a == '0' && (b < '1' || b > '9') || a == '1' && (b < '0' || b > '2');
        if (formatError) {
            throw new ParseException("format error: " + month, 0);
        }
        m = (a - 48) * 10 + (b - 48);
        return y * 12 + m - 1;
    }

    public static String formatDate2(int date) {
        int i;
        byte[] data = new byte[]{48, 48, 48, 48, 45, 48, 48, 45, 48, 48};
        int year = 0;
        int month = 0;
        int day = 0;
        date = DatetimeUtils.convertDate2(date);
        year = date >> 16;
        month = date >> 8 & 0xFF;
        day = date & 0xFF;
        for (i = 3; i >= 0; --i) {
            data[i] = (byte)(year % 10 + 48);
            year /= 10;
        }
        for (i = 6; i >= 5; --i) {
            data[i] = (byte)(month % 10 + 48);
            month /= 10;
        }
        for (i = 9; i >= 8; --i) {
            data[i] = (byte)(day % 10 + 48);
            day /= 10;
        }
        return new String(data);
    }

    public static int parseDate2(String date) throws ParseException {
        boolean formatError;
        int year = 0;
        int month = 0;
        int day = 0;
        if (date.length() != 10) {
            throw new ParseException("format error: " + date, 0);
        }
        if (date.charAt(4) != '-' || date.charAt(7) != '-') {
            throw new ParseException("format error: " + date, 0);
        }
        for (int i = 0; i < 4; ++i) {
            char c = date.charAt(i);
            if (c > '9' || c < '0') {
                throw new ParseException("format error: " + date, i);
            }
            year = year * 10 + (c - 48);
        }
        char a = date.charAt(5);
        char b = date.charAt(6);
        boolean bl = formatError = a < '0' || a > '1' || a == '0' && (b < '1' || b > '9') || a == '1' && (b < '0' || b > '2');
        if (formatError) {
            throw new ParseException("format error: " + date, 0);
        }
        month = (a - 48) * 10 + (b - 48);
        a = date.charAt(8);
        b = date.charAt(9);
        boolean bl2 = formatError = a < '0' || a > '3' || a == '0' && (b < '1' || b > '9') || (a == '1' || a == '2') && (b < '0' || b > '9') || a == '3' && (b < '0' || b > '1');
        if (formatError) {
            throw new ParseException("format error: " + date, 0);
        }
        day = (a - 48) * 10 + (b - 48);
        if (month != 2) {
            if (day > DATE_OFFSET1[month]) {
                throw new ParseException("format error: " + date, 0);
            }
        } else {
            int endOfDay;
            boolean isLeapyear;
            boolean bl3 = isLeapyear = year % 4 == 0 && year % 100 != 0 || year % 400 == 0;
            if (isLeapyear ? day > (endOfDay = 29) : day > (endOfDay = 28)) {
                throw new ParseException("format error: " + date, 0);
            }
        }
        return DatetimeUtils.convertDate2(year, month, day);
    }

    public static String formatDateGap2(int date) {
        int i;
        byte[] data = new byte[]{48, 48, 48, 48, 48, 48, 48, 48};
        int year = 0;
        int month = 0;
        int day = 0;
        date = DatetimeUtils.convertDate2(date);
        year = date >> 16;
        month = date >> 8 & 0xFF;
        day = date & 0xFF;
        for (i = 3; i >= 0; --i) {
            data[i] = (byte)(year % 10 + 48);
            year /= 10;
        }
        for (i = 5; i >= 4; --i) {
            data[i] = (byte)(month % 10 + 48);
            month /= 10;
        }
        for (i = 7; i >= 6; --i) {
            data[i] = (byte)(day % 10 + 48);
            day /= 10;
        }
        return new String(data);
    }

    public static int parseDateGap2(String date) throws ParseException {
        boolean formatError;
        int year = 0;
        int month = 0;
        int day = 0;
        if (date.length() != 8) {
            throw new ParseException("format error: " + date, 0);
        }
        for (int i = 0; i < 4; ++i) {
            char c = date.charAt(i);
            if (c > '9' || c < '0') {
                throw new ParseException("format error: " + date, i);
            }
            year = year * 10 + (c - 48);
        }
        char a = date.charAt(4);
        char b = date.charAt(5);
        boolean bl = formatError = a < '0' || a > '1' || a == '0' && (b < '1' || b > '9') || a == '1' && (b < '0' || b > '2');
        if (formatError) {
            throw new ParseException("format error: " + date, 0);
        }
        month = (a - 48) * 10 + (b - 48);
        a = date.charAt(6);
        b = date.charAt(7);
        boolean bl2 = formatError = a < '0' || a > '3' || a == '0' && (b < '1' || b > '9') || (a == '1' || a == '2') && (b < '0' || b > '9') || a == '3' && (b < '0' || b > '1');
        if (formatError) {
            throw new ParseException("format error: " + date, 0);
        }
        day = (a - 48) * 10 + (b - 48);
        if (month != 2) {
            if (day > DATE_OFFSET1[month]) {
                throw new ParseException("format error: " + date, 0);
            }
        } else {
            int endOfDay;
            boolean isLeapyear;
            boolean bl3 = isLeapyear = year % 4 == 0 && year % 100 != 0 || year % 400 == 0;
            if (isLeapyear ? day > (endOfDay = 29) : day > (endOfDay = 28)) {
                throw new ParseException("format error: " + date, 0);
            }
        }
        return DatetimeUtils.convertDate2(year, month, day);
    }

    public static String formatTime(int time) {
        byte[] data = new byte[]{48, 48, 58, 48, 48, 58, 48, 48};
        if (time < 0) {
            time += 86400;
        }
        if (time > 86400) {
            time %= 86400;
        }
        for (int i = 7; i >= 0; --i) {
            if (i == 5 || i == 2) continue;
            if (i == 3 || i == 6) {
                data[i] = (byte)(time % 6 + 48);
                time /= 6;
                continue;
            }
            data[i] = (byte)(time % 10 + 48);
            time /= 10;
        }
        return new String(data);
    }

    public static int parseTime(String time) throws ParseException {
        boolean formatError;
        int data = 0;
        if (time.length() != 8) {
            throw new ParseException("format error: " + time, 0);
        }
        if (time.charAt(2) != ':' || time.charAt(5) != ':') {
            throw new ParseException("format error: " + time, 0);
        }
        char a = time.charAt(0);
        char b = time.charAt(1);
        boolean bl = formatError = (a == '0' || a == '1') && (b < '0' || b > '9') || a == '2' && (b < '0' || b >= '4') || a < '0' || a > '2';
        if (formatError) {
            throw new ParseException("format error: " + time, 0);
        }
        data = (a - 48) * 10 + (b - 48);
        a = time.charAt(3);
        b = time.charAt(4);
        boolean bl2 = formatError = a < '0' || a >= '6' || b < '0' || b > '9';
        if (formatError) {
            throw new ParseException("format error: " + time, 0);
        }
        data = data * 60 + (a - 48) * 10 + (b - 48);
        a = time.charAt(6);
        b = time.charAt(7);
        boolean bl3 = formatError = a < '0' || a >= '6' || b < '0' || b > '9';
        if (formatError) {
            throw new ParseException("format error: " + time, 0);
        }
        data = data * 60 + (a - 48) * 10 + (b - 48);
        return data;
    }

    public static String formatTimeGap(int time) {
        byte[] data = new byte[]{48, 48, 48, 48, 48, 48};
        if (time < 0) {
            time += 86400;
        }
        if (time > 86400) {
            time %= 86400;
        }
        for (int i = 5; i >= 0; --i) {
            if (i == 5 || i == 3 || i == 1) {
                data[i] = (byte)(time % 10 + 48);
                time /= 10;
                continue;
            }
            data[i] = (byte)(time % 6 + 48);
            time /= 6;
        }
        return new String(data);
    }

    public static int parseTimeGap(String time) throws ParseException {
        boolean formatError;
        int data = 0;
        if (time.length() != 6) {
            throw new ParseException("format error: " + time, 0);
        }
        char a = time.charAt(0);
        char b = time.charAt(1);
        boolean bl = formatError = (a == '0' || a == '1') && (b < '0' || b > '9') || a == '2' && (b < '0' || b >= '4') || a < '0' || a > '2';
        if (formatError) {
            throw new ParseException("format error: " + time, 0);
        }
        data = (a - 48) * 10 + (b - 48);
        a = time.charAt(2);
        b = time.charAt(3);
        boolean bl2 = formatError = a < '0' || a >= '6' || b < '0' || b > '9';
        if (formatError) {
            throw new ParseException("format error: " + time, 0);
        }
        data = data * 60 + (a - 48) * 10 + (b - 48);
        a = time.charAt(4);
        b = time.charAt(5);
        boolean bl3 = formatError = a < '0' || a >= '6' || b < '0' || b > '9';
        if (formatError) {
            throw new ParseException("format error: " + time, 0);
        }
        data = data * 60 + (a - 48) * 10 + (b - 48);
        return data;
    }

    public static int currentDate2() {
        return (int)((System.currentTimeMillis() + (long)RAW_OFFSET) / 86400000L) + 719528;
    }

    public static int currentMonth2() {
        int date = (int)((System.currentTimeMillis() + (long)RAW_OFFSET) / 86400000L) + 719528;
        date = DatetimeUtils.convertDate2(date);
        return (date >> 16) * 12 + (date >> 8 & 0xFF) - 1;
    }

    public static int convertDate2(int year, int month, int day) {
        boolean isOFFSET2;
        int data = 0;
        data = year / 400;
        year -= data * 400;
        data *= 146097;
        if (year > 0) {
            data += YEAR_OFFSET[year];
        }
        boolean bl = isOFFSET2 = year % 4 == 0 && year % 100 != 0 || year == 0;
        data = isOFFSET2 ? (data += DATE_OFFSET2[month - 1]) : (data += DATE_OFFSET1[month - 1]);
        return data += day - 1;
    }

    public static int convertDate2(int date) {
        boolean isOFFSET2;
        short[] offset = null;
        int month = 1;
        int data = date / 146097;
        int year = data * 400;
        int day = date -= data * 146097;
        if (day > 0) {
            data = (day - 1) / 36524;
            int y = data * 100;
            if ((day -= data * 36524) > 0) {
                data = (day - 1) / 1461;
                y += data * 4;
                if ((day -= data * 1461) > 0) {
                    data = (day - 1) / 365;
                    y += data;
                }
            }
            date -= YEAR_OFFSET[y];
            year += y;
        }
        if (date <= (offset = (isOFFSET2 = year % 4 == 0 && year % 100 != 0 || year % 400 == 0) ? DATE_OFFSET2 : DATE_OFFSET1)[month = ++date / 30]) {
            --month;
        }
        day = date - offset[month];
        return year << 16 | ++month << 8 | day;
    }
}

