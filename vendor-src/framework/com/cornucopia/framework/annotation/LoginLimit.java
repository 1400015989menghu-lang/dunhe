/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.METHOD})
@Retention(value=RetentionPolicy.RUNTIME)
@Inherited
@Documented
public @interface LoginLimit {
    public String serviceName();

    public String accountKey() default "";

    public int count() default 0;

    public int time() default 0;

    public int limitTime() default 0;

    public String message() default "";
}

