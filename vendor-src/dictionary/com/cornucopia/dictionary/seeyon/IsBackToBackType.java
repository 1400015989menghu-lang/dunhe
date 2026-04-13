/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum IsBackToBackType {
    TRUE("6866931149189957468", "\u662f"),
    FALSE("-5322334071999282167", "\u5426");

    private String type;
    private String desc;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private IsBackToBackType(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static IsBackToBackType getType(String type) {
        Optional<IsBackToBackType> findFirst = Arrays.stream(IsBackToBackType.values()).filter(ct -> type.equals(ct.getType())).findFirst();
        return findFirst.orElse(null);
    }
}

