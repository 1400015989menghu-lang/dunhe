/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.http.HttpServletRequest
 *  javax.servlet.http.HttpServletResponse
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.data.redis.core.RedisTemplate
 *  org.springframework.util.StringUtils
 *  org.springframework.web.method.HandlerMethod
 *  org.springframework.web.servlet.HandlerInterceptor
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistration
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistry
 *  org.springframework.web.servlet.config.annotation.WebMvcConfigurer
 */
package com.cornucopia.framework.interceptor;

import com.cornucopia.framework.annotation.NeedLogin;
import com.cornucopia.framework.exception.ResponseState;
import com.cornucopia.framework.interceptor.LoginUser;
import com.cornucopia.framework.interceptor.LoginUtils;
import com.cornucopia.framework.interceptor.UserLoginService;
import com.cornucopia.framework.interceptor.UserLoginServiceAdapter;
import java.nio.charset.StandardCharsets;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.StringUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@ConditionalOnProperty(name={"com.cornucopia.login.loginInterceptor"}, havingValue="true")
public class LoginAnnotationInterceptor
implements WebMvcConfigurer {
    private static final Logger log = LoggerFactory.getLogger(LoginAnnotationInterceptor.class);
    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;
    @Value(value="${spring.application.name}")
    private String applicationName;
    @Value(value="${spring.application.authority:}")
    private String authority;
    @Autowired
    private UserLoginService userLoginService;

    @Bean
    public SessionInterceptor getSessionInterceptor() {
        return new SessionInterceptor();
    }

    public void addInterceptors(InterceptorRegistry registry) {
        InterceptorRegistration addInterceptor = registry.addInterceptor((HandlerInterceptor)this.getSessionInterceptor());
        addInterceptor.addPathPatterns(new String[]{"/**"});
    }

    private class SessionInterceptor
    implements HandlerInterceptor {
        private SessionInterceptor() {
        }

        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
            if (!(handler instanceof HandlerMethod)) {
                return true;
            }
            HandlerMethod handlerMethod = (HandlerMethod)handler;
            NeedLogin methodAnnotation = (NeedLogin)handlerMethod.getMethodAnnotation(NeedLogin.class);
            if (methodAnnotation == null) {
                return true;
            }
            String requestURI = request.getRequestURI();
            String sessionId = request.getHeader("Session-Id");
            if (!StringUtils.hasText((String)sessionId) && !StringUtils.hasText((String)(sessionId = request.getParameter("Session-Id")))) {
                log.info("\u8bf7\u6c42\uff1a{}\u7f3a\u5c11sessionId\u3002", (Object)requestURI);
                response.setContentType("Content-Type");
                response.getOutputStream().write(ResponseState.MissParameter.toString().getBytes(StandardCharsets.UTF_8));
                return false;
            }
            log.info("\u5f53\u524d\u4f1a\u8bddsession-id:{}", (Object)sessionId);
            String systemUserId = sessionId.split("-")[0];
            if (!StringUtils.hasText((String)systemUserId)) {
                log.warn("{}\u51fa\u73b0\u4e86\u975e\u6cd5session, session={}", (Object)requestURI, (Object)sessionId);
                response.setContentType("Content-Type");
                response.getOutputStream().write(ResponseState.TokenNotExist.toString().getBytes(StandardCharsets.UTF_8));
                return false;
            }
            String systemUserKey = LoginUtils.getSystemUserKey(systemUserId);
            Object object = LoginAnnotationInterceptor.this.redisTemplate.opsForValue().get((Object)systemUserKey);
            if (object != null) {
                LoginUser loginUser = (LoginUser)object;
                if (sessionId.equals(loginUser.getSessionId())) {
                    LoginAnnotationInterceptor.this.userLoginService.resetTimeOut(systemUserKey, loginUser);
                    return true;
                }
                log.debug("{}\u51fa\u73b0\u4e86\u7ba1\u7406\u5458\u88ab\u8e22\u4e0b\u7ebf\u7684\u60c5\u51b5, managerKey={}", (Object)requestURI, (Object)systemUserKey);
            } else {
                log.debug("{}\u51fa\u73b0\u4e86\u540e\u7aefsession\u81ea\u52a8\u8fc7\u671f\u7684\u60c5\u51b5, managerKey={}", (Object)requestURI, (Object)systemUserKey);
            }
            response.setContentType("Content-Type");
            response.getOutputStream().write(ResponseState.TokenNotExist.toString().getBytes(StandardCharsets.UTF_8));
            return false;
        }

        public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        }
    }

    @Configuration
    @ConditionalOnProperty(name={"com.cornucopia.loginInterceptor"}, havingValue="true")
    public static class UserLoginServiceConfiguration {
        @Bean
        public UserLoginServiceAdapter userLoginServiceAdapter() {
            return new UserLoginServiceAdapter();
        }
    }
}

