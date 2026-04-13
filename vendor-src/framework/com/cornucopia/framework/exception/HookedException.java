/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.exception;

import com.cornucopia.framework.exception.BaseException;
import com.cornucopia.framework.exception.ExceptionUtil;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;

public class HookedException
extends BaseException {
    private static final long serialVersionUID = -5746481723510077158L;
    private String extMessage;
    public boolean extMsgOnly;

    public HookedException() {
    }

    public HookedException(String s) {
        super(s);
    }

    public HookedException(Throwable ex) {
        this(null, ex);
    }

    public HookedException(Throwable ex, String extMessage) {
        this(extMessage, ex);
    }

    public HookedException(String extMessage, Throwable ex) {
        super(ex == null ? extMessage : ex.getMessage(), ex);
        this.extMessage = extMessage;
    }

    public HookedException(String errorCode, String extMessage, Throwable ex) {
        super(errorCode, ex == null ? extMessage : ex.getMessage(), ex);
        this.extMessage = extMessage;
    }

    public void setExtMessage(String extMessage) {
        this.extMessage = extMessage;
    }

    public String getExtMessage() {
        return this.extMessage;
    }

    public void addExtMessage(String extMessage) {
        this.extMessage = this.extMessage == null ? extMessage : this.extMessage + " " + extMessage;
    }

    @Override
    public String getMessage() {
        if (this.extMsgOnly && this.extMessage != null) {
            return this.extMessage;
        }
        String msg = super.getMessage();
        if (msg == null || msg.equals(this.extMessage)) {
            return this.extMessage;
        }
        if (this.extMessage != null) {
            msg = msg + " " + this.extMessage;
        }
        return msg;
    }

    @Override
    public String toString() {
        String message;
        String s = this.getClass().getName();
        Throwable ex = this.getCause();
        if (ex != null) {
            s = s + "(" + ex.getClass().getName() + ")";
        }
        return (message = this.getMessage()) != null ? s + ": " + message : s;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void printStackTrace(PrintStream s) {
        PrintStream printStream = s;
        synchronized (printStream) {
            Throwable ex = this.getCause();
            if (ex != null) {
                if (this.extMessage != null) {
                    s.println(this.extMessage);
                }
                ex.printStackTrace(s);
            } else {
                super.printStackTrace(s);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void printStackTrace(PrintWriter s) {
        PrintWriter printWriter = s;
        synchronized (printWriter) {
            Throwable ex = this.getCause();
            if (ex != null) {
                if (this.extMessage != null) {
                    s.println(this.extMessage);
                }
                ex.printStackTrace(s);
            } else {
                super.printStackTrace(s);
            }
        }
    }

    public static RuntimeException toRuntimeException(Throwable ex) {
        return HookedException.toRuntimeException(ex, null);
    }

    public static RuntimeException toRuntimeException(Throwable ex, String moreMessage) {
        if (moreMessage == null) {
            ex = ExceptionUtil.getThrowable(ex);
        }
        if (ex instanceof InvocationTargetException && ((InvocationTargetException)ex).getTargetException() != null) {
            ex = ((InvocationTargetException)ex).getTargetException();
        }
        if (ex instanceof RuntimeException && moreMessage == null) {
            return (RuntimeException)ex;
        }
        return new HookedException(ex, moreMessage);
    }
}

