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

public enum CloudHubChannel {
    APP("app", "app"),
    RES_GROUP("resGroup", "resGroup"),
    TEAM("team", "team"),
    NOTIFY("notify", "notify"),
    DALIAN_NOTIFY("dalian", "dalian"),
    HUBEI_NOTIFY("hubei", "hubei"),
    HUNAN_NOTIFY("hunan", "hunan"),
    JILIN_NOTIFY("jilin", "jilin");

    private String code;
    private String desc;

    private CloudHubChannel(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static CloudHubChannel getEnum(String code) {
        Optional<CloudHubChannel> findFirst = Arrays.stream(CloudHubChannel.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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
        for (CloudHubChannel enums : CloudHubChannel.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

