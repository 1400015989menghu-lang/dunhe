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
package com.cornucopia.entity.seeyon.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="t_pending_message")
@TableName(value="t_pending_message")
public class PendingMessage
implements Serializable {
    @TableId(value="message_id", type=IdType.INPUT)
    @ApiModelProperty(value="\u552f\u4e00\u6d88\u606f\u6807\u8bc6")
    private String messageId;
    @TableField(value="`type`")
    @ApiModelProperty(value="\u6d88\u606f\u7c7b\u578b")
    private String type;
    @TableField(value="send_time")
    @ApiModelProperty(value="\u53d1\u9001\u65f6\u95f4\u6233")
    private Date sendTime;
    @TableField(value="sid")
    @ApiModelProperty(value="\u5ba1\u6279id")
    private String sid;
    @TableField(value="title")
    @ApiModelProperty(value="\u6807\u9898")
    private String title;
    @TableField(value="sender_name")
    @ApiModelProperty(value="\u53d1\u8d77\u4eba\u59d3\u540d")
    private String senderName;
    @TableField(value="third_sender_id")
    @ApiModelProperty(value="\u5f85\u529e\u53d1\u9001\u4ebaid")
    private String thirdSenderId;
    @TableField(value="third_receiver_ids")
    @ApiModelProperty(value="\u5f85\u529e\u63a5\u6536\u4ebaid")
    private String thirdReceiverIds;
    @TableField(value="creation_date")
    @ApiModelProperty(value="\u5f85\u529e\u521b\u5efa\u65f6\u95f4")
    private Date creationDate;
    @TableField(value="node_status")
    @ApiModelProperty(value="\u8282\u70b9\u72b6\u6001")
    private Integer nodeStatus;
    @TableField(value="`state`")
    @ApiModelProperty(value="\u72b6\u6001")
    private Integer state;
    @TableField(value="sub_state")
    @ApiModelProperty(value="\u5904\u7406\u540e\u72b6\u6001")
    private Integer subState;
    @TableField(value="content")
    @ApiModelProperty(value="\u5e94\u7528\u4e0b\u8f7d\u5730\u5740")
    private String content;
    @TableField(value="url")
    @ApiModelProperty(value="PC\u7aef\u4f20\u7edf\u94fe\u63a5\u5730\u5740")
    private String url;
    @TableField(value="gmt_create")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date gmtCreate;
    @TableField(value="gmt_modified")
    @ApiModelProperty(value="\u4fee\u6539\u65f6\u95f4")
    private Date gmtModified;
    @TableField(value="is_deleted")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Boolean isDeleted;
    private static final long serialVersionUID = 1L;

    public String getMessageId() {
        return this.messageId;
    }

    public String getType() {
        return this.type;
    }

    public Date getSendTime() {
        return this.sendTime;
    }

    public String getSid() {
        return this.sid;
    }

    public String getTitle() {
        return this.title;
    }

    public String getSenderName() {
        return this.senderName;
    }

    public String getThirdSenderId() {
        return this.thirdSenderId;
    }

    public String getThirdReceiverIds() {
        return this.thirdReceiverIds;
    }

    public Date getCreationDate() {
        return this.creationDate;
    }

    public Integer getNodeStatus() {
        return this.nodeStatus;
    }

    public Integer getState() {
        return this.state;
    }

    public Integer getSubState() {
        return this.subState;
    }

    public String getContent() {
        return this.content;
    }

    public String getUrl() {
        return this.url;
    }

    public Date getGmtCreate() {
        return this.gmtCreate;
    }

    public Date getGmtModified() {
        return this.gmtModified;
    }

    public Boolean getIsDeleted() {
        return this.isDeleted;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setSendTime(Date sendTime) {
        this.sendTime = sendTime;
    }

    public void setSid(String sid) {
        this.sid = sid;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public void setThirdSenderId(String thirdSenderId) {
        this.thirdSenderId = thirdSenderId;
    }

    public void setThirdReceiverIds(String thirdReceiverIds) {
        this.thirdReceiverIds = thirdReceiverIds;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public void setNodeStatus(Integer nodeStatus) {
        this.nodeStatus = nodeStatus;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public void setSubState(Integer subState) {
        this.subState = subState;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setGmtCreate(Date gmtCreate) {
        this.gmtCreate = gmtCreate;
    }

    public void setGmtModified(Date gmtModified) {
        this.gmtModified = gmtModified;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PendingMessage)) {
            return false;
        }
        PendingMessage other = (PendingMessage)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$nodeStatus = this.getNodeStatus();
        Integer other$nodeStatus = other.getNodeStatus();
        if (this$nodeStatus == null ? other$nodeStatus != null : !((Object)this$nodeStatus).equals(other$nodeStatus)) {
            return false;
        }
        Integer this$state = this.getState();
        Integer other$state = other.getState();
        if (this$state == null ? other$state != null : !((Object)this$state).equals(other$state)) {
            return false;
        }
        Integer this$subState = this.getSubState();
        Integer other$subState = other.getSubState();
        if (this$subState == null ? other$subState != null : !((Object)this$subState).equals(other$subState)) {
            return false;
        }
        Boolean this$isDeleted = this.getIsDeleted();
        Boolean other$isDeleted = other.getIsDeleted();
        if (this$isDeleted == null ? other$isDeleted != null : !((Object)this$isDeleted).equals(other$isDeleted)) {
            return false;
        }
        String this$messageId = this.getMessageId();
        String other$messageId = other.getMessageId();
        if (this$messageId == null ? other$messageId != null : !this$messageId.equals(other$messageId)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        Date this$sendTime = this.getSendTime();
        Date other$sendTime = other.getSendTime();
        if (this$sendTime == null ? other$sendTime != null : !((Object)this$sendTime).equals(other$sendTime)) {
            return false;
        }
        String this$sid = this.getSid();
        String other$sid = other.getSid();
        if (this$sid == null ? other$sid != null : !this$sid.equals(other$sid)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        String this$senderName = this.getSenderName();
        String other$senderName = other.getSenderName();
        if (this$senderName == null ? other$senderName != null : !this$senderName.equals(other$senderName)) {
            return false;
        }
        String this$thirdSenderId = this.getThirdSenderId();
        String other$thirdSenderId = other.getThirdSenderId();
        if (this$thirdSenderId == null ? other$thirdSenderId != null : !this$thirdSenderId.equals(other$thirdSenderId)) {
            return false;
        }
        String this$thirdReceiverIds = this.getThirdReceiverIds();
        String other$thirdReceiverIds = other.getThirdReceiverIds();
        if (this$thirdReceiverIds == null ? other$thirdReceiverIds != null : !this$thirdReceiverIds.equals(other$thirdReceiverIds)) {
            return false;
        }
        Date this$creationDate = this.getCreationDate();
        Date other$creationDate = other.getCreationDate();
        if (this$creationDate == null ? other$creationDate != null : !((Object)this$creationDate).equals(other$creationDate)) {
            return false;
        }
        String this$content = this.getContent();
        String other$content = other.getContent();
        if (this$content == null ? other$content != null : !this$content.equals(other$content)) {
            return false;
        }
        String this$url = this.getUrl();
        String other$url = other.getUrl();
        if (this$url == null ? other$url != null : !this$url.equals(other$url)) {
            return false;
        }
        Date this$gmtCreate = this.getGmtCreate();
        Date other$gmtCreate = other.getGmtCreate();
        if (this$gmtCreate == null ? other$gmtCreate != null : !((Object)this$gmtCreate).equals(other$gmtCreate)) {
            return false;
        }
        Date this$gmtModified = this.getGmtModified();
        Date other$gmtModified = other.getGmtModified();
        return !(this$gmtModified == null ? other$gmtModified != null : !((Object)this$gmtModified).equals(other$gmtModified));
    }

    protected boolean canEqual(Object other) {
        return other instanceof PendingMessage;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $nodeStatus = this.getNodeStatus();
        result = result * 59 + ($nodeStatus == null ? 43 : ((Object)$nodeStatus).hashCode());
        Integer $state = this.getState();
        result = result * 59 + ($state == null ? 43 : ((Object)$state).hashCode());
        Integer $subState = this.getSubState();
        result = result * 59 + ($subState == null ? 43 : ((Object)$subState).hashCode());
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        String $messageId = this.getMessageId();
        result = result * 59 + ($messageId == null ? 43 : $messageId.hashCode());
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        Date $sendTime = this.getSendTime();
        result = result * 59 + ($sendTime == null ? 43 : ((Object)$sendTime).hashCode());
        String $sid = this.getSid();
        result = result * 59 + ($sid == null ? 43 : $sid.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        String $senderName = this.getSenderName();
        result = result * 59 + ($senderName == null ? 43 : $senderName.hashCode());
        String $thirdSenderId = this.getThirdSenderId();
        result = result * 59 + ($thirdSenderId == null ? 43 : $thirdSenderId.hashCode());
        String $thirdReceiverIds = this.getThirdReceiverIds();
        result = result * 59 + ($thirdReceiverIds == null ? 43 : $thirdReceiverIds.hashCode());
        Date $creationDate = this.getCreationDate();
        result = result * 59 + ($creationDate == null ? 43 : ((Object)$creationDate).hashCode());
        String $content = this.getContent();
        result = result * 59 + ($content == null ? 43 : $content.hashCode());
        String $url = this.getUrl();
        result = result * 59 + ($url == null ? 43 : $url.hashCode());
        Date $gmtCreate = this.getGmtCreate();
        result = result * 59 + ($gmtCreate == null ? 43 : ((Object)$gmtCreate).hashCode());
        Date $gmtModified = this.getGmtModified();
        result = result * 59 + ($gmtModified == null ? 43 : ((Object)$gmtModified).hashCode());
        return result;
    }

    public String toString() {
        return "PendingMessage(messageId=" + this.getMessageId() + ", type=" + this.getType() + ", sendTime=" + this.getSendTime() + ", sid=" + this.getSid() + ", title=" + this.getTitle() + ", senderName=" + this.getSenderName() + ", thirdSenderId=" + this.getThirdSenderId() + ", thirdReceiverIds=" + this.getThirdReceiverIds() + ", creationDate=" + this.getCreationDate() + ", nodeStatus=" + this.getNodeStatus() + ", state=" + this.getState() + ", subState=" + this.getSubState() + ", content=" + this.getContent() + ", url=" + this.getUrl() + ", gmtCreate=" + this.getGmtCreate() + ", gmtModified=" + this.getGmtModified() + ", isDeleted=" + this.getIsDeleted() + ")";
    }
}

