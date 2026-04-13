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
@ConfigurationProperties(value="swagger")
public class SwaggerProperties {
    private Boolean enable;
    private String applicationName;
    private String applicationVersion;
    private String applicationDescription;
    private String tryHost;

    public Boolean getEnable() {
        return this.enable;
    }

    public String getApplicationName() {
        return this.applicationName;
    }

    public String getApplicationVersion() {
        return this.applicationVersion;
    }

    public String getApplicationDescription() {
        return this.applicationDescription;
    }

    public String getTryHost() {
        return this.tryHost;
    }

    public void setEnable(Boolean enable) {
        this.enable = enable;
    }

    public void setApplicationName(String applicationName) {
        this.applicationName = applicationName;
    }

    public void setApplicationVersion(String applicationVersion) {
        this.applicationVersion = applicationVersion;
    }

    public void setApplicationDescription(String applicationDescription) {
        this.applicationDescription = applicationDescription;
    }

    public void setTryHost(String tryHost) {
        this.tryHost = tryHost;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SwaggerProperties)) {
            return false;
        }
        SwaggerProperties other = (SwaggerProperties)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$enable = this.getEnable();
        Boolean other$enable = other.getEnable();
        if (this$enable == null ? other$enable != null : !((Object)this$enable).equals(other$enable)) {
            return false;
        }
        String this$applicationName = this.getApplicationName();
        String other$applicationName = other.getApplicationName();
        if (this$applicationName == null ? other$applicationName != null : !this$applicationName.equals(other$applicationName)) {
            return false;
        }
        String this$applicationVersion = this.getApplicationVersion();
        String other$applicationVersion = other.getApplicationVersion();
        if (this$applicationVersion == null ? other$applicationVersion != null : !this$applicationVersion.equals(other$applicationVersion)) {
            return false;
        }
        String this$applicationDescription = this.getApplicationDescription();
        String other$applicationDescription = other.getApplicationDescription();
        if (this$applicationDescription == null ? other$applicationDescription != null : !this$applicationDescription.equals(other$applicationDescription)) {
            return false;
        }
        String this$tryHost = this.getTryHost();
        String other$tryHost = other.getTryHost();
        return !(this$tryHost == null ? other$tryHost != null : !this$tryHost.equals(other$tryHost));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SwaggerProperties;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $enable = this.getEnable();
        result = result * 59 + ($enable == null ? 43 : ((Object)$enable).hashCode());
        String $applicationName = this.getApplicationName();
        result = result * 59 + ($applicationName == null ? 43 : $applicationName.hashCode());
        String $applicationVersion = this.getApplicationVersion();
        result = result * 59 + ($applicationVersion == null ? 43 : $applicationVersion.hashCode());
        String $applicationDescription = this.getApplicationDescription();
        result = result * 59 + ($applicationDescription == null ? 43 : $applicationDescription.hashCode());
        String $tryHost = this.getTryHost();
        result = result * 59 + ($tryHost == null ? 43 : $tryHost.hashCode());
        return result;
    }

    public String toString() {
        return "SwaggerProperties(enable=" + this.getEnable() + ", applicationName=" + this.getApplicationName() + ", applicationVersion=" + this.getApplicationVersion() + ", applicationDescription=" + this.getApplicationDescription() + ", tryHost=" + this.getTryHost() + ")";
    }
}

