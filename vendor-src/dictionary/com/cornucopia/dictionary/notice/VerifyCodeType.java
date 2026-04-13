/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.notice;

import java.util.Arrays;
import java.util.Optional;

public enum VerifyCodeType {
    LOGIN(1, "\u767b\u5f55\u9a8c\u8bc1\u7801"),
    FIND_PASSWORD(2, "\u627e\u56de\u5bc6\u7801\u9a8c\u8bc1\u7801");

    private int code;
    private String desc;

    private VerifyCodeType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static VerifyCodeType getEnum(int code) {
        Optional<VerifyCodeType> findFirst = Arrays.stream(VerifyCodeType.values()).filter(ct -> ct.code() == code).findFirst();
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

