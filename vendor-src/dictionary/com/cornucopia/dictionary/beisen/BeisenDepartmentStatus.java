/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.beisen;

import java.util.Arrays;
import java.util.Optional;

public enum BeisenDepartmentStatus {
    ENABLE(1, "\u542f\u7528"),
    DISABLE(0, "\u7981\u7528");

    private int code;
    private String desc;

    private BeisenDepartmentStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static BeisenDepartmentStatus getEnum(int code) {
        Optional<BeisenDepartmentStatus> findFirst = Arrays.stream(BeisenDepartmentStatus.values()).filter(ct -> ct.code() == code).findFirst();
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

