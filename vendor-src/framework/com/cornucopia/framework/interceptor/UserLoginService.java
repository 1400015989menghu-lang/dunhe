/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.interceptor;

import com.cornucopia.framework.interceptor.LoginUser;

public interface UserLoginService {
    public static final int EXPIRE_TIME = 1800;

    public boolean bindLoginUser(String var1, LoginUser var2);

    public boolean resetTimeOut(String var1, LoginUser var2);

    public boolean removeLoginUser(String var1);
}

