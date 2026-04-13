/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.core.io.ClassPathResource
 *  org.springframework.core.io.Resource
 *  org.springframework.data.geo.Circle
 *  org.springframework.data.geo.Distance
 *  org.springframework.data.geo.GeoResults
 *  org.springframework.data.geo.Metric
 *  org.springframework.data.geo.Metrics
 *  org.springframework.data.geo.Point
 *  org.springframework.data.redis.connection.RedisGeoCommands$GeoLocation
 *  org.springframework.data.redis.connection.RedisGeoCommands$GeoRadiusCommandArgs
 *  org.springframework.data.redis.core.BoundGeoOperations
 *  org.springframework.data.redis.core.RedisTemplate
 *  org.springframework.data.redis.core.ZSetOperations$TypedTuple
 *  org.springframework.data.redis.core.script.DefaultRedisScript
 *  org.springframework.data.redis.core.script.RedisScript
 *  org.springframework.scripting.ScriptSource
 *  org.springframework.scripting.support.ResourceScriptSource
 */
package com.cornucopia.framework.middleware.redis;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.data.geo.Circle;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.GeoResults;
import org.springframework.data.geo.Metric;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Point;
import org.springframework.data.redis.connection.RedisGeoCommands;
import org.springframework.data.redis.core.BoundGeoOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.scripting.ScriptSource;
import org.springframework.scripting.support.ResourceScriptSource;

public class RedisCacheTemplate {
    @Autowired
    private RedisTemplate<Object, Object> redisTemplate;

    public boolean expire(String key, long expire) {
        return this.redisTemplate.expire((Object)key, expire, TimeUnit.SECONDS);
    }

    public RedisTemplate<Object, Object> getRedisTemplate() {
        return this.redisTemplate;
    }

    public <T> void setList(String key, List<T> list) {
        this.set(key, list);
    }

    public void set(String key, Object value) {
        this.redisTemplate.opsForValue().set((Object)key, value);
    }

    public void setex(Object key, Object value, long expireTime) {
        this.redisTemplate.opsForValue().set(key, value, expireTime, TimeUnit.SECONDS);
    }

    public void del(String key) {
        this.redisTemplate.delete((Object)key);
    }

    public boolean hasKey(String key) {
        return this.redisTemplate.hasKey((Object)key);
    }

    public String get(String key) {
        Object object = this.redisTemplate.opsForValue().get((Object)key);
        return object == null ? null : object.toString();
    }

    public byte[] get(byte[] key) {
        return (byte[])this.redisTemplate.opsForValue().get((Object)key);
    }

    public List<Object> mget(Collection<Object> keys) {
        List<Object> list = this.redisTemplate.opsForValue().multiGet(keys);
        return list == null ? null : list;
    }

    public <T> T get(String key, Class<T> clazz) {
        return (T)this.redisTemplate.opsForValue().get((Object)key);
    }

    public <T> List<T> getList(String key, long start, long end) {
        return (List<T>)this.redisTemplate.opsForList().range((Object)key, start, end);
    }

    public boolean setnx(String key, Object value) {
        return this.redisTemplate.opsForValue().setIfAbsent((Object)key, value);
    }

    public long incr(String key) {
        return this.incr(key, 1L);
    }

    public long incr(String key, long delta) {
        return this.redisTemplate.opsForValue().increment((Object)key, delta);
    }

    public long sadd(String key, Object ... values) {
        return this.redisTemplate.opsForSet().add((Object)key, values);
    }

    public long srem(String key, Object ... values) {
        return this.redisTemplate.opsForSet().remove((Object)key, values);
    }

    public boolean sismember(String key, Object value) {
        return this.redisTemplate.opsForSet().isMember((Object)key, value);
    }

    public Set<Object> smembers(String key) {
        return this.redisTemplate.opsForSet().members((Object)key);
    }

    public boolean smove(String key, String destKey, String value) {
        return this.redisTemplate.opsForSet().move((Object)key, (Object)value, (Object)destKey);
    }

