/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.http.HttpServletRequest
 *  javax.servlet.http.HttpServletResponse
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.core.MethodParameter
 *  org.springframework.http.MediaType
 *  org.springframework.http.converter.HttpMessageConverter
 *  org.springframework.http.server.ServerHttpRequest
 *  org.springframework.http.server.ServerHttpResponse
 *  org.springframework.util.StringUtils
 *  org.springframework.web.bind.annotation.ControllerAdvice
 *  org.springframework.web.method.HandlerMethod
 *  org.springframework.web.servlet.HandlerInterceptor
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistration
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistry
 *  org.springframework.web.servlet.config.annotation.WebMvcConfigurer
 *  org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice
 */
package com.cornucopia.framework.interceptor;

import com.cornucopia.framework.annotation.LoginLimit;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.framework.exception.ResponseState;
import com.cornucopia.framework.middleware.redis.RedisCacheTemplate;
import com.cornucopia.framework.utils.IpUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@Configuration
@ConditionalOnProperty(name={"com.cornucopia.login.loginLimit"}, havingValue="true")
public class LoginLimitAnnotationInterceptor
implements WebMvcConfigurer {
    private static final Logger log = LoggerFactory.getLogger(LoginLimitAnnotationInterceptor.class);
    @Autowired
    private RedisCacheTemplate redisCacheTemplate;
    private static final String RESULT_MESSAGE = "{\"state\":" + ResponseState.LoginOverTimes.getState() + ",\"desc\":\"%s\"}";

    @Bean
    public LoginLimitInterceptor getLoginLimitInterceptor() {
        return new LoginLimitInterceptor();
    }

    public void addInterceptors(InterceptorRegistry registry) {
        InterceptorRegistration addInterceptor = registry.addInterceptor((HandlerInterceptor)this.getLoginLimitInterceptor());
        addInterceptor.addPathPatterns(new String[]{"/**"});
    }

    private String makeRedisKey(String serviceName, String account, String ip) {
        return "login:limit:" + serviceName + ':' + account + ':' + ip;
    }

    @ControllerAdvice
    private class LoginLimitAdvice
    implements ResponseBodyAdvice<ResponseResult> {
        private LoginLimitAdvice() {
        }

        public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
            LoginLimit loginLimit = (LoginLimit)returnType.getMethodAnnotation(LoginLimit.class);
            return loginLimit != null;
        }

        public ResponseResult beforeBodyWrite(ResponseResult body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
            if (body == null) {
                log.error("\u767b\u5f55\u9650\u5236\u62e6\u622a\u5f02\u5e38\uff1abody\u6570\u636e\u4e3anull");
                return body;
            }
            if (body.getState() != ResponseState.Success.getState() && body.getState() != ResponseState.PasswordError.getState()) {
                return body;
            }
            LoginLimit loginLimit = (LoginLimit)returnType.getMethodAnnotation(LoginLimit.class);
            if (loginLimit == null) {
                log.error("\u767b\u5f55\u9650\u5236\u62e6\u622a\u5f02\u5e38\uff1aLoginLimit\u6ce8\u89e3\u4e3anull");
                return body;
            }
            HashMap<String, String> reqParamMap = new HashMap<String, String>();
            try {
                InputStreamReader reader = new InputStreamReader(request.getBody());
                BufferedReader br = new BufferedReader(reader);
                StringBuilder sb = new StringBuilder();
                String temp = null;
                while ((temp = br.readLine()) != null) {
                    sb.append(temp);
                }
                for (String s : sb.toString().split("&")) {
                    if (!StringUtils.hasText((String)s)) continue;
                    String[] kv = s.split("=");
                    reqParamMap.put(kv[0], kv.length > 1 ? kv[1] : "");
                }
            }
            catch (Exception e) {
                log.error("\u767b\u5f55\u9650\u5236\u62e6\u622a\u5f02\u5e38\uff0c\u83b7\u53d6request\u53c2\u6570\u5931\u8d25\uff1a", (Throwable)e);
                return body;
            }
            String account = (String)reqParamMap.get(loginLimit.accountKey());
            if (!StringUtils.hasText((String)account)) {
                log.error("\u767b\u5f55\u9650\u5236\u62e6\u622a\u5f02\u5e38\uff1aaccount\u53c2\u6570\u4e3anull");
                return body;
            }
            String ip = IpUtils.getIpAddr(request);
            String redisKey = LoginLimitAnnotationInterceptor.this.makeRedisKey(loginLimit.serviceName(), account, ip);
            if (body.getState() == ResponseState.Success.getState()) {
                LoginLimitAnnotationInterceptor.this.redisCacheTemplate.del(redisKey);
                return body;
            }
            Integer count = LoginLimitAnnotationInterceptor.this.redisCacheTemplate.get(redisKey, Integer.class);
            count = count == null ? 1 : count + 1;
            log.info("beforeBodyWrite IP\u4e3a{} \u5c1d\u8bd5\u767b\u5f55\u8d26\u53f7{}\uff0c\u5df2\u5c1d\u8bd5{}\u6b21", new Object[]{ip, account, count});
            boolean result = count >= loginLimit.count();
            LoginLimitAnnotationInterceptor.this.redisCacheTemplate.setex(redisKey, count, result ? (long)loginLimit.limitTime() : (long)loginLimit.time());
            if (result) {
                log.error("beforeBodyWrite IP\u4e3a{} \u5c1d\u8bd5\u767b\u5f55\u8d26\u53f7{}\uff0c\u5df2\u5c1d\u8bd5{}\u6b21\uff0c\u8fbe\u5230\u6b21\u6570\u9650\u5236", new Object[]{ip, account, count});
                return new ResponseResult(ResponseState.LoginOverTimes.getState(), loginLimit.message());
            }
            return body;
        }
    }

    private class LoginLimitInterceptor
    implements HandlerInterceptor {
        private LoginLimitInterceptor() {
        }

        public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
            if (!(handler instanceof HandlerMethod)) {
                return true;
            }
            HandlerMethod handlerMethod = (HandlerMethod)handler;
            LoginLimit loginLimit = (LoginLimit)handlerMethod.getMethodAnnotation(LoginLimit.class);
            if (loginLimit == null) {
                return true;
            }
            String account = request.getParameter(loginLimit.accountKey());
            if (StringUtils.hasText((String)account)) {
                return true;
            }
            String ip = IpUtils.getIpAddr(request);
            String redisKey = LoginLimitAnnotationInterceptor.this.makeRedisKey(loginLimit.serviceName(), account, ip);
            Integer count = LoginLimitAnnotationInterceptor.this.redisCacheTemplate.get(redisKey, Integer.class);
            if (count == null) {
                count = 0;
            }
            log.info("preHandle IP\u4e3a{} \u5c1d\u8bd5\u767b\u5f55\u8d26\u53f7{}\uff0c\u5df2\u5c1d\u8bd5{}\u6b21", new Object[]{ip, account, count});
            if (count < loginLimit.count()) {
                return true;
            }
            log.error("preHandle IP\u4e3a{} \u5c1d\u8bd5\u767b\u5f55\u8d26\u53f7{}\uff0c\u5df2\u5c1d\u8bd5{}\u6b21\uff0c\u8fbe\u5230\u6b21\u6570\u9650\u5236", new Object[]{ip, account, count});
            String result = String.format(RESULT_MESSAGE, loginLimit.message());
            response.setContentType("application/json; charset=utf-8");
            response.getOutputStream().write(result.getBytes(StandardCharsets.UTF_8));
            return false;
        }
    }
}

