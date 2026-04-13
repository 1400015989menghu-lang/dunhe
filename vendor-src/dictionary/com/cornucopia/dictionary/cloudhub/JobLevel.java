/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.dictionary.cloudhub;

import com.cornucopia.dictionary.cloudhub.HoseChannel;
import java.util.Arrays;
import java.util.Optional;

public enum JobLevel {
    JUNIOR_SUPERVISOR("\u521d\u7ea7\u4e3b\u7ba1", "-ngcPbPnH0C400", "TFgcUU6vd4uc00", "ID_3rCqcEsZP10", "ID_3gNyzn0vi7k"),
    SHOPPING_GUIDE("\u5bfc\u8d2d", "nSEcPbPnH0Lo00", "kuYcUU6vjsL400", "ID_3rCqEzFOIlg", "ID_3gNyvGAv79w"),
    NON_MANAGEMENT_LEVEL("\u975e\u7ba1\u7406\u7b49\u7ea7", "5UIcPbPnH0HI00", "M9IcUU5COJ-I00", "ID_3rCq$RnEANw", "ID_3gNyzn0t41s"),
    BRANCH_GENERAL_MANAGER("\u5206\u516c\u53f8\u603b\u7ecf\u7406", "AdYcPbL-_xIE00", "u4scUU6QkwUk00", "ID_3rCsDa0mxVw", "ID_3gNzq0kdO24"),
    SENIOR_MANAGER("\u9ad8\u7ea7\u7ecf\u7406", "e2wcPbL-_xuM00", "bnYcUU7TbQ0400", "ID_3rCqm_sRyzw", "ID_3gNzrYEiD84"),
    SENIOR_DIRECTOR("\u9ad8\u7ea7\u4e3b\u7ba1", "z78cPbQjrY0k00", "v8EcUUaTXpS800", "ID_3rCt8gy6nAw", "ID_3gNyKJ1qz9M"),
    MANAGER("\u7ecf\u7406", "KaQcPbMPtFRc00", "aAscUUdp-YmY00", "ID_3rCqm_sRUzw", "ID_3gNz5xAoj6s"),
    PROVINCIAL_COMPANY_GENERAL_MANAGER("\u7701\u516c\u53f8\u603b\u7ecf\u7406", "8ygcPbLP0BiQ00", "95wcUU7ei1DQ00", "ID_3rCqEzFMklg", "ID_3gNzraJkjfA"),
    BUSINESS_DEPARTMENT_GENERAL_MANAGER("\u4e8b\u4e1a\u90e8\u603b\u7ecf\u7406", "np4cPbLKgZ1o00", "SDIcUU8iJkz000", "ID_3rCt8gy4BAw", "ID_3gNzCNshO6w"),
    SUPERVISOR("\u4e3b\u7ba1", "srwcPbQjrY7M00", "VjMcUU8iJk-A00", "ID_3rCrGh7vRuM", "ID_3gNz6SQ1H9A"),
    DIRECTOR("\u603b\u76d1", "JKccPbLP0B9800", "PMUcUU7TbRKE00", "ID_3rCt8gy4ZAw", "ID_3gNzJU41$38");

    private String code;
    private String dalianRoleId;
    private String jilinRoleId;
    private String hubeiRoleId;
    private String hunanRoleId;

    private JobLevel(String code, String dalianRoleId, String jilinRoleId, String hubeiRoleId, String hunanRoleId) {
        this.code = code;
        this.dalianRoleId = dalianRoleId;
        this.jilinRoleId = jilinRoleId;
        this.hubeiRoleId = hubeiRoleId;
        this.hunanRoleId = hunanRoleId;
    }

    public static JobLevel getEnum(String code) {
        Optional<JobLevel> findFirst = Arrays.stream(JobLevel.values()).filter(ct -> ct.getCode().equals(code)).findFirst();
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

