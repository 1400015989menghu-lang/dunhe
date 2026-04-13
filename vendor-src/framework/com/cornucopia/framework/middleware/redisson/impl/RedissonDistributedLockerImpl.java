/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  org.redisson.api.RLock
 *  org.redisson.api.RedissonClient
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Component
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.framework.middleware.redisson.impl;

import com.cornucopia.framework.middleware.redisson.DistributedLockerService;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class RedissonDistributedLockerImpl
implements DistributedLockerService {
    private static final String PREFIX = "lock:";
    @Autowired(required=false)
    private RedissonClient redissonClient;

    @Override
    public String acquireLockKey(String lockSuffix) {
        Preconditions.checkState((boolean)StringUtils.hasText((String)lockSuffix));
        return PREFIX + lockSuffix;
    }

    @Override
    public boolean tryLock(String lockKey) {
        RLock lock = this.getRLock(lockKey);
        return lock.tryLock();
    }

    @Override
    public boolean tryLock(String lockKey, long waitTime) throws InterruptedException {
        return this.tryLock(lockKey, waitTime, TimeUnit.SECONDS);
    }

    @Override
    public boolean tryLock(String lockKey, long waitTime, TimeUnit unit) throws InterruptedException {
        RLock lock = this.getRLock(lockKey);
        return lock.tryLock(waitTime, unit);
    }

    @Override
    public boolean tryLock(String lockKey, long waitTime, long leaseTime, TimeUnit unit) throws InterruptedException {
        RLock lock = this.getRLock(lockKey);
        return lock.tryLock(waitTime, leaseTime, unit);
    }

    @Override
    public void lock(String lockKey) {
        RLock lock = this.getRLock(lockKey);
        lock.lock();
    }

    @Override
    public void lock(String lockKey, long leaseTime) {
        this.lock(lockKey, leaseTime, TimeUnit.SECONDS);
    }

    @Override
    public void lock(String lockKey, long leaseTime, TimeUnit unit) {
        RLock lock = this.getRLock(lockKey);
        lock.lock(leaseTime, unit);
    }

    @Override
    public void unlock(String lockKey) {
        RLock lock = this.getRLock(lockKey);
        if (lock.isHeldByCurrentThread()) {
            lock.unlock();
        }
    }

    @Override
    public void forceUnlock(String lockKey) {
        RLock lock = this.getRLock(lockKey);
        lock.forceUnlock();
    }

    private RLock getRLock(String lockKey) {
        return this.redissonClient.getLock(lockKey);
    }
}

