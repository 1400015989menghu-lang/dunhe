/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.context;

import com.cornucopia.framework.interceptor.LoginUser;

public class RequestEvent {
    private String traceId;
    private LoginUser loginUser;

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }

    public LoginUser getLoginUser() {
        return this.loginUser;
    }

    public void setLoginUser(LoginUser loginUser) {
        this.loginUser = loginUser;
    }
}