    public void hset(String key, String field, String value) {
        this.redisTemplate.opsForHash().put((Object)key, (Object)field, (Object)value);
    }

    public void hmset(String key, Map<Object, Object> m) {
        this.redisTemplate.opsForHash().putAll((Object)key, m);
    }

    public boolean hasKey(String key, String field) {
        return this.redisTemplate.opsForHash().hasKey((Object)key, (Object)field);
    }

    public long hdel(String key, Object ... field) {
        return this.redisTemplate.opsForHash().delete((Object)key, field);
    }

    public String hget(String key, String field) {
        return String.valueOf(this.redisTemplate.opsForHash().get((Object)key, (Object)field));
    }

    public Set<Object> hkeys(String key) {
        return this.redisTemplate.opsForHash().keys((Object)key);
    }

    public List<Object> hmget(String key, List<Object> field) {
        return this.redisTemplate.opsForHash().multiGet((Object)key, field);
    }

    public long hincrby(String key, String field) {
        return this.hincrby(key, field, 1L);
    }

    public long hincrby(String key, String field, long delta) {
        return this.redisTemplate.opsForHash().increment((Object)key, (Object)field, delta);
    }

    public Map<Object, Object> hGetAll(String key) {
        return this.redisTemplate.opsForHash().entries((Object)key);
    }

    public long hlen(String key) {
        return this.redisTemplate.opsForHash().size((Object)key);
    }

    public List<Object> lrange(String key, int start, long end) {
        return this.redisTemplate.opsForList().range((Object)key, (long)start, end);
    }

    public void rename(String oldKey, String newKey) {
        this.redisTemplate.rename((Object)oldKey, (Object)newKey);
    }

    public boolean renameIfAbsent(String oldKey, String newKey) {
        return this.redisTemplate.renameIfAbsent((Object)oldKey, (Object)newKey);
    }

    public Object rpoplpush(String oKey, String tKey) {
        return this.redisTemplate.opsForList().rightPopAndLeftPush((Object)oKey, (Object)tKey);
    }

    public Object rpop(String key) {
        return this.redisTemplate.opsForList().rightPop((Object)key);
    }

    public Long rpush(String key, Object value) {
        return this.redisTemplate.opsForList().rightPush((Object)key, value);
    }

    public Long rpushAll(String key, Collection values) {
        return this.redisTemplate.opsForList().rightPushAll((Object)key, values);
    }

    public Object lindex(String key, int index) {
        return this.redisTemplate.opsForList().index((Object)key, (long)index);
    }

    public Long lrem(String key, int start, Object value) {
        return this.redisTemplate.opsForList().remove((Object)key, (long)start, value);
    }

    public Object lpop(String key) {
        return this.redisTemplate.opsForList().leftPop((Object)key);
    }

    public Long lpush(String key, Object value) {
        return this.redisTemplate.opsForList().leftPush((Object)key, value);
    }

    public Long lpushAll(String key, Collection values) {
        return this.redisTemplate.opsForList().leftPushAll((Object)key, values);
    }

    public Long lsize(String key) {
        return this.redisTemplate.opsForList().size((Object)key);
    }

    public long ttl(String key) {
        return this.redisTemplate.getExpire((Object)key, TimeUnit.SECONDS);
    }

    public Set<Object> keys(String keys) {
        return this.redisTemplate.keys((Object)keys);
    }

    public void dels(List<Object> list) {
        this.redisTemplate.delete(list);
    }

    public void addLatAndLng(Double lat, Double lng, Long id, String key) {
        BoundGeoOperations boundGeoOps = this.redisTemplate.boundGeoOps((Object)key);
        boundGeoOps.geoAdd(new Point(lng.doubleValue(), lat.doubleValue()), (Object)id);
    }

