/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.annotation.IdType
 *  com.baomidou.mybatisplus.annotation.TableField
 *  com.baomidou.mybatisplus.annotation.TableId
 *  com.baomidou.mybatisplus.annotation.TableName
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.hose.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-hose-po-HoseMessage")
@TableName(value="t_hose_message")
public class HoseMessage
implements Serializable {
    @TableId(value="messageId", type=IdType.INPUT)
    @ApiModelProperty(value="\u4e3b\u952e")
    private Long messageId;
    @TableField(value="flowId")
    @ApiModelProperty(value="\u6d41\u7a0bid")
    private String flowId;
    @TableField(value="nodeId")
    @ApiModelProperty(value="\u8282\u70b9id")
    private String nodeId;
    @TableField(value="openId")
    @ApiModelProperty(value="\u63a5\u6536\u4ebaid")
    private String openId;
    @TableField(value="dealStatus")
    @ApiModelProperty(value="\u5904\u7406\u72b6\u6001")
    private Integer dealStatus;
    @TableField(value="`channel`")
    @ApiModelProperty(value="\u6e20\u9053")
    private String channel;
    @TableField(value="action")
    @ApiModelProperty(value="\u52a8\u4f5c")
    private String action;
    @TableField(value="createTime")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date createTime;
    @TableField(value="updateTime")
    @ApiModelProperty(value="\u66f4\u65b0\u65f6\u95f4")
    private Date updateTime;
    @TableField(value="isDelete")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Boolean isDelete;
    private static final long serialVersionUID = 1L;

    public Long getMessageId() {
        return this.messageId;
    }

    public String getFlowId() {
        return this.flowId;
    }

    public String getNodeId() {
        return this.nodeId;
    }

    public String getOpenId() {
        return this.openId;
    }

    public Integer getDealStatus() {
        return this.dealStatus;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getAction() {
        return this.action;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public Date getUpdateTime() {
        return this.updateTime;
    }

    public Boolean getIsDelete() {
        return this.isDelete;
    }

    public void setMessageId(Long messageId) {
        this.messageId = messageId;
    }

    public void setFlowId(String flowId) {
        this.flowId = flowId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public void setDealStatus(Integer dealStatus) {
        this.dealStatus = dealStatus;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public void setIsDelete(Boolean isDelete) {
        this.isDelete = isDelete;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HoseMessage)) {
            return false;
        }
        HoseMessage other = (HoseMessage)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$messageId = this.getMessageId();
        Long other$messageId = other.getMessageId();
        if (this$messageId == null ? other$messageId != null : !((Object)this$messageId).equals(other$messageId)) {
            return false;
        }
        Integer this$dealStatus = this.getDealStatus();
        Integer other$dealStatus = other.getDealStatus();
        if (this$dealStatus == null ? other$dealStatus != null : !((Object)this$dealStatus).equals(other$dealStatus)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$flowId = this.getFlowId();
        String other$flowId = other.getFlowId();
        if (this$flowId == null ? other$flowId != null : !this$flowId.equals(other$flowId)) {
            return false;
        }
        String this$nodeId = this.getNodeId();
        String other$nodeId = other.getNodeId();
        if (this$nodeId == null ? other$nodeId != null : !this$nodeId.equals(other$nodeId)) {
            return false;
        }
        String this$openId = this.getOpenId();
        String other$openId = other.getOpenId();
        if (this$openId == null ? other$openId != null : !this$openId.equals(other$openId)) {
            return false;
        }
        String this$channel = this.getChannel();
        String other$channel = other.getChannel();
        if (this$channel == null ? other$channel != null : !this$channel.equals(other$channel)) {
            return false;
        }
        String this$action = this.getAction();
        String other$action = other.getAction();
        if (this$action == null ? other$action != null : !this$action.equals(other$action)) {
            return false;
        }
        Date this$createTime = this.getCreateTime();
        Date other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !((Object)this$createTime).equals(other$createTime)) {
            return false;
        }
        Date this$updateTime = this.getUpdateTime();
        Date other$updateTime = other.getUpdateTime();
        return !(this$updateTime == null ? other$updateTime != null : !((Object)this$updateTime).equals(other$updateTime));
    }

    protected boolean canEqual(Object other) {
        return other instanceof HoseMessage;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $messageId = this.getMessageId();
        result = result * 59 + ($messageId == null ? 43 : ((Object)$messageId).hashCode());
        Integer $dealStatus = this.getDealStatus();
        result = result * 59 + ($dealStatus == null ? 43 : ((Object)$dealStatus).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $flowId = this.getFlowId();
        result = result * 59 + ($flowId == null ? 43 : $flowId.hashCode());
        String $nodeId = this.getNodeId();
        result = result * 59 + ($nodeId == null ? 43 : $nodeId.hashCode());
        String $openId = this.getOpenId();
        result = result * 59 + ($openId == null ? 43 : $openId.hashCode());
        String $channel = this.getChannel();
        result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
        String $action = this.getAction();
        result = result * 59 + ($action == null ? 43 : $action.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "HoseMessage(messageId=" + this.getMessageId() + ", flowId=" + this.getFlowId() + ", nodeId=" + this.getNodeId() + ", openId=" + this.getOpenId() + ", dealStatus=" + this.getDealStatus() + ", channel=" + this.getChannel() + ", action=" + this.getAction() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

