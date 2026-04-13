/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONArray
 */
package com.cornucopia.dictionary.salary;

import com.alibaba.fastjson.JSONArray;
import java.util.Arrays;
import java.util.Optional;

public enum SalaryCardType {
    O_1("\u5c45\u6c11\u8eab\u4efd\u8bc1", "101"),
    O_2("\u4e2d\u56fd\u62a4\u7167", "102"),
    O_3("\u6e2f\u6fb3\u5c45\u6c11\u6765\u5f80\u5185\u5730\u901a\u884c\u8bc1", "105"),
    O_4("\u4e2d\u534e\u4eba\u6c11\u5171\u548c\u56fd\u6e2f\u6fb3\u5c45\u6c11\u5c45\u4f4f\u8bc1", "101"),
    O_5("\u53f0\u6e7e\u5c45\u6c11\u6765\u5f80\u5927\u9646\u901a\u884c\u8bc1", "109"),
    O_6("\u4e2d\u534e\u4eba\u6c11\u5171\u548c\u56fd\u53f0\u6e7e\u5c45\u6c11\u5c45\u4f4f\u8bc1", "103"),
    O_7("\u5916\u56fd\u62a4\u7167", "102"),
    O_8("\u5916\u56fd\u4eba\u6c38\u4e45\u5c45\u7559\u8eab\u4efd\u8bc1", "106"),
    O_9("\u4e2d\u534e\u4eba\u6c11\u5171\u548c\u56fd\u5916\u56fd\u4eba\u5de5\u4f5c\u8bb8\u53ef\u8bc1\uff08A\u7c7b\uff09", "108"),
    O_10("\u4e2d\u534e\u4eba\u6c11\u5171\u548c\u56fd\u5916\u56fd\u4eba\u5de5\u4f5c\u8bb8\u53ef\u8bc1\uff08B\u7c7b\uff09", "108"),
    O_11("\u4e2d\u534e\u4eba\u6c11\u5171\u548c\u56fd\u5916\u56fd\u4eba\u5de5\u4f5c\u8bb8\u53ef\u8bc1\uff08C\u7c7b\uff09", "108");

    private String code;
    private String desc;

    private SalaryCardType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static SalaryCardType getEnum(String code) {
        Optional<SalaryCardType> findFirst = Arrays.stream(SalaryCardType.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
        return findFirst.isPresent() ? findFirst.get() : null;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDesc() {
        return this.desc;
    }

    public static JSONArray toJsonArray() {
        StringBuilder sb = new StringBuilder("[");
        for (SalaryCardType enums : SalaryCardType.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

