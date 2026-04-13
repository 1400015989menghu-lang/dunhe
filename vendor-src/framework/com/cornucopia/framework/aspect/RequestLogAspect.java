/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSON
 *  javax.servlet.http.HttpServletRequest
 *  org.aspectj.lang.JoinPoint
 *  org.aspectj.lang.ProceedingJoinPoint
 *  org.aspectj.lang.annotation.Around
 *  org.aspectj.lang.annotation.Aspect
 *  org.aspectj.lang.annotation.Pointcut
 *  org.aspectj.lang.reflect.CodeSignature
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.stereotype.Component
 *  org.springframework.util.StringUtils
 *  org.springframework.web.context.request.RequestContextHolder
 *  org.springframework.web.context.request.ServletRequestAttributes
 */
package com.cornucopia.framework.aspect;

import com.alibaba.fastjson.JSON;
import com.cornucopia.framework.annotation.RequestLog;
import com.cornucopia.framework.utils.IpUtils;
import java.math.BigDecimal;
import javax.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.CodeSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class RequestLogAspect {
    private static final Logger log = LoggerFactory.getLogger(RequestLogAspect.class);

    @Pointcut(value="execution(* com.cornucopia.controller..*.*(..)) && @annotation(requestLog)")
    public void pointcut(RequestLog requestLog) {
    }

    @Around(value="pointcut(requestLog)")
    public Object processRequestLog(ProceedingJoinPoint proceedingJoinPoint, RequestLog requestLog) throws Throwable {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes)RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        long startTime = System.currentTimeMillis();
        log.info("===============\u8bf7\u6c42\u5f00\u59cb===============");
        log.info("\u8bf7\u6c42URL={},\u8bf7\u6c42\u65b9IP={},\u8bf7\u6c42\u6765\u6e90={}", new Object[]{request.getRequestURL().toString(), IpUtils.getIpAddr(request), request.getHeader("Sources")});
        log.info("\u8bf7\u6c42\u7c7b\u578b={},\u8bf7\u6c42\u7684\u51fd\u6570={}", (Object)request.getMethod(), (Object)String.format("%s.%s", proceedingJoinPoint.getSignature().getDeclaringTypeName(), proceedingJoinPoint.getSignature().getName()));
        log.info("\u8bf7\u6c42\u53c2\u6570={}", (Object)this.logParam((JoinPoint)proceedingJoinPoint));
        Object result = proceedingJoinPoint.proceed();
        long timeCost = System.currentTimeMillis() - startTime;
        log.info("\u63a5\u53e3\u8017\u65f6={}ms", (Object)timeCost);
        log.info("===============\u8bf7\u6c42\u7ed3\u675f===============");
        return result;
    }

    private boolean isBasicType(Class<?> clazz) {
        return clazz.isPrimitive() || clazz == String.class || clazz == Byte.class || clazz == Short.class || clazz == Integer.class || clazz == Long.class || clazz == Float.class || clazz == Double.class || clazz == Boolean.class || clazz == BigDecimal.class;
    }

    private String logParam(JoinPoint joinPoint) {
        Object[] paramsArgsValue = joinPoint.getArgs();
        String[] paramsArgsName = ((CodeSignature)joinPoint.getSignature()).getParameterNames();
        if (paramsArgsName == null || paramsArgsName.length == 0 || paramsArgsValue == null || paramsArgsValue.length == 0) {
            return "{}";
        }
        StringBuffer buffer = new StringBuffer();
        boolean isFirst = true;
        for (int i = 0; i < paramsArgsName.length; ++i) {
            String name = paramsArgsName[i];
            Object value = paramsArgsValue[i];
            if (value == null) {
                if (isFirst) {
                    buffer.append("{");
                    buffer.append("\"" + name + "\":");
                    isFirst = false;
                } else {
                    buffer.append(",\"" + name + "\":");
                }
                buffer.append("null");
                continue;
            }
            if (this.isBasicType(value.getClass())) {
                if (isFirst) {
                    buffer.append("{");
                    buffer.append("\"" + name + "\":");
                    isFirst = false;
                } else {
                    buffer.append(",\"" + name + "\":");
                }
                if (value.getClass() == String.class) {
                    buffer.append("\"" + value + "\"");
                    continue;
                }
                buffer.append(JSON.toJSONString((Object)value));
                continue;
            }
            String className = value.getClass().getName();
            if (className.contains("tandardMultipartHttpServletRequest$StandardMultipartFile")) {
                if (isFirst) {
                    buffer.append("{");
                    buffer.append("\"" + name + "\":");
                    isFirst = false;
                    continue;
                }
                buffer.append(",\"" + name + "\":");
                continue;
            }
            if (className.contains("RequestFacade") || className.contains("ResponseFacade")) continue;
            if (isFirst) {
                buffer.append("{");
                buffer.append("\"" + name + "\":");
                isFirst = false;
            } else {
                buffer.append(",\"" + name + "\":");
            }
            buffer.append("\"" + JSON.toJSONString((Object)value) + "\"");
        }
        if (StringUtils.hasLength((CharSequence)buffer)) {
            buffer.append("}");
        }
        return buffer.toString();
    }
}

