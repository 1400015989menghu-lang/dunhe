/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.nc;

import java.util.Arrays;
import java.util.Optional;

public enum NcDepartmentStatus {
    ENABLE(101, "\u542f\u7528"),
    DISABLE(102, "\u7981\u7528"),
    DELETE(103, "\u5220\u9664");

    private int type;
    private String desc;

    public int getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private NcDepartmentStatus(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static NcDepartmentStatus getType(int type) {
        Optional<NcDepartmentStatus> findFirst = Arrays.stream(NcDepartmentStatus.values()).filter(ct -> type == ct.getType()).findFirst();
        return findFirst.orElse(null);
    }
}

