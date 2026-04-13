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

public enum MokaParentCode {
    SHENZHEN("shenzhen", "yf"),
    SUZHOU("suzhou", "zj"),
    DONGGUAN("dongguan", "hl"),
    WUHAN("wuhan", "qj"),
    SHENZHEN_OFD("shenzhen_ofd", "of"),
    DONGGUAN_XTF("dongguan_xtf", "xtf"),
    CHANGSHA("changsha", "csyf"),
    GUANGZHOU("guangzhou", "gzqj");

    private String code;
    private String desc;

    private MokaParentCode(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static MokaParentCode getEnum(String code) {
        Optional<MokaParentCode> findFirst = Arrays.stream(MokaParentCode.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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
        for (MokaParentCode enums : MokaParentCode.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

