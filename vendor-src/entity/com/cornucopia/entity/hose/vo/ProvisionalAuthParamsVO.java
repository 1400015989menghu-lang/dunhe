/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.hose.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value="ProvisionalAuthParamsVO", description="\u8bbf\u95ee\u4e34\u65f6\u6388\u6743\u7684Body Parameters")
public class ProvisionalAuthParamsVO {
    @ApiModelProperty(value="\u7528\u6237id, \u5f53userId\u975e\u5fc5\u586b\u65f6uid\u5fc5\u586b", required=false)
    private String uid;
    @ApiModelProperty(value="\u7528\u6237\u5728\u7b2c\u4e09\u65b9(\u9489\u9489\u3001\u4f01\u4e1a\u5fae\u4fe1)\u4e2d\u7684id, \u5f53uid\u975e\u5fc5\u586b\u65f6userId\u5fc5\u586b\u3002\u901a\u8fc7\u4e0a\u6b21\u83b7\u53d6accessToken\u65f6\u8fd4\u56de\u7684\u503c", required=false)
    private String userId;
    @ApiModelProperty(value="\u767b\u5f55\u9875\u9762, home\uff1a\u9996\u9875 | approve\uff1a\u5ba1\u6279\u5f85\u529e | form\uff1a\u5355\u636e\u8be6\u60c5\u9875 | new\uff1a \u65b0\u5efa\u5355\u636e | detail\uff1a \u5355\u636e\u8be6\u60c5", required=true)
    private String pageType;
    @ApiModelProperty(value="\u5355\u636eid, \u4ec5\u5f53\u300cpageType=form\u300d\u65f6\u5fc5\u586b\uff0c\u8868\u793a\u9700\u8981\u8bbf\u95ee\u7684\u5355\u636e\u8be6\u60c5\u9875", required=false)
    private String flowId;
    @ApiModelProperty(value="\u6388\u6743\u6709\u6548\u671f, \u5355\u4f4d\uff1a\u79d2\uff0c\u6700\u591a\u53ea\u80fd\u6307\u5b9a7\u5929\u5185\u7684\u79d2\u6570(604800\u79d2)", required=true)
    private String expireDate;
    @ApiModelProperty(value="\u662f\u5426\u8df3\u8f6capp\u7aef, true\uff1a\u8df3\u8f6capp\u7aef | false\uff1a\u8df3\u8f6cweb\u7aef", required=false)
    private Boolean isApplet;
    @ApiModelProperty(value="\u51fa\u7ad9\u6d88\u606f\u7c7b\u522b, \u67e5\u770b\u6d88\u606f\u65f6\u6839\u636e\u7279\u5b9a\u7684\u7c7b\u522b\u8df3\u8f6c\u4e0d\u540c\u7684\u63a5\u53e3\u5730\u5740", required=false)
    private String action;
    @ApiModelProperty(value="\u91cd\u5b9a\u5411url, accessToken\u8fc7\u671f\u540e\u91cd\u5b9a\u5411\u5230\u8be5\u5730\u5740", required=false)
    private String overdueTokenRedirect;
    @ApiModelProperty(value="\u6388\u6743\u8def\u5f84", required=false)
    private String pathname;
    @ApiModelProperty(value="\u5355\u636e\u6a21\u677fID, \u65b0\u589e\u5355\u636e(pageType=new)\u65f6\u8be5\u503c\u5fc5\u586b", required=false)
    private String specificationOriginalId;

    ProvisionalAuthParamsVO(String uid, String userId, String pageType, String flowId, String expireDate, Boolean isApplet, String action, String overdueTokenRedirect, String pathname, String specificationOriginalId) {
        this.uid = uid;
        this.userId = userId;
        this.pageType = pageType;
        this.flowId = flowId;
        this.expireDate = expireDate;
        this.isApplet = isApplet;
        this.action = action;
        this.overdueTokenRedirect = overdueTokenRedirect;
        this.pathname = pathname;
        this.specificationOriginalId = specificationOriginalId;
    }

    public static ProvisionalAuthParamsVOBuilder builder() {
        return new ProvisionalAuthParamsVOBuilder();
    }

