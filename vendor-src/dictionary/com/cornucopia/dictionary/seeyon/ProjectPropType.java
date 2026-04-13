/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum ProjectPropType {
    PRE_SALE("0", "\u552e\u524d"),
    UNDER_CONSTRUCTION("1", "\u5728\u5efa"),
    AFTER_SALE("2", "\u552e\u540e"),
    COMPREHENSIVE("4", "\u7efc\u5408\u4e8b\u9879"),
    P_R("3", "\u4ea7\u54c1\u7814\u53d1");

    private String type;
    private String desc;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private ProjectPropType(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static ProjectPropType getType(String type) {
        Optional<ProjectPropType> findFirst = Arrays.stream(ProjectPropType.values()).filter(ct -> type.equals(ct.getType())).findFirst();
        return findFirst.orElse(null);
    }
}

