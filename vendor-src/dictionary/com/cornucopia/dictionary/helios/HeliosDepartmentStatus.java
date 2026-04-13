/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.helios;

import java.util.Arrays;
import java.util.Optional;

public enum HeliosDepartmentStatus {
    ENABLE(101, "\u542f\u7528"),
    DISABLE(102, "\u7981\u7528"),
    DELETE(103, "\u5220\u9664");

    private int code;
    private String desc;

    private HeliosDepartmentStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static HeliosDepartmentStatus getEnum(int code) {
        Optional<HeliosDepartmentStatus> findFirst = Arrays.stream(HeliosDepartmentStatus.values()).filter(ct -> ct.code() == code).findFirst();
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

