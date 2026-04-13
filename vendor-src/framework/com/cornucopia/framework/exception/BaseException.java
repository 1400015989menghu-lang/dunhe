/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.exception;

public class BaseException
extends RuntimeException {
    private static final long serialVersionUID = 3811734523344611043L;
    protected String errorCode;

    public BaseException() {
    }

    public BaseException(String s) {
        super(s);
    }

    public BaseException(Throwable ex) {
        this(null, null, ex);
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public BaseException(String message, Throwable ex) {
        super(message, ex);
    }

    public BaseException(String code, String message, Throwable ex) {
        super(message, ex);
        this.errorCode = code;
    }

    @Override
    public String getMessage() {
        return this.errorCode == null ? super.getMessage() : "[" + this.errorCode + "]" + super.getMessage();
    }
}

