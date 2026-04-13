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

public enum PersonStatus {
    LOGOUT("0", "\u6ce8\u9500"),
    ENABLE("1", "\u6b63\u5e38"),
    DISABLE("2", "\u7981\u7528");

    private String code;
    private String desc;

    private PersonStatus(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static PersonStatus getEnum(String code) {
        Optional<PersonStatus> findFirst = Arrays.stream(PersonStatus.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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
        for (PersonStatus enums : PersonStatus.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

