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
package com.cornucopia.entity.salary.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="t_salary_workflow")
@TableName(value="t_salary_workflow")
public class SalaryWorkflow
implements Serializable {
    @TableId(value="sid", type=IdType.INPUT)
    @ApiModelProperty(value="\u5ba1\u6279id")
    private Long sid;
    @TableField(value="owner_id")
    @ApiModelProperty(value="\u5ba1\u6279\u6240\u5c5e\u4eba\u7684\u5458\u5de5id")
    private String ownerId;
    @TableField(value="owner_name")
    @ApiModelProperty(value="\u5ba1\u6279\u6240\u5c5e\u4eba\u59d3\u540d")
    private String ownerName;
    @TableField(value="sponsor_id")
    @ApiModelProperty(value="\u53d1\u8d77\u4ebaid")
    private String sponsorId;
    @TableField(value="sponsor_mobile")
    @ApiModelProperty(value="\u53d1\u8d77\u4eba\u624b\u673a\u53f7")
    private String sponsorMobile;
    @TableField(value="sponsor_type")
    @ApiModelProperty(value="\u53d1\u8d77\u4eba\u7c7b\u578b\uff1a0.\u5458\u5de5\u30011.\u7ba1\u7406\u5458")
    private Integer sponsorType;
    @TableField(value="sponsor_name")
    @ApiModelProperty(value="\u53d1\u8d77\u4eba\u59d3\u540d")
    private String sponsorName;
    @TableField(value="department_id")
    @ApiModelProperty(value="\u90e8\u95e8id")
    private String departmentId;
    @TableField(value="department_name")
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String departmentName;
    @TableField(value="flow_type_id")
    @ApiModelProperty(value="\u5ba1\u6279\u7c7b\u578bid")
    private Integer flowTypeId;
    @TableField(value="flow_type_name")
    @ApiModelProperty(value="\u5ba1\u6279\u7c7b\u578b\u540d\u79f0")
    private String flowTypeName;
    @TableField(value="flow_number")
    @ApiModelProperty(value="\u5ba1\u6279\u7f16\u53f7")
    private String flowNumber;
    @TableField(value="remark")
    @ApiModelProperty(value="\u5907\u6ce8")
    private String remark;
    @TableField(value="`status`")
    @ApiModelProperty(value="\u5ba1\u6279\u72b6\u6001")
    private Integer status;
    @TableField(value="confirm_date")
    @ApiModelProperty(value="\u79bb\u804c\u786e\u8ba4\u65f6\u95f4")
    private String confirmDate;
    @TableField(value="addtime")
    @ApiModelProperty(value="\u5ba1\u6279\u53d1\u8d77\u65f6\u95f4")
    private Long addtime;
    @TableField(value="modtime")
    @ApiModelProperty(value="\u5ba1\u6279\u4fee\u6539\u65f6\u95f4")
    private Long modtime;
    @TableField(value="last_step_modtime")
    @ApiModelProperty(value="\u5ba1\u6279\u6700\u540e\u64cd\u4f5c\u65f6\u95f4")
    private Long lastStepModtime;
    @TableField(value="setting")
    @ApiModelProperty(value="\u5ba1\u6279\u7684\u9ad8\u7ea7\u8bbe\u7f6e")
    private String setting;
    @TableField(value="is_sync")
    @ApiModelProperty(value="\u662f\u5426\u5df2\u540c\u6b65\u5230\u81f4\u8fdcOA")
    private Boolean isSync;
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

    public Long getSid() {
        return this.sid;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getSponsorId() {
        return this.sponsorId;
    }

    public String getSponsorMobile() {
        return this.sponsorMobile;
    }

    public Integer getSponsorType() {
        return this.sponsorType;
    }

    public String getSponsorName() {
        return this.sponsorName;
    }

    public String getDepartmentId() {
        return this.departmentId;
    }

    public String getDepartmentName() {
        return this.departmentName;
    }

    public Integer getFlowTypeId() {
        return this.flowTypeId;
    }

    public String getFlowTypeName() {
        return this.flowTypeName;
    }

    public String getFlowNumber() {
        return this.flowNumber;
    }

    public String getRemark() {
        return this.remark;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getConfirmDate() {
        return this.confirmDate;
    }

    public Long getAddtime() {
        return this.addtime;
    }

    public Long getModtime() {
        return this.modtime;
    }

    public Long getLastStepModtime() {
        return this.lastStepModtime;
    }

    public String getSetting() {
        return this.setting;
    }

    public Boolean getIsSync() {
        return this.isSync;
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

    public void setSid(Long sid) {
        this.sid = sid;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setSponsorId(String sponsorId) {
        this.sponsorId = sponsorId;
    }

    public void setSponsorMobile(String sponsorMobile) {
        this.sponsorMobile = sponsorMobile;
    }

    public void setSponsorType(Integer sponsorType) {
        this.sponsorType = sponsorType;
    }

    public void setSponsorName(String sponsorName) {
        this.sponsorName = sponsorName;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setFlowTypeId(Integer flowTypeId) {
        this.flowTypeId = flowTypeId;
    }

    public void setFlowTypeName(String flowTypeName) {
        this.flowTypeName = flowTypeName;
    }

    public void setFlowNumber(String flowNumber) {
        this.flowNumber = flowNumber;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setConfirmDate(String confirmDate) {
        this.confirmDate = confirmDate;
    }

    public void setAddtime(Long addtime) {
        this.addtime = addtime;
    }

    public void setModtime(Long modtime) {
        this.modtime = modtime;
    }

    public void setLastStepModtime(Long lastStepModtime) {
        this.lastStepModtime = lastStepModtime;
    }

    public void setSetting(String setting) {
        this.setting = setting;
    }

    public void setIsSync(Boolean isSync) {
        this.isSync = isSync;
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
        if (!(o instanceof SalaryWorkflow)) {
            return false;
        }
        SalaryWorkflow other = (SalaryWorkflow)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$sid = this.getSid();
        Long other$sid = other.getSid();
        if (this$sid == null ? other$sid != null : !((Object)this$sid).equals(other$sid)) {
            return false;
        }
        Integer this$sponsorType = this.getSponsorType();
        Integer other$sponsorType = other.getSponsorType();
        if (this$sponsorType == null ? other$sponsorType != null : !((Object)this$sponsorType).equals(other$sponsorType)) {
            return false;
        }
        Integer this$flowTypeId = this.getFlowTypeId();
        Integer other$flowTypeId = other.getFlowTypeId();
        if (this$flowTypeId == null ? other$flowTypeId != null : !((Object)this$flowTypeId).equals(other$flowTypeId)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Long this$addtime = this.getAddtime();
        Long other$addtime = other.getAddtime();
        if (this$addtime == null ? other$addtime != null : !((Object)this$addtime).equals(other$addtime)) {
            return false;
        }
        Long this$modtime = this.getModtime();
        Long other$modtime = other.getModtime();
        if (this$modtime == null ? other$modtime != null : !((Object)this$modtime).equals(other$modtime)) {
            return false;
        }
        Long this$lastStepModtime = this.getLastStepModtime();
        Long other$lastStepModtime = other.getLastStepModtime();
        if (this$lastStepModtime == null ? other$lastStepModtime != null : !((Object)this$lastStepModtime).equals(other$lastStepModtime)) {
            return false;
        }
        Boolean this$isSync = this.getIsSync();
        Boolean other$isSync = other.getIsSync();
        if (this$isSync == null ? other$isSync != null : !((Object)this$isSync).equals(other$isSync)) {
            return false;
        }
        Boolean this$isDeleted = this.getIsDeleted();
        Boolean other$isDeleted = other.getIsDeleted();
        if (this$isDeleted == null ? other$isDeleted != null : !((Object)this$isDeleted).equals(other$isDeleted)) {
            return false;
        }
        String this$ownerId = this.getOwnerId();
        String other$ownerId = other.getOwnerId();
        if (this$ownerId == null ? other$ownerId != null : !this$ownerId.equals(other$ownerId)) {
            return false;
        }
        String this$ownerName = this.getOwnerName();
        String other$ownerName = other.getOwnerName();
        if (this$ownerName == null ? other$ownerName != null : !this$ownerName.equals(other$ownerName)) {
            return false;
        }
        String this$sponsorId = this.getSponsorId();
        String other$sponsorId = other.getSponsorId();
        if (this$sponsorId == null ? other$sponsorId != null : !this$sponsorId.equals(other$sponsorId)) {
            return false;
        }
        String this$sponsorMobile = this.getSponsorMobile();
        String other$sponsorMobile = other.getSponsorMobile();
        if (this$sponsorMobile == null ? other$sponsorMobile != null : !this$sponsorMobile.equals(other$sponsorMobile)) {
            return false;
        }
        String this$sponsorName = this.getSponsorName();
        String other$sponsorName = other.getSponsorName();
        if (this$sponsorName == null ? other$sponsorName != null : !this$sponsorName.equals(other$sponsorName)) {
            return false;
        }
        String this$departmentId = this.getDepartmentId();
        String other$departmentId = other.getDepartmentId();
        if (this$departmentId == null ? other$departmentId != null : !this$departmentId.equals(other$departmentId)) {
            return false;
        }
        String this$departmentName = this.getDepartmentName();
        String other$departmentName = other.getDepartmentName();
        if (this$departmentName == null ? other$departmentName != null : !this$departmentName.equals(other$departmentName)) {
            return false;
        }
        String this$flowTypeName = this.getFlowTypeName();
        String other$flowTypeName = other.getFlowTypeName();
        if (this$flowTypeName == null ? other$flowTypeName != null : !this$flowTypeName.equals(other$flowTypeName)) {
            return false;
        }
        String this$flowNumber = this.getFlowNumber();
        String other$flowNumber = other.getFlowNumber();
        if (this$flowNumber == null ? other$flowNumber != null : !this$flowNumber.equals(other$flowNumber)) {
            return false;
        }
        String this$remark = this.getRemark();
        String other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) {
            return false;
        }
        String this$confirmDate = this.getConfirmDate();
        String other$confirmDate = other.getConfirmDate();
        if (this$confirmDate == null ? other$confirmDate != null : !this$confirmDate.equals(other$confirmDate)) {
            return false;
        }
        String this$setting = this.getSetting();
        String other$setting = other.getSetting();
        if (this$setting == null ? other$setting != null : !this$setting.equals(other$setting)) {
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
        return other instanceof SalaryWorkflow;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $sid = this.getSid();
        result = result * 59 + ($sid == null ? 43 : ((Object)$sid).hashCode());
        Integer $sponsorType = this.getSponsorType();
        result = result * 59 + ($sponsorType == null ? 43 : ((Object)$sponsorType).hashCode());
        Integer $flowTypeId = this.getFlowTypeId();
        result = result * 59 + ($flowTypeId == null ? 43 : ((Object)$flowTypeId).hashCode());
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Long $addtime = this.getAddtime();
        result = result * 59 + ($addtime == null ? 43 : ((Object)$addtime).hashCode());
        Long $modtime = this.getModtime();
        result = result * 59 + ($modtime == null ? 43 : ((Object)$modtime).hashCode());
        Long $lastStepModtime = this.getLastStepModtime();
        result = result * 59 + ($lastStepModtime == null ? 43 : ((Object)$lastStepModtime).hashCode());
        Boolean $isSync = this.getIsSync();
        result = result * 59 + ($isSync == null ? 43 : ((Object)$isSync).hashCode());
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        String $ownerId = this.getOwnerId();
        result = result * 59 + ($ownerId == null ? 43 : $ownerId.hashCode());
        String $ownerName = this.getOwnerName();
        result = result * 59 + ($ownerName == null ? 43 : $ownerName.hashCode());
        String $sponsorId = this.getSponsorId();
        result = result * 59 + ($sponsorId == null ? 43 : $sponsorId.hashCode());
        String $sponsorMobile = this.getSponsorMobile();
        result = result * 59 + ($sponsorMobile == null ? 43 : $sponsorMobile.hashCode());
        String $sponsorName = this.getSponsorName();
        result = result * 59 + ($sponsorName == null ? 43 : $sponsorName.hashCode());
        String $departmentId = this.getDepartmentId();
        result = result * 59 + ($departmentId == null ? 43 : $departmentId.hashCode());
        String $departmentName = this.getDepartmentName();
        result = result * 59 + ($departmentName == null ? 43 : $departmentName.hashCode());
        String $flowTypeName = this.getFlowTypeName();
        result = result * 59 + ($flowTypeName == null ? 43 : $flowTypeName.hashCode());
        String $flowNumber = this.getFlowNumber();
        result = result * 59 + ($flowNumber == null ? 43 : $flowNumber.hashCode());
        String $remark = this.getRemark();
        result = result * 59 + ($remark == null ? 43 : $remark.hashCode());
        String $confirmDate = this.getConfirmDate();
        result = result * 59 + ($confirmDate == null ? 43 : $confirmDate.hashCode());
        String $setting = this.getSetting();
        result = result * 59 + ($setting == null ? 43 : $setting.hashCode());
        Date $gmtCreate = this.getGmtCreate();
        result = result * 59 + ($gmtCreate == null ? 43 : ((Object)$gmtCreate).hashCode());
        Date $gmtModified = this.getGmtModified();
        result = result * 59 + ($gmtModified == null ? 43 : ((Object)$gmtModified).hashCode());
        return result;
    }

    public String toString() {
        return "SalaryWorkflow(sid=" + this.getSid() + ", ownerId=" + this.getOwnerId() + ", ownerName=" + this.getOwnerName() + ", sponsorId=" + this.getSponsorId() + ", sponsorMobile=" + this.getSponsorMobile() + ", sponsorType=" + this.getSponsorType() + ", sponsorName=" + this.getSponsorName() + ", departmentId=" + this.getDepartmentId() + ", departmentName=" + this.getDepartmentName() + ", flowTypeId=" + this.getFlowTypeId() + ", flowTypeName=" + this.getFlowTypeName() + ", flowNumber=" + this.getFlowNumber() + ", remark=" + this.getRemark() + ", status=" + this.getStatus() + ", confirmDate=" + this.getConfirmDate() + ", addtime=" + this.getAddtime() + ", modtime=" + this.getModtime() + ", lastStepModtime=" + this.getLastStepModtime() + ", setting=" + this.getSetting() + ", isSync=" + this.getIsSync() + ", gmtCreate=" + this.getGmtCreate() + ", gmtModified=" + this.getGmtModified() + ", isDeleted=" + this.getIsDeleted() + ")";
    }
}

