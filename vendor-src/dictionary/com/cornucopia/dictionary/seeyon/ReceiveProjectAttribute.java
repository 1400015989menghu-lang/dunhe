/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum ReceiveProjectAttribute {
    O1("", "\u552e\u524d", "ID_3xEc60WyR9g"),
    O2("-7775850939282077087", "\u5728\u5efa", "ID_3xEepKA1puw"),
    O3("5574161310148610748", "\u552e\u540e", "ID_3xEbNW3GcLw"),
    O4("-5754306082940369030", "\u4ea7\u54c1\u7814\u53d1", "ID_3xEbmxnM_GM"),
    O5("5638533942503427851", "\u7efc\u5408\u4e8b\u9879", "ID_3xEepKA2quw");

    private String type;
    private String desc;
    private String other;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getOther() {
        return this.other;
    }

    private ReceiveProjectAttribute(String type, String desc, String other) {
        this.type = type;
        this.desc = desc;
        this.other = other;
    }

    public static ReceiveProjectAttribute getType(String type) {
        Optional<ReceiveProjectAttribute> findFirst = Arrays.stream(ReceiveProjectAttribute.values()).filter(ct -> ct.getType().equals(type)).findFirst();
        return findFirst.orElse(O1);
    }
}

