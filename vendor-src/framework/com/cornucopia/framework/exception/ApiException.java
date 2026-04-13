/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.exception;

import com.cornucopia.framework.exception.ResponseState;

public class ApiException
extends RuntimeException {
    private static final long serialVersionUID = -8889404787264391229L;
    private ResponseState status;

    public ApiException(ResponseState status) {
        super(status.getDesc());
        this.status = status;
    }

    public ApiException(String message) {
        super(message);
        this.status = ResponseState.Failure;
    }

    public ApiException(ResponseState status, String message) {
        super(message);
        this.status = status;
    }

    public ResponseState getStatus() {
        return this.status;
    }
}

