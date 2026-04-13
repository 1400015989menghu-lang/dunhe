/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.contsant;

public enum CaffeineKey {
    KEY_HELIOS_ACCESS_TOKEN(200, 3600),
    KEY_SALARY_ACCESS_TOKEN(200, 3600);

    private int maxSize;
    private int timeout;

    private CaffeineKey(int maxSize, int timeout) {
        this.maxSize = maxSize;
        this.timeout = timeout;
    }

    public int maxSize() {
        return this.maxSize;
    }

    public int timeout() {
        return this.timeout;
    }

    public int getMaxSize() {
        return this.maxSize;
    }

    public void setMaxSize(int maxSize) {
        this.maxSize = maxSize;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }
}

