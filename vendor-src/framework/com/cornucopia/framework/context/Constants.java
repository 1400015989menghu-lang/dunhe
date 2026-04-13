/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.context;

import java.io.IOException;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Constants {
    public static final String FILE_SEPARATOR = "/";
    public static final String DELIMETER = "_";
    public static final String MIDDLE_DELIMETER = "-";
    public static final String COLON_DELIMETER = ":";
    public static final String FORMAT = "{}";
    public static final String YES = "yes";
    public static final String NO = "no";
    public static final String ON = "on";
    public static final String OFF = "off";
    public static final String STR_TRUE = "true";
    public static final String STR_FALSE = "false";
    public static final String SUCCESS = "success";
    public static final String ERROR = "error";
    public static final String EMPTY_STRING = "";
    public static final String SIGNATURE = "signature";
    public static final String LOCK_TAG = "1";
    public static final String ZKEY = "zkey";
    public static final String ZKEY_VALUE = "zhihuihutong";
    public static final String STR_AND = "&";
    public static final String STR_EQUAL = "=";
    public static final String RESULT_SUCCESS = "0000";
    public static final String RESULT_ERROR = "9999";
    public static final Integer TOC_REQ_SUCCESS = 200;
    public static final String SHCOMMON_SIGN_SPLIT = "|";
    public static final String SHCOMMON_REQUEST_SUCCESS = "000000";
    public static final String SHCOMMON_PAY_ONPAY = "200031";
    public static final int MAX_VALUE = Integer.MAX_VALUE;
    public static final String CHARSET_NAME = "UTF-8";
    public static final Charset CHARSET = Charset.forName("UTF-8");
    public static final Random RANDOM = new Random(System.nanoTime());
    private static final Map<String, String> ContentType = new HashMap<String, String>();

    private Constants() {
    }

    public static final String getExtName(String contentType) {
        String value = "dat";
        if (contentType != null) {
            value = ContentType.get(contentType.toLowerCase());
        }
        return value;
    }

    public static String formatForm(Map<String, String> params, String charset) throws UnsupportedEncodingException, IOException {
        boolean more = false;
        StringBuffer sb = new StringBuffer();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            if (more) {
                sb.append('&');
            } else {
                more = true;
            }
            sb.append(URLEncoder.encode(entry.getKey(), charset)).append('=').append(URLEncoder.encode(entry.getValue(), charset));
        }
        return sb.toString();
    }

    public static void parserForm(Reader data, String charset, Map<String, String> params) throws UnsupportedEncodingException, IOException {
        int c;
        boolean findKey = true;
        StringBuffer key = new StringBuffer();
        StringBuffer value = new StringBuffer();
        while ((c = data.read()) != -1) {
            if (findKey) {
                if (c == 61) {
                    findKey = false;
                    continue;
                }
                key.append((char)c);
                continue;
            }
            if (c == 38) {
                params.put(URLDecoder.decode(key.toString(), charset), URLDecoder.decode(value.toString(), charset));
                key = new StringBuffer();
                value = new StringBuffer();
                findKey = true;
                continue;
            }
            value.append((char)c);
        }
        if (key.length() > 0) {
            params.put(URLDecoder.decode(key.toString(), charset), URLDecoder.decode(value.toString(), charset));
        }
    }

    static {
        ContentType.put("image/jpeg", "jpg");
        ContentType.put("application/x-jpg", "jpg");
        ContentType.put("image/png", "png");
        ContentType.put("application/x-png", "png");
        ContentType.put("application/vnd.android.package-archive", "apk");
        ContentType.put("image/gif", "gif");
        ContentType.put("video/mpeg4", "mp4");
        ContentType.put("application/vnd.ms-excel", "xls");
        ContentType.put("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "xlsx");
        ContentType.put("application/vnd.ms-powerpoint", "ppt");
        ContentType.put("application/vnd.openxmlformats-officedocument.presentationml.presentation", "pptx");
        ContentType.put("application/pdf", "pdf");
        ContentType.put("application/msword", "doc");
        ContentType.put("application/vnd.openxmlformats-officedocument.wordprocessingml.document", "docx");
    }
}

