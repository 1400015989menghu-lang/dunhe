/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.salary;

import java.util.Arrays;
import java.util.Optional;

public enum SalaryGroupInfoValueType {
    VALUE(0, "\u503c"),
    NAME(1, "\u540d\u79f0");

    private int code;
    private String desc;

    private SalaryGroupInfoValueType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static SalaryGroupInfoValueType getEnum(int code) {
        Optional<SalaryGroupInfoValueType> findFirst = Arrays.stream(SalaryGroupInfoValueType.values()).filter(ct -> ct.code() == code).findFirst();
        return findFirst.isPresent() ? findFirst.get() : null;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}

