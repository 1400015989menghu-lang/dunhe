/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.PostConstruct
 *  javax.annotation.PreDestroy
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.curator.RetryPolicy
 *  org.apache.curator.framework.CuratorFramework
 *  org.apache.curator.framework.CuratorFrameworkFactory
 *  org.apache.curator.framework.api.ACLBackgroundPathAndBytesable
 *  org.apache.curator.framework.api.BackgroundPathAndBytesable
 *  org.apache.curator.framework.api.BackgroundPathable
 *  org.apache.curator.framework.api.ChildrenDeletable
 *  org.apache.curator.framework.api.WatchPathable
 *  org.apache.curator.framework.recipes.cache.NodeCache
 *  org.apache.curator.retry.ExponentialBackoffRetry
 *  org.apache.zookeeper.CreateMode
 *  org.apache.zookeeper.data.Stat
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.boot.context.properties.ConfigurationProperties
 *  org.springframework.stereotype.Component
 */
package com.cornucopia.framework.middleware.zookeeper;

import com.cornucopia.framework.middleware.zookeeper.IZookeeperCallback;
import com.cornucopia.framework.middleware.zookeeper.IZookeeperHandle;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import org.apache.commons.lang3.StringUtils;
import org.apache.curator.RetryPolicy;
import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.CuratorFrameworkFactory;
import org.apache.curator.framework.api.ACLBackgroundPathAndBytesable;
import org.apache.curator.framework.api.BackgroundPathAndBytesable;
import org.apache.curator.framework.api.BackgroundPathable;
import org.apache.curator.framework.api.ChildrenDeletable;
import org.apache.curator.framework.api.WatchPathable;
import org.apache.curator.framework.recipes.cache.NodeCache;
import org.apache.curator.retry.ExponentialBackoffRetry;
import org.apache.zookeeper.CreateMode;
import org.apache.zookeeper.data.Stat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component(value="zookeeperHandle")
@ConfigurationProperties(prefix="zookeeper")
public class ZookeeperHandleImpl
implements IZookeeperHandle {
    private static Logger logger = LoggerFactory.getLogger(ZookeeperHandleImpl.class);
    private String server;
    private int sessionTimeout;
    private int retrySleepTime;
    private int retryCount;
    private CuratorFramework curator;

    public void setDataListenter(String dataPath, IZookeeperCallback callback) throws Exception {
        NodeCache nodeCache = new NodeCache(this.curator, dataPath, false);
        nodeCache.getListenable().addListener(() -> {
            byte[] array = nodeCache.getCurrentData().getData();
            String data = new String(array, "UTF-8");
            logger.info(">>>>>>>>>>>>>>>\u8282\u70b9:" + dataPath + "\u6570\u636e\u53d1\u751f\u4e86\u53d8\u5316[" + data + "]");
            callback.call(data);
        });
        nodeCache.start(true);
        logger.info(">>>>>>>>>>>>>>>Register zk watcher successfully!<<<<<<<<<<<<<<<");
    }

    public String getServer() {
        return this.server;
    }

    public int getSessionTimeout() {
        return this.sessionTimeout == 0 ? 2000 : this.sessionTimeout;
    }

    public int getRetrySleepTime() {
        return this.retrySleepTime == 0 ? 2000 : this.retrySleepTime;
    }

    public int getRetryCount() {
        return this.retryCount == 0 ? 10 : this.retryCount;
    }

    @Override
    public CuratorFramework getClient() {
        return this.curator;
    }

    @PostConstruct
    public void init() throws Exception {
        if (StringUtils.isNotBlank((CharSequence)this.server)) {
            logger.info(">>>>>>>>>>>>>>>\u5f00\u59cb\u6267\u884cZookeeper\u7684init()\u65b9\u6cd5,\u521d\u59cb\u5316zk\u914d\u7f6e<<<<<<<<<<<<<<<");
            ExponentialBackoffRetry policy = new ExponentialBackoffRetry(this.getRetrySleepTime(), this.getRetryCount());
            this.curator = CuratorFrameworkFactory.builder().connectString(this.server).sessionTimeoutMs(this.getSessionTimeout()).retryPolicy((RetryPolicy)policy).build();
            this.curator.start();
        }
    }

    @PreDestroy
    public void destroy() throws Exception {
        if (this.curator != null) {
            this.curator.close();
        }
    }

    @Override
    public String get(String key) throws Exception {
        if (key == null || this.curator == null) {
            return null;
        }
        byte[] data = (byte[])this.curator.getData().forPath(key);
        return new String(data);
    }

    @Override
    public String get(String key, int[] version) throws Exception {
        if (key == null || this.curator == null) {
            return null;
        }
        Stat st = new Stat();
        byte[] data = (byte[])((WatchPathable)this.curator.getData().storingStatIn(st)).forPath(key);
        if (version != null && version.length > 0) {
            version[0] = st.getVersion();
        }
        return new String(data);
    }

    @Override
    public List<String> getChildren(String key) throws Exception {
        if (key == null || this.curator == null) {
            return null;
        }
        return (List)this.curator.getChildren().forPath(key);
    }

    @Override
    public int getNumChildren(String key) throws Exception {
        if (key == null || this.curator == null) {
            return 0;
        }
        Stat st = new Stat();
        ((WatchPathable)this.curator.getData().storingStatIn(st)).forPath(key);
        return st.getNumChildren();
    }

    @Override
    public void create(String key, String value) throws Exception {
        if (key != null && value != null && this.curator != null) {
            ((ACLBackgroundPathAndBytesable)this.curator.create().creatingParentsIfNeeded().withMode(CreateMode.PERSISTENT)).forPath(key, value.getBytes());
        }
    }

    @Override
    public void update(String key, String value) throws Exception {
        if (key != null && value != null && this.curator != null) {
            this.curator.setData().forPath(key, value.getBytes());
        }
    }

    @Override
    public void update(String key, String value, int version) throws Exception {
        if (key != null && value != null && this.curator != null) {
            ((BackgroundPathAndBytesable)this.curator.setData().withVersion(version)).forPath(key, value.getBytes());
        }
    }

    @Override
    public void delete(String key) throws Exception {
        if (key != null && this.curator != null) {
            ((ChildrenDeletable)this.curator.delete().guaranteed()).deletingChildrenIfNeeded().forPath(key);
        }
    }

    @Override
    public void delete(String key, int version) throws Exception {
        if (key != null && this.curator != null) {
            ((BackgroundPathable)((ChildrenDeletable)this.curator.delete().guaranteed()).deletingChildrenIfNeeded().withVersion(version)).forPath(key);
        }
    }

    @Override
    public boolean exists(String key) throws Exception {
        if (key == null || this.curator == null) {
            return false;
        }
        return null != this.curator.checkExists().forPath(key);
    }

    @Override
    public boolean exists(String key, int[] version) throws Exception {
        if (key == null || this.curator == null) {
            return false;
        }
        Stat st = (Stat)this.curator.checkExists().forPath(key);
        if (st != null) {
            if (version != null && version.length > 0) {
                version[0] = st.getVersion();
            }
            return true;
        }
        return false;
    }

    public void setServer(String server) {
        this.server = server;
    }

    public void setSessionTimeout(int sessionTimeout) {
        this.sessionTimeout = sessionTimeout;
    }

    public void setRetrySleepTime(int retrySleepTime) {
        this.retrySleepTime = retrySleepTime;
    }

    public void setRetryCount(int retryCount) {
        this.retryCount = retryCount;
    }
}

