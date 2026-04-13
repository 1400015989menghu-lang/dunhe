/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum FinalSigningStatus {
    TRUE("6051888336288892498", "\u662f"),
    FALSE("7590194964904167315", "\u5426");

    private String type;
    private String desc;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private FinalSigningStatus(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static FinalSigningStatus getType(String type) {
        Optional<FinalSigningStatus> findFirst = Arrays.stream(FinalSigningStatus.values()).filter(ct -> type.equals(ct.getType())).findFirst();
        return findFirst.orElse(null);
    }
}