    public String getUid() {
        return this.uid;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getPageType() {
        return this.pageType;
    }

    public String getFlowId() {
        return this.flowId;
    }

    public String getExpireDate() {
        return this.expireDate;
    }

    public Boolean getIsApplet() {
        return this.isApplet;
    }

    public String getAction() {
        return this.action;
    }

    public String getOverdueTokenRedirect() {
        return this.overdueTokenRedirect;
    }

    public String getPathname() {
        return this.pathname;
    }

    public String getSpecificationOriginalId() {
        return this.specificationOriginalId;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setPageType(String pageType) {
        this.pageType = pageType;
    }

    public void setFlowId(String flowId) {
        this.flowId = flowId;
    }

    public void setExpireDate(String expireDate) {
        this.expireDate = expireDate;
    }

    public void setIsApplet(Boolean isApplet) {
        this.isApplet = isApplet;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setOverdueTokenRedirect(String overdueTokenRedirect) {
        this.overdueTokenRedirect = overdueTokenRedirect;
    }

    public void setPathname(String pathname) {
        this.pathname = pathname;
    }

    public void setSpecificationOriginalId(String specificationOriginalId) {
        this.specificationOriginalId = specificationOriginalId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ProvisionalAuthParamsVO)) {
            return false;
        }
        ProvisionalAuthParamsVO other = (ProvisionalAuthParamsVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$isApplet = this.getIsApplet();
        Boolean other$isApplet = other.getIsApplet();
        if (this$isApplet == null ? other$isApplet != null : !((Object)this$isApplet).equals(other$isApplet)) {
            return false;
        }
        String this$uid = this.getUid();
        String other$uid = other.getUid();
        if (this$uid == null ? other$uid != null : !this$uid.equals(other$uid)) {
            return false;
        }
        String this$userId = this.getUserId();
        String other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) {
            return false;
        }
        String this$pageType = this.getPageType();
        String other$pageType = other.getPageType();
        if (this$pageType == null ? other$pageType != null : !this$pageType.equals(other$pageType)) {
            return false;
        }
        String this$flowId = this.getFlowId();
        String other$flowId = other.getFlowId();
        if (this$flowId == null ? other$flowId != null : !this$flowId.equals(other$flowId)) {
            return false;
        }
        String this$expireDate = this.getExpireDate();
        String other$expireDate = other.getExpireDate();
        if (this$expireDate == null ? other$expireDate != null : !this$expireDate.equals(other$expireDate)) {
            return false;
        }
        String this$action = this.getAction();
        String other$action = other.getAction();
        if (this$action == null ? other$action != null : !this$action.equals(other$action)) {
            return false;
        }
        String this$overdueTokenRedirect = this.getOverdueTokenRedirect();
        String other$overdueTokenRedirect = other.getOverdueTokenRedirect();
        if (this$overdueTokenRedirect == null ? other$overdueTokenRedirect != null : !this$overdueTokenRedirect.equals(other$overdueTokenRedirect)) {
            return false;
        }
        String this$pathname = this.getPathname();
        String other$pathname = other.getPathname();
        if (this$pathname == null ? other$pathname != null : !this$pathname.equals(other$pathname)) {
            return false;
        }
        String this$specificationOriginalId = this.getSpecificationOriginalId();
        String other$specificationOriginalId = other.getSpecificationOriginalId();
        return !(this$specificationOriginalId == null ? other$specificationOriginalId != null : !this$specificationOriginalId.equals(other$specificationOriginalId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ProvisionalAuthParamsVO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $isApplet = this.getIsApplet();
        result = result * 59 + ($isApplet == null ? 43 : ((Object)$isApplet).hashCode());
        String $uid = this.getUid();
        result = result * 59 + ($uid == null ? 43 : $uid.hashCode());
        String $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : $userId.hashCode());
        String $pageType = this.getPageType();
        result = result * 59 + ($pageType == null ? 43 : $pageType.hashCode());
        String $flowId = this.getFlowId();
        result = result * 59 + ($flowId == null ? 43 : $flowId.hashCode());
        String $expireDate = this.getExpireDate();
        result = result * 59 + ($expireDate == null ? 43 : $expireDate.hashCode());
        String $action = this.getAction();
        result = result * 59 + ($action == null ? 43 : $action.hashCode());
        String $overdueTokenRedirect = this.getOverdueTokenRedirect();
        result = result * 59 + ($overdueTokenRedirect == null ? 43 : $overdueTokenRedirect.hashCode());
        String $pathname = this.getPathname();
        result = result * 59 + ($pathname == null ? 43 : $pathname.hashCode());
        String $specificationOriginalId = this.getSpecificationOriginalId();
        result = result * 59 + ($specificationOriginalId == null ? 43 : $specificationOriginalId.hashCode());
        return result;
    }

    public String toString() {
        return "ProvisionalAuthParamsVO(uid=" + this.getUid() + ", userId=" + this.getUserId() + ", pageType=" + this.getPageType() + ", flowId=" + this.getFlowId() + ", expireDate=" + this.getExpireDate() + ", isApplet=" + this.getIsApplet() + ", action=" + this.getAction() + ", overdueTokenRedirect=" + this.getOverdueTokenRedirect() + ", pathname=" + this.getPathname() + ", specificationOriginalId=" + this.getSpecificationOriginalId() + ")";
    }

    public static class ProvisionalAuthParamsVOBuilder {
        private String uid;
        private String userId;
        private String pageType;
        private String flowId;
        private String expireDate;
        private Boolean isApplet;
        private String action;
        private String overdueTokenRedirect;
        private String pathname;
        private String specificationOriginalId;

        ProvisionalAuthParamsVOBuilder() {
        }

        public ProvisionalAuthParamsVOBuilder uid(String uid) {
            this.uid = uid;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder pageType(String pageType) {
            this.pageType = pageType;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder flowId(String flowId) {
            this.flowId = flowId;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder expireDate(String expireDate) {
            this.expireDate = expireDate;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder isApplet(Boolean isApplet) {
            this.isApplet = isApplet;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder action(String action) {
            this.action = action;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder overdueTokenRedirect(String overdueTokenRedirect) {
            this.overdueTokenRedirect = overdueTokenRedirect;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder pathname(String pathname) {
            this.pathname = pathname;
            return this;
        }

        public ProvisionalAuthParamsVOBuilder specificationOriginalId(String specificationOriginalId) {
            this.specificationOriginalId = specificationOriginalId;
            return this;
        }

        public ProvisionalAuthParamsVO build() {
            return new ProvisionalAuthParamsVO(this.uid, this.userId, this.pageType, this.flowId, this.expireDate, this.isApplet, this.action, this.overdueTokenRedirect, this.pathname, this.specificationOriginalId);
        }

        public String toString() {
            return "ProvisionalAuthParamsVO.ProvisionalAuthParamsVOBuilder(uid=" + this.uid + ", userId=" + this.userId + ", pageType=" + this.pageType + ", flowId=" + this.flowId + ", expireDate=" + this.expireDate + ", isApplet=" + this.isApplet + ", action=" + this.action + ", overdueTokenRedirect=" + this.overdueTokenRedirect + ", pathname=" + this.pathname + ", specificationOriginalId=" + this.specificationOriginalId + ")";
        }
    }
}

