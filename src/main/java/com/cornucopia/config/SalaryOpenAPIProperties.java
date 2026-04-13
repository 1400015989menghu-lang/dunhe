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
@ConfigurationProperties(prefix="com.cornucopia.salary")
public class SalaryOpenAPIProperties {
    private String domainPath;
    private String appKey;
    private String appSecret;

    public String getDomainPath() {
        return this.domainPath;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getAppSecret() {
        return this.appSecret;
    }

    public void setDomainPath(String domainPath) {
        this.domainPath = domainPath;
    }

    public void setAppKey(String appKey) {
        this.appKey = appKey;
    }

    public void setAppSecret(String appSecret) {
        this.appSecret = appSecret;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SalaryOpenAPIProperties)) {
            return false;
        }
        SalaryOpenAPIProperties other = (SalaryOpenAPIProperties)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$domainPath = this.getDomainPath();
        String other$domainPath = other.getDomainPath();
        if (this$domainPath == null ? other$domainPath != null : !this$domainPath.equals(other$domainPath)) {
            return false;
        }
        String this$appKey = this.getAppKey();
        String other$appKey = other.getAppKey();
        if (this$appKey == null ? other$appKey != null : !this$appKey.equals(other$appKey)) {
            return false;
        }
        String this$appSecret = this.getAppSecret();
        String other$appSecret = other.getAppSecret();
        return !(this$appSecret == null ? other$appSecret != null : !this$appSecret.equals(other$appSecret));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SalaryOpenAPIProperties;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $domainPath = this.getDomainPath();
        result = result * 59 + ($domainPath == null ? 43 : $domainPath.hashCode());
        String $appKey = this.getAppKey();
        result = result * 59 + ($appKey == null ? 43 : $appKey.hashCode());
        String $appSecret = this.getAppSecret();
        result = result * 59 + ($appSecret == null ? 43 : $appSecret.hashCode());
        return result;
    }

    public String toString() {
        return "SalaryOpenAPIProperties(domainPath=" + this.getDomainPath() + ", appKey=" + this.getAppKey() + ", appSecret=" + this.getAppSecret() + ")";
    }
}

