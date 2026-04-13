/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.seeyon.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

@ApiModel(value="SeeyonMessageVO", description="\u81f4\u8fdcOA\u6d88\u606f\u4f53")
public class SeeyonMessageVO {
    @ApiModelProperty(value="\u53d1\u8d77\u8005ID \u4e0e\u53d1\u8d77\u8005\u767b\u5f55\u540d\u3010senderLoginName\u3011\u586b\u5199\u4e00\u4e2a\u5373\u53ef")
    private String sendUserId;
    @ApiModelProperty(value="\u53d1\u8d77\u8005\u767b\u5f55\u540d \u4e0e\u53d1\u8d77\u8005ID\u3010sendUserId\u3011\u586b\u5199\u4e00\u4e2a\u5373\u53ef")
    private String senderLoginName;
    @ApiModelProperty(value="\u63a5\u6536\u4eba\u4e3a\u767b\u5f55\u540d\uff0c\u53ef\u4ee5\u591a\u4eba\u63a5\u6536")
    private List<String> loginNames;
    @ApiModelProperty(value="\u63a5\u6536\u4eba\u4e3a\u7528\u6237ID\uff0c\u53ef\u4ee5\u591a\u4eba\u63a5\u6536")
    private List<Long> userIds;
    @ApiModelProperty(value="\u6d88\u606f\u5185\u5bb9\uff1a\u53ef\u4ee5\u662f\u53d1\u9001\u4eba\uff0c\u6807\u9898\uff0c\u5185\u5bb9\u7684\u7ec4\u5408")
    private String content;
    @ApiModelProperty(value="\u63a5\u6536\u4eba\u89e6\u53d1\u7684\u94fe\u63a5\uff0c\u8ddf\u63a5\u6536\u4eba\u4e00\u4e00\u5bf9\u5e94\uff0c\u5982\u679c\u4e3a\u7a7a\u5219\u6b64\u63a5\u6536\u4eba\u6ca1\u6709\u94fe\u63a5")
    private List<String> url;

    public String getSendUserId() {
        return this.sendUserId;
    }

    public String getSenderLoginName() {
        return this.senderLoginName;
    }

    public List<String> getLoginNames() {
        return this.loginNames;
    }

    public List<Long> getUserIds() {
        return this.userIds;
    }

    public String getContent() {
        return this.content;
    }

    public List<String> getUrl() {
        return this.url;
    }

    public void setSendUserId(String sendUserId) {
        this.sendUserId = sendUserId;
    }

    public void setSenderLoginName(String senderLoginName) {
        this.senderLoginName = senderLoginName;
    }

    public void setLoginNames(List<String> loginNames) {
        this.loginNames = loginNames;
    }

    public void setUserIds(List<Long> userIds) {
        this.userIds = userIds;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setUrl(List<String> url) {
        this.url = url;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SeeyonMessageVO)) {
            return false;
        }
        SeeyonMessageVO other = (SeeyonMessageVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$sendUserId = this.getSendUserId();
        String other$sendUserId = other.getSendUserId();
        if (this$sendUserId == null ? other$sendUserId != null : !this$sendUserId.equals(other$sendUserId)) {
            return false;
        }
        String this$senderLoginName = this.getSenderLoginName();
        String other$senderLoginName = other.getSenderLoginName();
        if (this$senderLoginName == null ? other$senderLoginName != null : !this$senderLoginName.equals(other$senderLoginName)) {
            return false;
        }
        List<String> this$loginNames = this.getLoginNames();
        List<String> other$loginNames = other.getLoginNames();
        if (this$loginNames == null ? other$loginNames != null : !((Object)this$loginNames).equals(other$loginNames)) {
            return false;
        }
        List<Long> this$userIds = this.getUserIds();
        List<Long> other$userIds = other.getUserIds();
        if (this$userIds == null ? other$userIds != null : !((Object)this$userIds).equals(other$userIds)) {
            return false;
        }
        String this$content = this.getContent();
        String other$content = other.getContent();
        if (this$content == null ? other$content != null : !this$content.equals(other$content)) {
            return false;
        }
        List<String> this$url = this.getUrl();
        List<String> other$url = other.getUrl();
        return !(this$url == null ? other$url != null : !((Object)this$url).equals(other$url));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SeeyonMessageVO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $sendUserId = this.getSendUserId();
        result = result * 59 + ($sendUserId == null ? 43 : $sendUserId.hashCode());
        String $senderLoginName = this.getSenderLoginName();
        result = result * 59 + ($senderLoginName == null ? 43 : $senderLoginName.hashCode());
        List<String> $loginNames = this.getLoginNames();
        result = result * 59 + ($loginNames == null ? 43 : ((Object)$loginNames).hashCode());
        List<Long> $userIds = this.getUserIds();
        result = result * 59 + ($userIds == null ? 43 : ((Object)$userIds).hashCode());
        String $content = this.getContent();
        result = result * 59 + ($content == null ? 43 : $content.hashCode());
        List<String> $url = this.getUrl();
        result = result * 59 + ($url == null ? 43 : ((Object)$url).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonMessageVO(sendUserId=" + this.getSendUserId() + ", senderLoginName=" + this.getSenderLoginName() + ", loginNames=" + this.getLoginNames() + ", userIds=" + this.getUserIds() + ", content=" + this.getContent() + ", url=" + this.getUrl() + ")";
    }
}

