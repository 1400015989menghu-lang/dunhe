/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.redisson.Redisson
 *  org.redisson.api.RedissonClient
 *  org.redisson.config.Config
 *  org.redisson.config.SentinelServersConfig
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.boot.autoconfigure.condition.ConditionalOnClass
 *  org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
 *  org.springframework.boot.context.properties.EnableConfigurationProperties
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.framework.middleware.redisson;

import com.cornucopia.framework.middleware.redisson.RedissonSentinelConfigProperty;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.redisson.config.SentinelServersConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

@Configuration
@ConditionalOnProperty(prefix="com.atom.redisson", name={"type"}, havingValue="sentinel")
@ConditionalOnClass(value={Config.class})
@EnableConfigurationProperties(value={RedissonSentinelConfigProperty.class})
public class RedissonSingleConfig {
    @Autowired
    private RedissonSentinelConfigProperty redissonSentinelProperty;

    @Bean
    RedissonClient redissonClient() {
        Config config = new Config();
        SentinelServersConfig serverConfig = (SentinelServersConfig)((SentinelServersConfig)((SentinelServersConfig)config.useSentinelServers().addSentinelAddress(this.redissonSentinelProperty.getSentinelAddresses()).setMasterName(this.redissonSentinelProperty.getMasterName()).setTimeout(this.redissonSentinelProperty.getTimeout())).setMasterConnectionPoolSize(this.redissonSentinelProperty.getMasterConnectionPoolSize())).setSlaveConnectionPoolSize(this.redissonSentinelProperty.getSlaveConnectionPoolSize());
        if (StringUtils.hasText((String)this.redissonSentinelProperty.getPassword())) {
            serverConfig.setPassword(this.redissonSentinelProperty.getPassword());
        }
        return Redisson.create((Config)config);
    }
}

