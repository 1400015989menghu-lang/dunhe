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

public enum SalaryMessageType {
    EMPLOYEE_ENTRY("employee_entry", "\u85aa\u4eba\u85aa\u4e8b\u5458\u5de5\u5165\u804c"),
    EMPLOYEE_UPDATE("employee_update", "\u85aa\u4eba\u85aa\u4e8b\u5458\u5de5\u5165\u804c"),
    EMPLOYEE_DELETE("employee_delete", "\u85aa\u4eba\u85aa\u4e8b\u5458\u5de5\u5220\u9664"),
    EMPLOYEE_DISMISS("employee_dismiss", "\u85aa\u4eba\u85aa\u4e8b\u5458\u5de5\u79bb\u804c"),
    EMPLOYEE_GROUP_ADD("employee_group_add", "\u85aa\u4eba\u85aa\u4e8b\u5458\u5de5\u5206\u7ec4\u5b57\u6bb5\u6dfb\u52a0"),
    EMPLOYEE_GROUP_UPDATE("employee_group_update", "\u85aa\u4eba\u85aa\u4e8b\u5458\u5de5\u5206\u7ec4\u5b57\u6bb5\u66f4\u65b0"),
    EMPLOYEE_GROUP_DELETE("employee_group_delete", "\u85aa\u4eba\u85aa\u4e8b\u5458\u5de5\u5206\u7ec4\u5b57\u6bb5\u5220\u9664"),
    DEPARTMENT_CREATE("department_create", "\u85aa\u4eba\u85aa\u4e8b\u90e8\u95e8\u521b\u5efa"),
    DEPARTMENT_UPDATE("department_update", "\u85aa\u4eba\u85aa\u4e8b\u90e8\u95e8\u66f4\u65b0"),
    DEPARTMENT_DELETE("department_delete", "\u85aa\u4eba\u85aa\u4e8b\u90e8\u95e8\u5220\u9664"),
    DEPARTMENT_ENABLE("department_enable", "\u85aa\u4eba\u85aa\u4e8b\u90e8\u95e8\u542f\u7528"),
    DEPARTMENT_DISABLE("department_disable", "\u85aa\u4eba\u85aa\u4e8b\u90e8\u95e8\u505c\u7528"),
    NOTIFY("notify", "\u6d88\u606f\u901a\u77e5"),
    FLOW_STEP("flow_step", "\u85aa\u4eba\u85aa\u4e8b\u6d41\u7a0b\u5ba1\u6279"),
    FLOW_PROCESS("flow_process", "\u85aa\u4eba\u85aa\u4e8b\u6d41\u7a0b\u5b8c\u7ed3");

    private String code;
    private String desc;

    private SalaryMessageType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static SalaryMessageType getEnum(String code) {
        Optional<SalaryMessageType> findFirst = Arrays.stream(SalaryMessageType.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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
        for (SalaryMessageType enums : SalaryMessageType.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

