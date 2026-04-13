/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.middleware.redisson;

import java.util.concurrent.TimeUnit;

public interface DistributedLockerService {
    public String acquireLockKey(String var1);

    public boolean tryLock(String var1);

    public boolean tryLock(String var1, long var2) throws InterruptedException;

    public boolean tryLock(String var1, long var2, TimeUnit var4) throws InterruptedException;

    public boolean tryLock(String var1, long var2, long var4, TimeUnit var6) throws InterruptedException;

    public void lock(String var1);

    public void lock(String var1, long var2);

    public void lock(String var1, long var2, TimeUnit var4);

    public void unlock(String var1);

    public void forceUnlock(String var1);
}

