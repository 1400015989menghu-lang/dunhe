/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.context;

import com.cornucopia.framework.context.RequestEvent;
import com.cornucopia.framework.interceptor.LoginUser;

public class ReqContextParams {
    private static ThreadLocal<RequestEvent> threadSession = new ThreadLocal();

    public static void removeRequestEvent() {
        threadSession.remove();
    }

    public static String getTraceId() {
        RequestEvent requestEvent = threadSession.get();
        if (requestEvent == null) {
            return null;
        }
        return requestEvent.getTraceId();
    }

    public static void setTraceId(String traceId) {
        RequestEvent requestEvent = threadSession.get();
        if (requestEvent == null) {
            requestEvent = new RequestEvent();
        }
        requestEvent.setTraceId(traceId);
        threadSession.set(requestEvent);
    }

    public static LoginUser getLoginUser() {
        RequestEvent requestEvent = threadSession.get();
        if (requestEvent == null) {
            return null;
        }
        return requestEvent.getLoginUser();
    }

    public static void setRequestEvent(LoginUser loginUser) {
        RequestEvent requestEvent = threadSession.get();
        if (requestEvent == null) {
            requestEvent = new RequestEvent();
        }
        requestEvent.setLoginUser(loginUser);
        threadSession.set(requestEvent);
    }
}

