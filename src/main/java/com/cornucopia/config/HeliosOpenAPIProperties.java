/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.boot.context.properties.ConfigurationProperties
 *  org.springframework.stereotype.Component
 */
package com.cornucopia.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix="com.cornucopia.helios")
public class HeliosOpenAPIProperties {
    private String domainPath;
    private String appId;
    private String appSecret;

    public String getDomainPath() {
        return this.domainPath;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppSecret() {
        return this.appSecret;
    }

    public void setDomainPath(String domainPath) {
        this.domainPath = domainPath;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public void setAppSecret(String appSecret) {
        this.appSecret = appSecret;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HeliosOpenAPIProperties)) {
            return false;
        }
        HeliosOpenAPIProperties other = (HeliosOpenAPIProperties)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$domainPath = this.getDomainPath();
        String other$domainPath = other.getDomainPath();
        if (this$domainPath == null ? other$domainPath != null : !this$domainPath.equals(other$domainPath)) {
            return false;
        }
        String this$appId = this.getAppId();
        String other$appId = other.getAppId();
        if (this$appId == null ? other$appId != null : !this$appId.equals(other$appId)) {
            return false;
        }
        String this$appSecret = this.getAppSecret();
        String other$appSecret = other.getAppSecret();
        return !(this$appSecret == null ? other$appSecret != null : !this$appSecret.equals(other$appSecret));
    }

    protected boolean canEqual(Object other) {
        return other instanceof HeliosOpenAPIProperties;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $domainPath = this.getDomainPath();
        result = result * 59 + ($domainPath == null ? 43 : $domainPath.hashCode());
        String $appId = this.getAppId();
        result = result * 59 + ($appId == null ? 43 : $appId.hashCode());
        String $appSecret = this.getAppSecret();
        result = result * 59 + ($appSecret == null ? 43 : $appSecret.hashCode());
        return result;
    }

    public String toString() {
        return "HeliosOpenAPIProperties(domainPath=" + this.getDomainPath() + ", appId=" + this.getAppId() + ", appSecret=" + this.getAppSecret() + ")";
    }
}

