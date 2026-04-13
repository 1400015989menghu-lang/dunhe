/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.http.HttpServletRequest
 *  javax.servlet.http.HttpServletResponse
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.core.annotation.Order
 *  org.springframework.web.servlet.HandlerInterceptor
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistration
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistry
 *  org.springframework.web.servlet.config.annotation.WebMvcConfigurer
 */
package com.cornucopia.framework.interceptor;

import com.cornucopia.framework.interceptor.SensitiveWord;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Order(value=0)
@Configuration
@ConditionalOnProperty(name={"com.cornucopia.injectInterceptor"}, havingValue="true")
public class InjectionInterceptor
implements WebMvcConfigurer {
    private static final Logger log = LoggerFactory.getLogger(InjectionInterceptor.class);
    private static final String RESULT_MESSAGE = "{\"state\": 1,\"desc\": \"\u975e\u6cd5\u8bf7\u6c42\"}";
    private static final String[] SENSITIVE_WORD = new String[]{"master", "truncate", "insert", "select", "delete", "update", "declare", "alert", "alter", "drop", "database", "length"};
    private final SensitiveWord sensitiveWord = new SensitiveWord(new HashSet<String>(Arrays.asList(SENSITIVE_WORD)));

    @Bean
    public SqlInjectionInterceptor getSqlInjectionInterceptor() {
        return new SqlInjectionInterceptor();
    }

    public void addInterceptors(InterceptorRegistry registry) {
        InterceptorRegistration addInterceptor = registry.addInterceptor((HandlerInterceptor)this.getSqlInjectionInterceptor());
        addInterceptor.addPathPatterns(new String[]{"/**"});
    }

    private class SqlInjectionInterceptor
    implements HandlerInterceptor {
        private SqlInjectionInterceptor() {
        }

        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
            Enumeration names = request.getParameterNames();
            String word = null;
            String key = null;
            String value = null;
            while (names.hasMoreElements() && word == null) {
                key = (String)names.nextElement();
                value = request.getParameter(key);
                word = InjectionInterceptor.this.sensitiveWord.matchAnyOne(value);
            }
            if (word != null) {
                log.info("\u975e\u6cd5\u8bf7\u6c42\u5173\u952e\u5b57\uff08{}\uff09 url={},key={},value={}", new Object[]{word, request.getRequestURI(), key, value});
                response.setContentType("application/json; charset=utf-8");
                response.getOutputStream().write(InjectionInterceptor.RESULT_MESSAGE.getBytes(StandardCharsets.UTF_8));
                return false;
            }
            return true;
        }
    }
}