    public GeoResults<RedisGeoCommands.GeoLocation<Object>> getRangeDistance(Double lng, Double lat, Double range, String key) {
        BoundGeoOperations boundGeoOps = this.redisTemplate.boundGeoOps((Object)key);
        Circle circle = new Circle(new Point(lng.doubleValue(), lat.doubleValue()), new Distance(range.doubleValue(), (Metric)Metrics.NEUTRAL));
        try {
            GeoResults geoRadius = boundGeoOps.geoRadius(circle, RedisGeoCommands.GeoRadiusCommandArgs.newGeoRadiusArgs().sortDescending());
            return geoRadius;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public void updateLatAndLngByParkId(Double lat, Double lng, Long parkId, String key) {
        try {
            this.delLatAndLngByParkId(key, parkId);
            this.addLatAndLng(lat, lng, parkId, key);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public Long delLatAndLngByParkId(String key, Long parkId) {
        BoundGeoOperations boundGeoOps = this.redisTemplate.boundGeoOps((Object)key);
        if (boundGeoOps != null) {
            return boundGeoOps.geoRemove(new Object[]{parkId});
        }
        return 0L;
    }

    public Boolean zadd(String key, Object value, double score) {
        return this.redisTemplate.opsForZSet().add((Object)key, value, score);
    }

    public Long zadd(String key, Set<ZSetOperations.TypedTuple<Object>> tuples) {
        return this.redisTemplate.opsForZSet().add((Object)key, tuples);
    }

    public Long zCard(String key) {
        return this.redisTemplate.opsForZSet().zCard((Object)key);
    }

    public Double zScore(String key, Object member) {
        return this.redisTemplate.opsForZSet().score((Object)key, member);
    }

    public Double zIncrementScore(String key, Object member, double scoure) {
        return this.redisTemplate.opsForZSet().incrementScore((Object)key, member, scoure);
    }

    public Long zSetRemove(String key, Object vaule) {
        return this.redisTemplate.opsForZSet().remove((Object)key, new Object[]{vaule});
    }

    public Long zCount(String key, double min, double max) {
        return this.redisTemplate.opsForZSet().count((Object)key, min, max);
    }

    public Long removeRange(String key, long start, long end) {
        return this.redisTemplate.opsForZSet().removeRange((Object)key, start, end);
    }

    public Long removeRangeByScore(String key, long min, long max) {
        return this.redisTemplate.opsForZSet().removeRangeByScore((Object)key, (double)min, (double)max);
    }

    public Set<Object> range(String key, long start, long end) {
        return this.redisTemplate.opsForZSet().range((Object)key, start, end);
    }

    public Set<Object> rangeByScore(String key, long min, long max) {
        return this.redisTemplate.opsForZSet().rangeByScore((Object)key, (double)min, (double)max);
    }

    public Set<ZSetOperations.TypedTuple<Object>> rangeWithScores(String key, long min, long max) {
        return this.redisTemplate.opsForZSet().rangeWithScores((Object)key, min, max);
    }

    public Set<ZSetOperations.TypedTuple<Object>> rangeByScoreWithScores(String key, long min, long max) {
        return this.redisTemplate.opsForZSet().rangeByScoreWithScores((Object)key, (double)min, (double)max);
    }

    public <T> T runLuaFile(String fileClasspath, Class<T> returnType, List<Object> keys, Object ... values) {
        DefaultRedisScript redisScript = new DefaultRedisScript();
        redisScript.setScriptSource((ScriptSource)new ResourceScriptSource((Resource)new ClassPathResource(fileClasspath)));
        redisScript.setResultType(returnType);
        return (T)this.redisTemplate.execute((RedisScript)redisScript, keys, values);
    }

    public <T> T runLuaScript(String script, Class<T> returnType, List<Object> keys, Object ... values) {
        DefaultRedisScript redisScript = new DefaultRedisScript(script, returnType);
        return (T)this.redisTemplate.execute((RedisScript)redisScript, keys, values);
    }

    public void convertAndSend(String channel, Object message) {
        this.redisTemplate.convertAndSend(channel, message);
    }
}

