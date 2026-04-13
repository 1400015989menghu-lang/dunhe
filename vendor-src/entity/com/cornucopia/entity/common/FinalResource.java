/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.common;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

@ApiModel(value="FinalResource", description="\u83dc\u5355\u8d44\u6e90\u5b9e\u4f53")
public class FinalResource {
    @ApiModelProperty(value="\u8d44\u6e90\u7f16\u7801")
    private String code;
    @ApiModelProperty(value="\u8d44\u6e90\u63cf\u8ff0")
    private String desc;
    @ApiModelProperty(value="\u8d44\u6e90\u7236\u8282\u70b9\u7f16\u7801")
    private String parentCode;
    @ApiModelProperty(value="\u5e73\u53f0\u7f16\u7801")
    private String portal;
    @ApiModelProperty(value="\u524d\u7aefURL")
    private String webUri;
    @ApiModelProperty(value="\u540e\u53f0URL(\u76ee\u524d\u8be5\u5b57\u6bb5\u524d\u7aef\u7528\u6765\u533a\u5206\u662f\u4ec0\u4e48\u5e73\u53f0)")
    private String serverUri;
    @ApiModelProperty(value="\u8d44\u6e90\u7c7b\u522b 0\uff1a\u83dc\u5355\uff0c1\uff1atab\u9875\uff0c2\uff1a\u6309\u94ae")
    private int type;
    @ApiModelProperty(value="\u6309\u94ae\u529f\u80fd\uff1aadd\uff0cdel\uff0cupdate\u7b49")
    private String function;
    @ApiModelProperty(value="\u7cfb\u7edf\u65e5\u5fd7\u4f7f\u7528")
    private String serviceName;
    @ApiModelProperty(value="\u5b50\u8282\u70b9")
    private List<FinalResource> children;

    public String getCode() {
        return this.code;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getParentCode() {
        return this.parentCode;
    }

    public String getPortal() {
        return this.portal;
    }

    public String getWebUri() {
        return this.webUri;
    }

    public String getServerUri() {
        return this.serverUri;
    }

    public int getType() {
        return this.type;
    }

    public String getFunction() {
        return this.function;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public List<FinalResource> getChildren() {
        return this.children;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setParentCode(String parentCode) {
        this.parentCode = parentCode;
    }

    public void setPortal(String portal) {
        this.portal = portal;
    }

    public void setWebUri(String webUri) {
        this.webUri = webUri;
    }

    public void setServerUri(String serverUri) {
        this.serverUri = serverUri;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setFunction(String function) {
        this.function = function;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public void setChildren(List<FinalResource> children) {
        this.children = children;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof FinalResource)) {
            return false;
        }
        FinalResource other = (FinalResource)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getType() != other.getType()) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$desc = this.getDesc();
        String other$desc = other.getDesc();
        if (this$desc == null ? other$desc != null : !this$desc.equals(other$desc)) {
            return false;
        }
        String this$parentCode = this.getParentCode();
        String other$parentCode = other.getParentCode();
        if (this$parentCode == null ? other$parentCode != null : !this$parentCode.equals(other$parentCode)) {
            return false;
        }
        String this$portal = this.getPortal();
        String other$portal = other.getPortal();
        if (this$portal == null ? other$portal != null : !this$portal.equals(other$portal)) {
            return false;
        }
        String this$webUri = this.getWebUri();
        String other$webUri = other.getWebUri();
        if (this$webUri == null ? other$webUri != null : !this$webUri.equals(other$webUri)) {
            return false;
        }
        String this$serverUri = this.getServerUri();
        String other$serverUri = other.getServerUri();
        if (this$serverUri == null ? other$serverUri != null : !this$serverUri.equals(other$serverUri)) {
            return false;
        }
        String this$function = this.getFunction();
        String other$function = other.getFunction();
        if (this$function == null ? other$function != null : !this$function.equals(other$function)) {
            return false;
        }
        String this$serviceName = this.getServiceName();
        String other$serviceName = other.getServiceName();
        if (this$serviceName == null ? other$serviceName != null : !this$serviceName.equals(other$serviceName)) {
            return false;
        }
        List<FinalResource> this$children = this.getChildren();
        List<FinalResource> other$children = other.getChildren();
        return !(this$children == null ? other$children != null : !((Object)this$children).equals(other$children));
    }

    protected boolean canEqual(Object other) {
        return other instanceof FinalResource;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getType();
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $desc = this.getDesc();
        result = result * 59 + ($desc == null ? 43 : $desc.hashCode());
        String $parentCode = this.getParentCode();
        result = result * 59 + ($parentCode == null ? 43 : $parentCode.hashCode());
        String $portal = this.getPortal();
        result = result * 59 + ($portal == null ? 43 : $portal.hashCode());
        String $webUri = this.getWebUri();
        result = result * 59 + ($webUri == null ? 43 : $webUri.hashCode());
        String $serverUri = this.getServerUri();
        result = result * 59 + ($serverUri == null ? 43 : $serverUri.hashCode());
        String $function = this.getFunction();
        result = result * 59 + ($function == null ? 43 : $function.hashCode());
        String $serviceName = this.getServiceName();
        result = result * 59 + ($serviceName == null ? 43 : $serviceName.hashCode());
        List<FinalResource> $children = this.getChildren();
        result = result * 59 + ($children == null ? 43 : ((Object)$children).hashCode());
        return result;
    }

    public String toString() {
        return "FinalResource(code=" + this.getCode() + ", desc=" + this.getDesc() + ", parentCode=" + this.getParentCode() + ", portal=" + this.getPortal() + ", webUri=" + this.getWebUri() + ", serverUri=" + this.getServerUri() + ", type=" + this.getType() + ", function=" + this.getFunction() + ", serviceName=" + this.getServiceName() + ", children=" + this.getChildren() + ")";
    }
}

