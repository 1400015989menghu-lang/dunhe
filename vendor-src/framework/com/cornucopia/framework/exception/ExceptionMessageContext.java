/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.exception;

import java.util.HashMap;
import java.util.Map;

public class ExceptionMessageContext {
    private static Map<String, ExceptionMessageInfo> exceptionMessageConfig = new HashMap<String, ExceptionMessageInfo>();

    public static void addExceptionMessageConfig(ExceptionMessageInfo exceptionMessageInfo) {
        exceptionMessageConfig.put(exceptionMessageInfo.getClassName(), exceptionMessageInfo);
    }

    public static void addExceptionMessageConfig(String className, boolean useGetMessage, boolean concatGetMessage, String defaultMessage) {
        ExceptionMessageInfo exceptionMessageInfo = new ExceptionMessageInfo(className, useGetMessage, concatGetMessage, defaultMessage);
        ExceptionMessageContext.addExceptionMessageConfig(exceptionMessageInfo);
    }

    public static String getExceptionCauseMessage(Throwable t, String defMessage, boolean concat) {
        if (defMessage == null) {
            defMessage = "\u7a0b\u5e8f\u5f02\u5e38 ";
        }
        try {
            String message = ExceptionMessageContext.getExceptionCauseMessage(t);
            if (message == null) {
                return defMessage;
            }
            if (concat) {
                return defMessage + "(" + message + ")";
            }
            return message;
        }
        catch (Throwable e) {
            e.printStackTrace();
            return defMessage;
        }
    }

    private static String getExceptionCauseMessage(Throwable t) {
        if (t == null) {
            return null;
        }
        ExceptionMessageInfo exceptionMessageInfo = exceptionMessageConfig.get(t.getClass().getName());
        if (exceptionMessageInfo != null) {
            if (exceptionMessageInfo.useGetMessage) {
                return t.getMessage();
            }
            if (exceptionMessageInfo.concatGetMessage) {
                return exceptionMessageInfo.getDefaultMessage() + ":" + t.getMessage();
            }
            return exceptionMessageInfo.getDefaultMessage();
        }
        Throwable cause = t.getCause();
        if (t == cause) {
            return null;
        }
        return ExceptionMessageContext.getExceptionCauseMessage(cause);
    }

    static {
        ExceptionMessageContext.addExceptionMessageConfig("java.net.SocketTimeoutException", false, false, "\u8c03\u7528\u8d85\u65f6");
        ExceptionMessageContext.addExceptionMessageConfig("java.net.ConnectTimeoutException", false, false, "\u8fde\u63a5\u8d85\u65f6");
        ExceptionMessageContext.addExceptionMessageConfig("java.net.ConnectException", false, false, "\u8fde\u63a5\u5931\u8d25");
        ExceptionMessageContext.addExceptionMessageConfig("java.lang.NullPointerException", false, false, "\u6570\u636e\u5f02\u5e38\u4e3a\u7a7a");
        ExceptionMessageContext.addExceptionMessageConfig("com.atom.framework.exception.ApiException", true, false, null);
        ExceptionMessageContext.addExceptionMessageConfig("com.atom.framework.exception.MicroException", true, false, null);
    }

    public static class ExceptionMessageInfo {
        String className;
        boolean useGetMessage;
        boolean concatGetMessage;
        String defaultMessage;

        public ExceptionMessageInfo(String className, boolean useGetMessage, boolean concatGetMessage, String defaultMessage) {
            this.className = className;
            this.concatGetMessage = concatGetMessage;
            this.useGetMessage = useGetMessage;
            this.defaultMessage = defaultMessage;
        }

        public String getClassName() {
            return this.className;
        }

        public void setClassName(String className) {
            this.className = className;
        }

        public boolean isConcatGetMessage() {
            return this.concatGetMessage;
        }

        public void setConcatGetMessage(boolean concatGetMessage) {
            this.concatGetMessage = concatGetMessage;
        }

        public boolean isUseGetMessage() {
            return this.useGetMessage;
        }

        public void setUseGetMessage(boolean useGetMessage) {
            this.useGetMessage = useGetMessage;
        }

        public String getDefaultMessage() {
            return this.defaultMessage;
        }

        public void setDefaultMessage(String defaultMessage) {
            this.defaultMessage = defaultMessage;
        }
    }
}

