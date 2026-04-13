/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonFormat
 *  com.fasterxml.jackson.annotation.JsonFormat$Shape
 */
package com.cornucopia.dictionary.notice;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Arrays;
import java.util.Optional;

@JsonFormat(shape=JsonFormat.Shape.OBJECT)
public enum MsgType {
    VERIFICATION_CODE(8, "\u9a8c\u8bc1\u7801"),
    NOTIFY_MESSAGE(9, "\u901a\u77e5\u6d88\u606f");

    private int type;
    private String desc;

    public int getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private MsgType(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static MsgType getMsgType(int type) {
        Optional<MsgType> findFirst = Arrays.stream(MsgType.values()).filter(ct -> type == ct.getType()).findFirst();
        return findFirst.orElse(null);
    }
}

