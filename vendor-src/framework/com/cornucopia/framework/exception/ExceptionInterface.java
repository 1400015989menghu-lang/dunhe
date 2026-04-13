/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.exception;

import com.cornucopia.framework.utils.DateformatPattern;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public interface ExceptionInterface {
    public static final String EXCEPTION_ATTR = "exceptionContent";
    public static final DateFormat FMT = new SimpleDateFormat(DateformatPattern.DEFAULT.getPattern());
    public static final Integer EXCEPTION_LENGTH = 2500;
    public static final String SERVLET_NAME = "servletName";
    public static final String STATUS_CODE = "statusCode";
    public static final String REQUEST_URI = "requestUri";
    public static final String ERROR_MESSAGE = "errormessage";
    public static final String INVOKE_METHOD = "invoke_method";
}

