/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.redisson.Redisson
 *  org.redisson.api.RedissonClient
 *  org.redisson.config.Config
 *  org.redisson.config.SingleServerConfig
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.boot.autoconfigure.condition.ConditionalOnClass
 *  org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
 *  org.springframework.boot.context.properties.EnableConfigurationProperties
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.framework.middleware.redisson;

import com.cornucopia.framework.middleware.redisson.RedissonSingleConfigProperty;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.redisson.config.SingleServerConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

@Configuration
@ConditionalOnProperty(prefix="com.atom.redisson", name={"type"}, havingValue="single")
@ConditionalOnClass(value={Config.class})
@EnableConfigurationProperties(value={RedissonSingleConfigProperty.class})
public class RedissonSentinelConfig {
    @Autowired
    private RedissonSingleConfigProperty redissonConfigProperty;

    @Bean
    RedissonClient redissonClient() {
        Config config = new Config();
        config.setLockWatchdogTimeout(this.redissonConfigProperty.getLockWatchdogTimeout());
        SingleServerConfig serverConfig = ((SingleServerConfig)config.useSingleServer().setAddress(this.redissonConfigProperty.getAddress()).setTimeout(this.redissonConfigProperty.getTimeout())).setConnectionPoolSize(this.redissonConfigProperty.getConnectionPoolSize()).setConnectionMinimumIdleSize(this.redissonConfigProperty.getConnectionMinimumIdleSize()).setSubscriptionConnectionPoolSize(this.redissonConfigProperty.getSubscriptionConnectionPoolSize()).setSubscriptionConnectionMinimumIdleSize(this.redissonConfigProperty.getSubscriptionConnectionMinimumIdleSize());
        if (StringUtils.hasText((String)this.redissonConfigProperty.getPassword())) {
            serverConfig.setPassword(this.redissonConfigProperty.getPassword());
        }
        return Redisson.create((Config)config);
    }
}

