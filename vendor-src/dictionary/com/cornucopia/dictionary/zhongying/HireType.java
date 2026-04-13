/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.zhongying;

import java.util.Arrays;
import java.util.Optional;

public enum HireType {
    TYPE0(0, "\u6b63\u5f0f"),
    TYPE10(10, "\u5b9e\u4e60"),
    TYPE11(11, "\u52b3\u52a1"),
    TYPE12(12, "\u987e\u95ee"),
    TYPE13(13, "\u8fd4\u8058"),
    TYPE14(14, "\u5916\u5305");

    private int code;
    private String desc;

    private HireType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static HireType getEnum(int code) {
        Optional<HireType> findFirst = Arrays.stream(HireType.values()).filter(ct -> ct.code() == code).findFirst();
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

