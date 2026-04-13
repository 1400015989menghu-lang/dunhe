/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.exception;

import com.cornucopia.framework.exception.ResponseState;

public class MicroException
extends RuntimeException {
    private static final long serialVersionUID = -8889404787264391229L;
    private ResponseState status;

    public MicroException(ResponseState status) {
        super(status.getDesc());
        this.status = status;
    }

    public MicroException(String message) {
        this(ResponseState.Failure, message);
    }

    public MicroException(ResponseState status, String message) {
        super(message);
        this.status = status;
    }

    public ResponseState getStatus() {
        return this.status;
    }
}

