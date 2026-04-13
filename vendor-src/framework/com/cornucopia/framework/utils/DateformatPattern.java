/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils;

public enum DateformatPattern {
    DEFAULT("yyyy-MM-dd HH:mm:ss"),
    FMT_0("yyyyMMddHHmmss"),
    FMT_1("yyyy-MM-dd HH:mm:ss:SSS"),
    FMT_2("HH:mm:ss");

    private String pattern;

    private DateformatPattern(String pattern) {
        this.pattern = pattern;
    }

    public String getPattern() {
        return this.pattern;
    }
}

