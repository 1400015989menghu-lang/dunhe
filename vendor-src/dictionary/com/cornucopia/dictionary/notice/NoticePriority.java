/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.notice;

import java.util.Arrays;
import java.util.Optional;

public enum NoticePriority {
    First(1, "\u4e00\u7ea7"),
    Second(2, "\u4e8c\u7ea7"),
    Third(3, "\u4e09\u7ea7"),
    FourTh(4, "\u56db\u7ea7"),
    Fifth(5, "\u4e94\u7ea7");

    private int code;
    private String desc;

    private NoticePriority(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return this.code;
    }

    public String getDesc() {
        return this.desc;
    }

    public static NoticePriority getEnum(int code) {
        Optional<NoticePriority> findFirst = Arrays.stream(NoticePriority.values()).filter(ct -> ct.getCode() == code).findFirst();
        return findFirst.isPresent() ? findFirst.get() : null;
    }
}

