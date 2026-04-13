/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.cloudhub;

import com.cornucopia.dictionary.cloudhub.HoseChannel;
import java.util.Arrays;
import java.util.Optional;

public enum ApiJobLevel {
    DEPARTMENT_MANAGER("\u90e8\u95e8\u4e3b\u7ba1", "ezocPc10KtD400", "hKMcUQxXBRpM00", "ID_3rCqcEsTy10", "ID_3gNyzn09reA");

    private String code;
    private String dalianRoleId;
    private String jilinRoleId;
    private String hubeiRoleId;
    private String hunanRoleId;

    private ApiJobLevel(String code, String dalianRoleId, String jilinRoleId, String hubeiRoleId, String hunanRoleId) {
        this.code = code;
        this.dalianRoleId = dalianRoleId;
        this.jilinRoleId = jilinRoleId;
        this.hubeiRoleId = hubeiRoleId;
        this.hunanRoleId = hunanRoleId;
    }

    public static ApiJobLevel getEnum(String code) {
        Optional<ApiJobLevel> findFirst = Arrays.stream(ApiJobLevel.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
        return findFirst.isPresent() ? findFirst.get() : null;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getRoleId(String channel) {
        if (HoseChannel.DALIAN.getCode().equals(channel)) {
            return this.dalianRoleId;
        }
        if (HoseChannel.JILIN.getCode().equals(channel)) {
            return this.jilinRoleId;
        }
        if (HoseChannel.HUBEI.getCode().equals(channel)) {
            return this.hubeiRoleId;
        }
        if (HoseChannel.HUNAN.getCode().equals(channel)) {
            return this.hunanRoleId;
        }
        return null;
    }
}

