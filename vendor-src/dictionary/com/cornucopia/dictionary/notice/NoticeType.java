/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.notice;

import java.util.Arrays;
import java.util.Optional;

public enum NoticeType {
    SMS(1, "\u77ed\u4fe1"),
    APP(2, "\u5e94\u7528\u6d88\u606f"),
    WX(3, "\u5fae\u4fe1\u6d88\u606f"),
    Email(4, "\u90ae\u4ef6");

    private int code;
    private String name;

    private NoticeType(int code, String name) {
        this.code = code;
        this.name = name;
    }

    public static NoticeType getEnum(int code) {
        Optional<NoticeType> findFirst = Arrays.stream(NoticeType.values()).filter(ct -> ct.getCode() == code).findFirst();
        return findFirst.isPresent() ? findFirst.get() : null;
    }

    public int getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }
}

