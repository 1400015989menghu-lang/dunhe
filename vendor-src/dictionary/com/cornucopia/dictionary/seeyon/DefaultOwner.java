/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum DefaultOwner {
    PROJECT("eykcEbGRzQnQ00:X6wcHo9HQ8Vw00", "\u738b\u4e3d"),
    RECEIVE_CONTRACT("eykcEbGRzQnQ00:X6wcHo9HQ8Vw00", "\u738b\u4e3d"),
    PAYMENT_CONTRACT("eykcEbGRzQnQ00:MFocHo9HQ8VU00", "\u5b59\u5bb6\u5f3a");

    private String type;
    private String desc;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private DefaultOwner(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static DefaultOwner getType(String type) {
        Optional<DefaultOwner> findFirst = Arrays.stream(DefaultOwner.values()).filter(ct -> ct.getType().equals(type)).findFirst();
        return findFirst.orElse(null);
    }
}

