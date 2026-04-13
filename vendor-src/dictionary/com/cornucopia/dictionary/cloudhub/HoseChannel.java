/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONArray
 */
package com.cornucopia.dictionary.cloudhub;

import com.alibaba.fastjson.JSONArray;
import java.util.Arrays;
import java.util.Optional;

public enum HoseChannel {
    DALIAN("dalian", "\u5927\u8fde"),
    JILIN("jilin", "\u5409\u6797"),
    HUBEI("hubei", "\u6e56\u5317"),
    HUNAN("hunan", "\u6e56\u5357");

    private String code;
    private String desc;

    private HoseChannel(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static HoseChannel getEnum(String code) {
        Optional<HoseChannel> findFirst = Arrays.stream(HoseChannel.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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
        for (HoseChannel enums : HoseChannel.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

