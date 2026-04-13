/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.ecology;

import java.util.Arrays;
import java.util.Optional;

public enum VehicleType {
    TYPE_0("\u9ad8\u94c1", "0"),
    TYPE_1("\u706b\u8f66", "1"),
    TYPE_2("\u98de\u673a", "2"),
    TYPE_3("\u6c7d\u8f66", "3"),
    TYPE_4("\u8f6e\u8239", "4"),
    TYPE_5("\u81ea\u9a7e", "5"),
    TYPE_6("\u5176\u4ed6", "6");

    private String code;
    private String desc;

    private VehicleType(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static VehicleType getEnum(String code) {
        if (code == null) {
            return null;
        }
        Optional<VehicleType> findFirst = Arrays.stream(VehicleType.values()).filter(ct -> ct.code().equals(code)).findFirst();
        return findFirst.isPresent() ? findFirst.get() : null;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}

