/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.cornucopia.framework.exception;

import com.cornucopia.framework.exception.ExceptionInterface;
import com.cornucopia.framework.exception.HookedException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExceptionUtil
implements ExceptionInterface {
    private static Logger log = LoggerFactory.getLogger(ExceptionUtil.class);

    public static void printTrace(Throwable throwable) {
        ExceptionUtil.printTrace(null, throwable);
    }

    public static void printDebug(Throwable throwable) {
        ExceptionUtil.printDebug(null, throwable);
    }

    public static void printInfo(Throwable throwable) {
        ExceptionUtil.printInfo(null, throwable);
    }

    public static void printWarn(Throwable throwable) {
        ExceptionUtil.printWarn(null, throwable);
    }

    public static void printError(Throwable throwable) {
        ExceptionUtil.printError(null, throwable);
    }

    public static void printTrace(String msg, Throwable throwable) {
        if (log.isTraceEnabled()) {
            log.trace(msg, throwable);
            ExceptionUtil.printLog(msg, throwable);
        }
    }

    public static void printDebug(String msg, Throwable throwable) {
        if (log.isDebugEnabled()) {
            log.debug(msg, throwable);
            ExceptionUtil.printLog(msg, throwable);
        }
    }

    public static void printInfo(String msg, Throwable throwable) {
        if (log.isInfoEnabled()) {
            log.info(msg, throwable);
            ExceptionUtil.printLog(msg, throwable);
        }
    }

    public static void printWarn(String msg, Throwable throwable) {
        if (log.isWarnEnabled()) {
            log.warn(msg, throwable);
            ExceptionUtil.printLog(msg, throwable);
        }
    }

    public static void printError(String msg, Throwable throwable) {
        if (log.isErrorEnabled()) {
            log.error(msg, throwable);
            ExceptionUtil.printLog(msg, throwable);
        }
    }

    protected static void printLog(String prompt, Throwable throwable) {
        log.info("caught  error {}", throwable);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement element = stackTrace[4];
        String invokeMethod = element.toString();
        HashMap<String, String> excepModel = new HashMap<String, String>();
        excepModel.put("errormessage", prompt);
        excepModel.put("invoke_method", invokeMethod);
    }

    public static void printStackTrace(Throwable ex, PrintWriter out, String msgDesc) {
        ExceptionUtil.printStackTrace(ex, out, msgDesc, true);
    }

    public static void printStackTrace(Throwable ex, PrintWriter out, String msgDesc, boolean trace) {
        if (ex instanceof InvocationTargetException && ((InvocationTargetException)ex).getTargetException() != null) {
            ex = ((InvocationTargetException)ex).getTargetException();
        }
        if (msgDesc != null && ex.getMessage() != null) {
            out.println(msgDesc + ":" + ex.getMessage());
        }
        if (trace) {
            ex.printStackTrace(out);
        }
    }

    public static void printStackTrace(Throwable ex, PrintStream out, String msgDesc) {
        ExceptionUtil.printStackTrace(ex, out, msgDesc, true);
    }

    public static void printStackTrace(Throwable ex, PrintStream out, String msgDesc, boolean trace) {
        String msg = ex.getMessage();
        if (msg == null) {
            msg = "" + ex;
        }
        out.println((msgDesc == null ? "" : msgDesc + ":") + msg);
        if (trace) {
            ExceptionUtil.getThrowable(ex).printStackTrace(out);
        }
    }

    public static void printStackTraceToFile(Throwable ex, String fileName) throws IOException {
        try (PrintStream out = new PrintStream(new FileOutputStream(fileName));){
            ex.printStackTrace(out);
        }
    }

    public static Throwable getThrowable(Throwable ex) {
        return ExceptionUtil.getThrowable(ex, false);
    }

    public static Throwable getThrowable(Throwable ex, boolean forceGetSourceThrowable) {
        while (ex != null) {
            if (ex instanceof InvocationTargetException && ((InvocationTargetException)ex).getTargetException() != null) {
                ex = ((InvocationTargetException)ex).getTargetException();
                continue;
            }
            if (ex instanceof HookedException) {
                boolean hasCause;
                boolean bl = hasCause = ((HookedException)ex).getCause() != null && (forceGetSourceThrowable || ((HookedException)ex).getExtMessage() == null);
                if (!hasCause) break;
                ex = ex.getCause();
                continue;
            }
            if (ex.getCause() == null) break;
            ex = ex.getCause();
        }
        return ex;
    }

    public static String traceToString(Throwable ex) {
        return ExceptionUtil.traceToString(null, ex);
    }

    public static String traceToString(Object message, Throwable ex) {
        StringWriter w = new StringWriter();
        PrintWriter out = new PrintWriter(w);
        if (message != null) {
            out.println(message);
        }
        if (ex != null) {
            ex.printStackTrace(out);
        }
        return w.toString();
    }

    public static String getMessage(Throwable ex) {
        String message;
        if (!(ex instanceof HookedException) || ((HookedException)ex).getExtMessage() == null) {
            ex = ExceptionUtil.getThrowable(ex);
        }
        if ((message = ex.getMessage()) == null || message.length() == 0) {
            message = ex.getClass().getName();
        }
        return message;
    }
}

