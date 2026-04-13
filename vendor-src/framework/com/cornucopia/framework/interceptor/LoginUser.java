/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package com.cornucopia.framework.interceptor;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class LoginUser
implements Serializable {
    private static final long serialVersionUID = -3866803736815309966L;
    protected String userId;
    protected String userName;
    protected String sessionId;
    @JsonProperty(value="isAdmin")
    protected Boolean isAdmin = false;
    private Map<String, Object> extras;

    public Map<String, Object> getExtras() {
        return this.extras;
    }

    public void setExtras(Map<String, Object> extras) {
        this.extras = extras;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Boolean getAdmin() {
        return this.isAdmin;
    }

    public void setAdmin(Boolean admin) {
        this.isAdmin = admin;
    }

    public void setAttribute(String key, Object value) {
        if (this.extras == null) {
            this.extras = new HashMap<String, Object>();
            this.extras.put(key, value);
        } else {
            this.extras.put(key, value);
        }
    }

    public Object getAttribute(String key) {
        if (this.extras == null) {
            return null;
        }
        return this.extras.get(key);
    }
}

