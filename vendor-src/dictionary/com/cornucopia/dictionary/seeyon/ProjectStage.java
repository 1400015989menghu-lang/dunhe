/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.seeyon;

import java.util.Arrays;
import java.util.Optional;

public enum ProjectStage {
    PRE_SALE("4727998742292221374", "\u8c03\u7814\u9636\u6bb5"),
    UNDER_CONSTRUCTION("1522770085759083", "\u5b9e\u65bd\u9636\u6bb5"),
    AFTER_SALE("-5722487383353700786", "\u8fdb\u573a\u9636\u6bb5"),
    COMPREHENSIVE("-2561549817196885956", "\u9a8c\u6536\u9636\u6bb5");

    private String type;
    private String desc;

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }

    private ProjectStage(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public static ProjectStage getType(String type) {
        Optional<ProjectStage> findFirst = Arrays.stream(ProjectStage.values()).filter(ct -> type.equals(ct.getType())).findFirst();
        return findFirst.orElse(null);
    }
}

