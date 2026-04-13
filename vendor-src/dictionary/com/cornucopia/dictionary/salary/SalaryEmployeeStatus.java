/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.salary;

import java.util.Arrays;
import java.util.Optional;

public enum SalaryEmployeeStatus {
    ON_THE_JOB(0, "\u5728\u804c"),
    RESIGN(1, "\u79bb\u804c"),
    TO_BE_HIRED(2, "\u5f85\u5165\u804c"),
    DELETE(8, "\u5220\u9664");

    private int code;
    private String desc;

    private SalaryEmployeeStatus(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static SalaryEmployeeStatus getEnum(int code) {
        Optional<SalaryEmployeeStatus> findFirst = Arrays.stream(SalaryEmployeeStatus.values()).filter(ct -> ct.code() == code).findFirst();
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

