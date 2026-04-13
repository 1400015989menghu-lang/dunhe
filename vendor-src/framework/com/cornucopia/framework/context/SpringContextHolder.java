/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.PostConstruct
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.context.ApplicationContext
 *  org.springframework.context.ApplicationContextAware
 *  org.springframework.context.annotation.DependsOn
 *  org.springframework.stereotype.Component
 */
package com.cornucopia.framework.context;

import java.util.Map;
import javax.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Component;

@DependsOn(value={"zookeeperHandle"})
@Component(value="springContextHolder")
public class SpringContextHolder
implements ApplicationContextAware {
    private static final Logger log = LoggerFactory.getLogger(SpringContextHolder.class);
    private static ApplicationContext applicationContext;

    public void setApplicationContext(ApplicationContext applicationContext) {
        SpringContextHolder.applicationContext = applicationContext;
    }

    public static ApplicationContext getApplicationContext() {
        SpringContextHolder.checkApplicationContext();
        return applicationContext;
    }

    public static Object getBean(String beanName) {
        Object obj = null;
        if (null != applicationContext) {
            obj = applicationContext.getBean(beanName);
        }
        return obj;
    }

    public static Object getBean(String beanName, Object ... args) {
        Object obj = null;
        if (null != applicationContext) {
            obj = applicationContext.getBean(beanName, args);
        }
        return obj;
    }

    public static <T> T getBean(Class<T> beanClass) {
        Object obj = null;
        if (null != applicationContext) {
            obj = applicationContext.getBean(beanClass);
        }
        return (T)obj;
    }

    public static <T> Map<String, T> getBeans(Class<T> beanClass) {
        Map map = null;
        if (null != applicationContext) {
            map = applicationContext.getBeansOfType(beanClass);
        }
        return map;
    }

    public static <T> T getBean(String beanName, Class<T> clsType) {
        Object obj = null;
        if (null != applicationContext) {
            obj = applicationContext.getBean(beanName, clsType);
        }
        return (T)obj;
    }

    public static <T> T getBean(Class<T> requiredType, Object ... args) {
        Object obj = null;
        if (null != applicationContext) {
            obj = applicationContext.getBean(requiredType, args);
        }
        return (T)obj;
    }

    public static boolean containsBean(String name) {
        return applicationContext == null ? false : SpringContextHolder.getApplicationContext().containsBean(name);
    }

    @PostConstruct
    public void init() throws Exception {
        log.info(">>>>>>>>>>>>>\u5f00\u59cb\u6267\u884cSpringContextHolder\u7c7b\u7684init()\u65b9\u6cd5");
    }

    private static void checkApplicationContext() {
        if (applicationContext == null) {
            throw new IllegalStateException("applicaitonContext\u672a\u6ce8\u5165,\u8bf7\u5728applicationContext.xml\u4e2d\u5b9a\u4e49SpringContextHolder");
        }
    }
}

