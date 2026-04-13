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
package com.cornucopia.entity.helios.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-helios-po-HeliosTravel")
@TableName(value="t_helios_travel")
public class HeliosTravel
implements Serializable {
    @TableId(value="businessCode", type=IdType.INPUT)
    @ApiModelProperty(value="\u7533\u8bf7\u5355\u53f7")
    private String businessCode;
    @TableField(value="participantEmpId")
    @ApiModelProperty(value="\u53c2\u4e0e\u4eba\u5de5\u53f7")
    private String participantEmpId;
    @TableField(value="startDate")
    @ApiModelProperty(value="\u51fa\u5dee\u5f00\u59cb\u65e5\u671f")
    private String startDate;
    @TableField(value="startPart")
    @ApiModelProperty(value="\u51fa\u5dee\u5f00\u59cb\u65e5\u671f")
    private String startPart;
    @TableField(value="endDate")
    @ApiModelProperty(value="\u51fa\u5dee\u7ed3\u675f\u65e5\u671f")
    private String endDate;
    @TableField(value="endPart")
    @ApiModelProperty(value="\u51fa\u5dee\u5f00\u59cb\u65e5\u671f")
    private String endPart;
    @TableField(value="appApprovalDate")
    @ApiModelProperty(value="\u5ba1\u6279\u901a\u8fc7\u65e5\u671f")
    private String appApprovalDate;
    @TableField(value="thirdDataId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u8bb0\u5f55id")
    private String thirdDataId;
    @TableField(value="thirdEmpId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u5458\u5de5id")
    private String thirdEmpId;
    @TableField(value="syncStatus")
    @ApiModelProperty(value="\u540c\u6b65\u72b6\u6001")
    private Integer syncStatus;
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

    public String getBusinessCode() {
        return this.businessCode;
    }

    public String getParticipantEmpId() {
        return this.participantEmpId;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getStartPart() {
        return this.startPart;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getEndPart() {
        return this.endPart;
    }

    public String getAppApprovalDate() {
        return this.appApprovalDate;
    }

    public String getThirdDataId() {
        return this.thirdDataId;
    }

    public String getThirdEmpId() {
        return this.thirdEmpId;
    }

    public Integer getSyncStatus() {
        return this.syncStatus;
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

    public void setBusinessCode(String businessCode) {
        this.businessCode = businessCode;
    }

    public void setParticipantEmpId(String participantEmpId) {
        this.participantEmpId = participantEmpId;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setStartPart(String startPart) {
        this.startPart = startPart;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setEndPart(String endPart) {
        this.endPart = endPart;
    }

    public void setAppApprovalDate(String appApprovalDate) {
        this.appApprovalDate = appApprovalDate;
    }

    public void setThirdDataId(String thirdDataId) {
        this.thirdDataId = thirdDataId;
    }

    public void setThirdEmpId(String thirdEmpId) {
        this.thirdEmpId = thirdEmpId;
    }

    public void setSyncStatus(Integer syncStatus) {
        this.syncStatus = syncStatus;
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
        if (!(o instanceof HeliosTravel)) {
            return false;
        }
        HeliosTravel other = (HeliosTravel)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$syncStatus = this.getSyncStatus();
        Integer other$syncStatus = other.getSyncStatus();
        if (this$syncStatus == null ? other$syncStatus != null : !((Object)this$syncStatus).equals(other$syncStatus)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$businessCode = this.getBusinessCode();
        String other$businessCode = other.getBusinessCode();
        if (this$businessCode == null ? other$businessCode != null : !this$businessCode.equals(other$businessCode)) {
            return false;
        }
        String this$participantEmpId = this.getParticipantEmpId();
        String other$participantEmpId = other.getParticipantEmpId();
        if (this$participantEmpId == null ? other$participantEmpId != null : !this$participantEmpId.equals(other$participantEmpId)) {
            return false;
        }
        String this$startDate = this.getStartDate();
        String other$startDate = other.getStartDate();
        if (this$startDate == null ? other$startDate != null : !this$startDate.equals(other$startDate)) {
            return false;
        }
        String this$startPart = this.getStartPart();
        String other$startPart = other.getStartPart();
        if (this$startPart == null ? other$startPart != null : !this$startPart.equals(other$startPart)) {
            return false;
        }
        String this$endDate = this.getEndDate();
        String other$endDate = other.getEndDate();
        if (this$endDate == null ? other$endDate != null : !this$endDate.equals(other$endDate)) {
            return false;
        }
        String this$endPart = this.getEndPart();
        String other$endPart = other.getEndPart();
        if (this$endPart == null ? other$endPart != null : !this$endPart.equals(other$endPart)) {
            return false;
        }
        String this$appApprovalDate = this.getAppApprovalDate();
        String other$appApprovalDate = other.getAppApprovalDate();
        if (this$appApprovalDate == null ? other$appApprovalDate != null : !this$appApprovalDate.equals(other$appApprovalDate)) {
            return false;
        }
        String this$thirdDataId = this.getThirdDataId();
        String other$thirdDataId = other.getThirdDataId();
        if (this$thirdDataId == null ? other$thirdDataId != null : !this$thirdDataId.equals(other$thirdDataId)) {
            return false;
        }
        String this$thirdEmpId = this.getThirdEmpId();
        String other$thirdEmpId = other.getThirdEmpId();
        if (this$thirdEmpId == null ? other$thirdEmpId != null : !this$thirdEmpId.equals(other$thirdEmpId)) {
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
        return other instanceof HeliosTravel;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $syncStatus = this.getSyncStatus();
        result = result * 59 + ($syncStatus == null ? 43 : ((Object)$syncStatus).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $businessCode = this.getBusinessCode();
        result = result * 59 + ($businessCode == null ? 43 : $businessCode.hashCode());
        String $participantEmpId = this.getParticipantEmpId();
        result = result * 59 + ($participantEmpId == null ? 43 : $participantEmpId.hashCode());
        String $startDate = this.getStartDate();
        result = result * 59 + ($startDate == null ? 43 : $startDate.hashCode());
        String $startPart = this.getStartPart();
        result = result * 59 + ($startPart == null ? 43 : $startPart.hashCode());
        String $endDate = this.getEndDate();
        result = result * 59 + ($endDate == null ? 43 : $endDate.hashCode());
        String $endPart = this.getEndPart();
        result = result * 59 + ($endPart == null ? 43 : $endPart.hashCode());
        String $appApprovalDate = this.getAppApprovalDate();
        result = result * 59 + ($appApprovalDate == null ? 43 : $appApprovalDate.hashCode());
        String $thirdDataId = this.getThirdDataId();
        result = result * 59 + ($thirdDataId == null ? 43 : $thirdDataId.hashCode());
        String $thirdEmpId = this.getThirdEmpId();
        result = result * 59 + ($thirdEmpId == null ? 43 : $thirdEmpId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "HeliosTravel(businessCode=" + this.getBusinessCode() + ", participantEmpId=" + this.getParticipantEmpId() + ", startDate=" + this.getStartDate() + ", startPart=" + this.getStartPart() + ", endDate=" + this.getEndDate() + ", endPart=" + this.getEndPart() + ", appApprovalDate=" + this.getAppApprovalDate() + ", thirdDataId=" + this.getThirdDataId() + ", thirdEmpId=" + this.getThirdEmpId() + ", syncStatus=" + this.getSyncStatus() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

