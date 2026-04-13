/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONArray
 */
package com.cornucopia.dictionary.yafei;

import com.alibaba.fastjson.JSONArray;
import java.util.Arrays;
import java.util.Optional;

public enum SalaryChannel {
    SHENZHEN("shenzhen", "\u6df1\u5733\u4e9a\u98de\u603b\u90e8"),
    SUZHOU("suzhou", "\u82cf\u5dde\u7af9\u7b80\u4fe1\u606f"),
    DONGGUAN("dongguan", "\u4e1c\u839e\u701a\u9886\u670d\u9970"),
    WUHAN("wuhan", "\u6b66\u6c49\u5947\u673a\u79d1\u6280"),
    SHENZHEN_OFD("shenzhen_ofd", "\u6df1\u5733\u5e02\u6b27\u83f2\u5fb7\u8d38\u6613\u6709\u9650\u516c\u53f8"),
    DONGGUAN_XTF("dongguan_xtf", "\u4e1c\u839e\u5e02\u6b23\u901a\u98de\u79d1\u6280"),
    CHANGSHA("changsha", "\u957f\u6c99\u4e9a\u98de"),
    GUANGZHOU("guangzhou", "\u5e7f\u5dde\u5e02\u5947\u673a\u79d1\u6280\u6709\u9650\u516c\u53f8");

    private String code;
    private String desc;

    private SalaryChannel(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static SalaryChannel getEnum(String code) {
        Optional<SalaryChannel> findFirst = Arrays.stream(SalaryChannel.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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
        for (SalaryChannel enums : SalaryChannel.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

