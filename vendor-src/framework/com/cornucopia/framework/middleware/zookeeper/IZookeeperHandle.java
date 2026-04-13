/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.curator.framework.CuratorFramework
 */
package com.cornucopia.framework.middleware.zookeeper;

import java.util.List;
import org.apache.curator.framework.CuratorFramework;

public interface IZookeeperHandle {
    public String get(String var1) throws Exception;

    public String get(String var1, int[] var2) throws Exception;

    public List<String> getChildren(String var1) throws Exception;

    public int getNumChildren(String var1) throws Exception;

    public void create(String var1, String var2) throws Exception;

    public void update(String var1, String var2) throws Exception;

    public void update(String var1, String var2, int var3) throws Exception;

    public void delete(String var1) throws Exception;

    public void delete(String var1, int var2) throws Exception;

    public boolean exists(String var1) throws Exception;

    public boolean exists(String var1, int[] var2) throws Exception;

    public CuratorFramework getClient();
}

