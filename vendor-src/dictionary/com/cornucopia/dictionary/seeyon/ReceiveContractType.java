/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum ReceiveContractType {
    HARDWARE_INTEGRATION("4461428964903110751", "\u786c\u4ef6\u96c6\u6210"),
    INTERNAL("-8690574174884575017", "\u5185\u90e8\u5408\u540c"),
    SOFTWARE_PRODUCT("-3366234180580261533", "\u8f6f\u4ef6\u4ea7\u54c1"),
    SOFTWARE_INTEGRATION("3486033388554373493", "\u8f6f\u4ef6\u96c6\u6210"),
    R_AND_D("2820655080333331960", "\u7814\u53d1\u7c7b"),
    INTERFACE_DEVELOPMENT("-2912657323139250284", "\u63a5\u53e3\u5f00\u53d1"),
    TECHNICAL("-4758742989463663681", "\u6280\u672f\u670d\u52a1/\u5f00\u53d1"),
    MAINTENANCE("-286832637398990406", "\u7ef4\u62a4");

    private String type;
    private String desc;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private ReceiveContractType(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static ReceiveContractType getType(String type) {
        Optional<ReceiveContractType> findFirst = Arrays.stream(ReceiveContractType.values()).filter(ct -> type.equals(ct.getType())).findFirst();
        return findFirst.orElse(null);
    }
}

