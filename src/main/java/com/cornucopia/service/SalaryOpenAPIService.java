/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.service;

public interface SalaryOpenAPIService {
    public String getAccessToken();

    public void removeAccessToken();

    public String getSign(String var1);
}

