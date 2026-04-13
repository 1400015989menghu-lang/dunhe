/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonFormat
 *  com.fasterxml.jackson.annotation.JsonFormat$Shape
 */
package com.cornucopia.dictionary.hose;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Arrays;
import java.util.Optional;

@JsonFormat(shape=JsonFormat.Shape.OBJECT)
public enum OpenAPIType {
    APP(1, "\u6613\u5feb\u62a5\u72ec\u7acb\u7248"),
    DD(2, "\u9489\u9489"),
    WX(3, "\u4f01\u4e1a\u5fae\u4fe1"),
    KD_CLOUD(4, "\u4e91\u4e4b\u5bb6"),
    DD_ENTERPRISE(5, "\u9489\u9489\u4f01\u4e1a\u81ea\u5efa\u5e94\u7528");

    private int code;
    private String desc;

    private OpenAPIType(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int code() {
        return this.code;
    }

    public String desc() {
        return this.desc;
    }

    public static OpenAPIType getEnum(int code) {
        Optional<OpenAPIType> findFirst = Arrays.stream(OpenAPIType.values()).filter(ct -> ct.code() == code).findFirst();
        return findFirst.isPresent() ? findFirst.get() : null;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}

