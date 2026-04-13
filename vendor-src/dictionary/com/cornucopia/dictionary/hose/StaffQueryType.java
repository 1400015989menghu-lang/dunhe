/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonFormat
 *  com.fasterxml.jackson.annotation.JsonFormat$Shape
 */
package com.cornucopia.dictionary.hose;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Arrays;
import java.util.Optional;

@JsonFormat(shape=JsonFormat.Shape.OBJECT)
public enum StaffQueryType {
    STAFF_ID("STAFFID", "\u5458\u5de5ID"),
    CODE("CODE", "\u5de5\u53f7"),
    MAIL("MAIL", "\u90ae\u7bb1"),
    CELLPHONE("CELLPHONE", "\u624b\u673a\u53f7"),
    USER_ID("USERID", "\u7b2c\u4e09\u65b9ID");

    private String code;
    private String desc;

    private StaffQueryType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static StaffQueryType getEnum(int code) {
        Optional<StaffQueryType> findFirst = Arrays.stream(StaffQueryType.values()).filter(ct -> ct.code().equals(code)).findFirst();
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

    public void setDesc(String desc) {
        this.desc = desc;
    }
}

