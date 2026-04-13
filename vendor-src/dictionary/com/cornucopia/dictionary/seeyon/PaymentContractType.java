/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum PaymentContractType {
    DEVELOPMENT("1", "\u5f00\u53d1\u5206\u5305"),
    PROCUREMENT("2", "\u91c7\u8d2d\u5408\u540c(\u9879\u76ee)"),
    QUALIFICATION("3", "\u8d44\u8d28\u7c7b\u5408\u540c"),
    ADMINISTRATIVE("5", "\u884c\u653f\u7c7b\u5408\u540c"),
    SERVICE("0", "\u670d\u52a1\u5206\u5305"),
    AGENCY("6", "\u4ee3\u7406\u7c7b\u5408\u540c"),
    OTHER("7", "\u5176\u4ed6"),
    MARKET("4", "\u5e02\u573a\u7c7b\u5408\u540c");

    private String type;
    private String desc;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private PaymentContractType(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static PaymentContractType getType(String type) {
        Optional<PaymentContractType> findFirst = Arrays.stream(PaymentContractType.values()).filter(ct -> type.equals(ct.getType())).findFirst();
        return findFirst.orElse(null);
    }
}

