/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum ImportanceLevel {
    DEPARTMENT("0", "\u516c\u53f8\u7ea7"),
    COMPANY("1", "\u90e8\u95e8\u7ea7");

    private String type;
    private String desc;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private ImportanceLevel(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static ImportanceLevel getType(String type) {
        Optional<ImportanceLevel> findFirst = Arrays.stream(ImportanceLevel.values()).filter(ct -> type.equals(ct.getType())).findFirst();
        return findFirst.orElse(null);
    }
}

