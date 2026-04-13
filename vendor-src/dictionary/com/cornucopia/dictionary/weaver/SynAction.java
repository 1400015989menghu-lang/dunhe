/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.weaver;

import java.util.Arrays;
import java.util.Optional;

public enum SynAction {
    ADD(1, "add"),
    EDIT(2, "edit"),
    DELETE(3, "delete");

    private int type;
    private String desc;

    public int getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private SynAction(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static SynAction getType(int type) {
        Optional<SynAction> findFirst = Arrays.stream(SynAction.values()).filter(ct -> type == ct.getType()).findFirst();
        return findFirst.orElse(null);
    }
}

