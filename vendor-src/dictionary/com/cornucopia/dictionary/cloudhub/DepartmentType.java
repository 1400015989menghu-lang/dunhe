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

public enum DepartmentType {
    VIVO("5d48d8d5e4b05c693ac5bbb6", "\u541b\u7f8evivo"),
    VIVO_BUSINESS("87e70de9-0729-47e5-9b18-ce3569d560f3", "vivo\u4e8b\u4e1a\u90e8"),
    INDIAN("5daf9315-fa8e-11eb-8a77-ecf4bbea1498", "\u5370\u5ea6\u516c\u53f8"),
    HEADQUARTERS("52530b8a-2059-4b08-8d73-b7bc75169ba2", "\u672c\u90e8"),
    WITHOUT("54cb21fd-b1f8-11ea-a634-ecf4bbea149a", "\u65e0\u90e8\u95e8"),
    DALIAN("cb6a01a8-8908-4b07-b3d8-c9d414644c59", "\u5927\u8fde\u7701\u516c\u53f8"),
    HUBEI("64741dc8-14a5-491b-95ec-a460bf7b24af", "\u6e56\u5317\u7701\u516c\u53f8"),
    HUBEI_HEADQUARTERS("16228d70-94dc-4a61-8bc0-5b6b17abae85", "\u6e56\u5317\u7701\u516c\u53f8\u672c\u90e8"),
    JILIN("10bcb377-c6bd-4b91-9011-0d15117efefe", "\u5409\u6797\u7701\u516c\u53f8"),
    JILIN_HEADQUARTERS("34db83ff-248b-4d4e-880a-0e2d9ea6585d", "\u5409\u6797\u7701\u516c\u53f8\u672c\u90e8"),
    HUNAN("683e4d6d-97df-4668-8846-2937179cca42", "\u6e56\u5357\u7701\u516c\u53f8"),
    HUNAN_HEADQUARTERS("f99e7a85-0cc7-4ae9-a11e-b439faba736e", "\u6e56\u5357\u7701\u516c\u53f8\u672c\u90e8"),
    FRENCH("9fcee8d3-fc73-11e9-a634-ecf4bbea149a", "\u6cd5\u56fd\u516c\u53f8");

    private String code;
    private String desc;

    private DepartmentType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static DepartmentType getEnum(String code) {
        Optional<DepartmentType> findFirst = Arrays.stream(DepartmentType.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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
        for (DepartmentType enums : DepartmentType.values()) {
            sb.append("{\"code\":").append(enums.code).append(",");
            sb.append("\"desc\":\"").append(enums.desc).append("\"},");
        }
        return sb.length() > 1 ? JSONArray.parseArray((String)sb.deleteCharAt(sb.length() - 1).append("]").toString()) : new JSONArray();
    }
}

