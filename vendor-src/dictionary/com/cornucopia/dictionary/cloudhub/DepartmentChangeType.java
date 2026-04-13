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

public enum DepartmentChangeType {
    ADD("1", "\u65b0\u589e"),
    MODIFY("2", "\u66f4\u65b0"),
    DELETE("3", "\u5220\u9664");

    private String code;
    private String desc;

    private DepartmentChangeType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static DepartmentChangeType getEnum(String code) {
        Optional<DepartmentChangeType> findFirst = Arrays.stream(DepartmentChangeType.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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
        for (DepartmentChangeType enums : DepartmentChangeType.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

