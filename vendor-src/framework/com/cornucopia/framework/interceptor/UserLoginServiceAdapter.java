/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Component
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.framework.interceptor;

import com.cornucopia.framework.context.ReqContextParams;
import com.cornucopia.framework.exception.HookedException;
import com.cornucopia.framework.interceptor.LoginUser;
import com.cornucopia.framework.interceptor.UserLoginService;
import com.cornucopia.framework.middleware.redis.RedisCacheTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class UserLoginServiceAdapter
implements UserLoginService {
    @Autowired
    private RedisCacheTemplate redisCacheTemplate;

    @Override
    public boolean bindLoginUser(String cacheKey, LoginUser loginUser) {
        if (loginUser == null) {
            return false;
        }
        if (!StringUtils.hasText((String)loginUser.getSessionId())) {
            throw new HookedException("bind login user had exception :user token is not allow null!");
        }
        this.redisCacheTemplate.setex(cacheKey, loginUser, 1800L);
        ReqContextParams.setRequestEvent(loginUser);
        return true;
    }

    @Override
    public boolean resetTimeOut(String cacheKey, LoginUser loginUser) {
        if (loginUser == null || !StringUtils.hasText((String)loginUser.getSessionId())) {
            throw new HookedException("reset login user had exception :user token is not allow null!");
        }
        ReqContextParams.setRequestEvent(loginUser);
        this.redisCacheTemplate.expire(cacheKey, 1800L);
        if (cacheKey.startsWith("api-pda")) {
            this.redisCacheTemplate.expire("api-pda:worker:loginaccount:" + loginUser.getUserName(), 1800L);
        }
        return true;
    }

    @Override
    public boolean removeLoginUser(String cacheKey) {
        if (!StringUtils.hasText((String)cacheKey)) {
            return false;
        }
        this.redisCacheTemplate.del(cacheKey);
        return true;
    }
}

