/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.context.annotation.Configuration
 */
package com.cornucopia.framework.interceptor;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoginUtils {
    private static String applicationName;

    @Value(value="${spring.application.name}")
    public void setApplicationName(String applicationName) {
        if (LoginUtils.applicationName == null) {
            LoginUtils.applicationName = applicationName;
        }
    }

    public static String getSystemUserKey(String systemUserId) {
        return applicationName + ":" + "login" + ":" + "systemUser" + ":" + systemUserId;
    }

    public static String getSessionKey(String sessionId) {
        return applicationName + ":" + "login" + ":" + "session" + ":" + sessionId;
    }

    public static String makeSingleSessionId(String systemUserId, String sessionId) {
        return systemUserId + "-" + sessionId;
    }
}

