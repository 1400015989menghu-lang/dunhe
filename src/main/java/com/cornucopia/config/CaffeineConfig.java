/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  com.github.benmanes.caffeine.cache.Ticker
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.cache.CacheManager
 *  org.springframework.cache.annotation.CachingConfigurerSupport
 *  org.springframework.cache.annotation.EnableCaching
 *  org.springframework.cache.caffeine.CaffeineCache
 *  org.springframework.cache.support.SimpleCacheManager
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 */
package com.cornucopia.config;

import com.cornucopia.contsant.CaffeineKey;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.github.benmanes.caffeine.cache.Ticker;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachingConfigurerSupport;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching
public class CaffeineConfig
extends CachingConfigurerSupport {
    private static final Logger log = LoggerFactory.getLogger(CaffeineConfig.class);

    @Bean
    public CacheManager cacheManager(Ticker ticker) {
        SimpleCacheManager manager = new SimpleCacheManager();
        ArrayList<CaffeineCache> caches = new ArrayList<CaffeineCache>();
        for (CaffeineKey caffeineKey : CaffeineKey.values()) {
            caches.add(this.buildCache(caffeineKey.name(), caffeineKey, ticker));
        }
        manager.setCaches(caches);
        return manager;
    }

    private CaffeineCache buildCache(String name, CaffeineKey caffeineKey, Ticker ticker) {
        log.info("Cache {} specified timeout of {} min, max of {}", new Object[]{name, caffeineKey.getTimeout(), caffeineKey.getMaxSize()});
        Caffeine caffeineBuilder = Caffeine.newBuilder().expireAfterWrite((long)caffeineKey.getTimeout(), TimeUnit.SECONDS).maximumSize((long)caffeineKey.getMaxSize()).ticker(ticker);
        return new CaffeineCache(name, caffeineBuilder.build());
    }

    @Bean
    public Ticker ticker() {
        return Ticker.systemTicker();
    }
}

