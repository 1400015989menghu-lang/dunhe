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

@ApiModel(value="com-cornucopia-entity-seeyon-po-SeeyonProject")
@TableName(value="t_seeyon_project")
public class SeeyonProject
implements Serializable {
    @TableId(value="projectCode", type=IdType.INPUT)
    @ApiModelProperty(value="\u7acb\u9879\u7f16\u53f7")
    private String projectCode;
    @TableField(value="salaryManager")
    @ApiModelProperty(value="\u9500\u552e\u4eba\u5458id")
    private String salaryManager;
    @TableField(value="customerName")
    @ApiModelProperty(value="\u5ba2\u6237\u540d\u79f0")
    private String customerName;
    @TableField(value="projectName")
    @ApiModelProperty(value="\u9879\u76ee\u540d\u79f0")
    private String projectName;
    @TableField(value="estimatedTransactionAmount")
    @ApiModelProperty(value="\u9884\u8ba1\u6210\u4ea4\u91d1\u989d")
    private String estimatedTransactionAmount;
    @TableField(value="department")
    @ApiModelProperty(value="\u90e8\u95e8")
    private String department;
    @TableField(value="importanceLevel")
    @ApiModelProperty(value="\u91cd\u8981\u7ea7\u522b")
    private String importanceLevel;
    @TableField(value="applyDate")
    @ApiModelProperty(value="\u7533\u8bf7\u65e5\u671f")
    private String applyDate;
    @TableField(value="finalSigningStatus")
    @ApiModelProperty(value="\u6700\u7ec8\u7b7e\u8ba2\u72b6\u6001")
    private String finalSigningStatus;
    @TableField(value="projectStage")
    @ApiModelProperty(value="\u9879\u76ee\u9636\u6bb5")
    private String projectStage;
    @TableField(value="dataLinkId")
    @ApiModelProperty(value="\u5bf9\u5e94\u6613\u5feb\u62a5id")
    private String dataLinkId;
    @TableField(value="syncState")
    @ApiModelProperty(value="\u540c\u6b65\u72b6\u6001 1\uff1a\u672a\u540c\u6b65\uff0c2\uff1a\u5df2\u540c\u6b65\uff0c3\uff1a\u540c\u6b65\u5931\u8d25")
    private Integer syncState;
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

    public String getProjectCode() {
        return this.projectCode;
    }

    public String getSalaryManager() {
        return this.salaryManager;
    }

    public String getCustomerName() {
        return this.customerName;
    }

    public String getProjectName() {
        return this.projectName;
    }

    public String getEstimatedTransactionAmount() {
        return this.estimatedTransactionAmount;
    }

    public String getDepartment() {
        return this.department;
    }

    public String getImportanceLevel() {
        return this.importanceLevel;
    }

    public String getApplyDate() {
        return this.applyDate;
    }

    public String getFinalSigningStatus() {
        return this.finalSigningStatus;
    }

    public String getProjectStage() {
        return this.projectStage;
    }

    public String getDataLinkId() {
        return this.dataLinkId;
    }

    public Integer getSyncState() {
        return this.syncState;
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

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public void setSalaryManager(String salaryManager) {
        this.salaryManager = salaryManager;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setEstimatedTransactionAmount(String estimatedTransactionAmount) {
        this.estimatedTransactionAmount = estimatedTransactionAmount;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setImportanceLevel(String importanceLevel) {
        this.importanceLevel = importanceLevel;
    }

    public void setApplyDate(String applyDate) {
        this.applyDate = applyDate;
    }

    public void setFinalSigningStatus(String finalSigningStatus) {
        this.finalSigningStatus = finalSigningStatus;
    }

    public void setProjectStage(String projectStage) {
        this.projectStage = projectStage;
    }

    public void setDataLinkId(String dataLinkId) {
        this.dataLinkId = dataLinkId;
    }

    public void setSyncState(Integer syncState) {
        this.syncState = syncState;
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
        if (!(o instanceof SeeyonProject)) {
            return false;
        }
        SeeyonProject other = (SeeyonProject)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$syncState = this.getSyncState();
        Integer other$syncState = other.getSyncState();
        if (this$syncState == null ? other$syncState != null : !((Object)this$syncState).equals(other$syncState)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$projectCode = this.getProjectCode();
        String other$projectCode = other.getProjectCode();
        if (this$projectCode == null ? other$projectCode != null : !this$projectCode.equals(other$projectCode)) {
            return false;
        }
        String this$salaryManager = this.getSalaryManager();
        String other$salaryManager = other.getSalaryManager();
        if (this$salaryManager == null ? other$salaryManager != null : !this$salaryManager.equals(other$salaryManager)) {
            return false;
        }
        String this$customerName = this.getCustomerName();
        String other$customerName = other.getCustomerName();
        if (this$customerName == null ? other$customerName != null : !this$customerName.equals(other$customerName)) {
            return false;
        }
        String this$projectName = this.getProjectName();
        String other$projectName = other.getProjectName();
        if (this$projectName == null ? other$projectName != null : !this$projectName.equals(other$projectName)) {
            return false;
        }
        String this$estimatedTransactionAmount = this.getEstimatedTransactionAmount();
        String other$estimatedTransactionAmount = other.getEstimatedTransactionAmount();
        if (this$estimatedTransactionAmount == null ? other$estimatedTransactionAmount != null : !this$estimatedTransactionAmount.equals(other$estimatedTransactionAmount)) {
            return false;
        }
        String this$department = this.getDepartment();
        String other$department = other.getDepartment();
        if (this$department == null ? other$department != null : !this$department.equals(other$department)) {
            return false;
        }
        String this$importanceLevel = this.getImportanceLevel();
        String other$importanceLevel = other.getImportanceLevel();
        if (this$importanceLevel == null ? other$importanceLevel != null : !this$importanceLevel.equals(other$importanceLevel)) {
            return false;
        }
        String this$applyDate = this.getApplyDate();
        String other$applyDate = other.getApplyDate();
        if (this$applyDate == null ? other$applyDate != null : !this$applyDate.equals(other$applyDate)) {
            return false;
        }
        String this$finalSigningStatus = this.getFinalSigningStatus();
        String other$finalSigningStatus = other.getFinalSigningStatus();
        if (this$finalSigningStatus == null ? other$finalSigningStatus != null : !this$finalSigningStatus.equals(other$finalSigningStatus)) {
            return false;
        }
        String this$projectStage = this.getProjectStage();
        String other$projectStage = other.getProjectStage();
        if (this$projectStage == null ? other$projectStage != null : !this$projectStage.equals(other$projectStage)) {
            return false;
        }
        String this$dataLinkId = this.getDataLinkId();
        String other$dataLinkId = other.getDataLinkId();
        if (this$dataLinkId == null ? other$dataLinkId != null : !this$dataLinkId.equals(other$dataLinkId)) {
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
        return other instanceof SeeyonProject;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $syncState = this.getSyncState();
        result = result * 59 + ($syncState == null ? 43 : ((Object)$syncState).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $projectCode = this.getProjectCode();
        result = result * 59 + ($projectCode == null ? 43 : $projectCode.hashCode());
        String $salaryManager = this.getSalaryManager();
        result = result * 59 + ($salaryManager == null ? 43 : $salaryManager.hashCode());
        String $customerName = this.getCustomerName();
        result = result * 59 + ($customerName == null ? 43 : $customerName.hashCode());
        String $projectName = this.getProjectName();
        result = result * 59 + ($projectName == null ? 43 : $projectName.hashCode());
        String $estimatedTransactionAmount = this.getEstimatedTransactionAmount();
        result = result * 59 + ($estimatedTransactionAmount == null ? 43 : $estimatedTransactionAmount.hashCode());
        String $department = this.getDepartment();
        result = result * 59 + ($department == null ? 43 : $department.hashCode());
        String $importanceLevel = this.getImportanceLevel();
        result = result * 59 + ($importanceLevel == null ? 43 : $importanceLevel.hashCode());
        String $applyDate = this.getApplyDate();
        result = result * 59 + ($applyDate == null ? 43 : $applyDate.hashCode());
        String $finalSigningStatus = this.getFinalSigningStatus();
        result = result * 59 + ($finalSigningStatus == null ? 43 : $finalSigningStatus.hashCode());
        String $projectStage = this.getProjectStage();
        result = result * 59 + ($projectStage == null ? 43 : $projectStage.hashCode());
        String $dataLinkId = this.getDataLinkId();
        result = result * 59 + ($dataLinkId == null ? 43 : $dataLinkId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonProject(projectCode=" + this.getProjectCode() + ", salaryManager=" + this.getSalaryManager() + ", customerName=" + this.getCustomerName() + ", projectName=" + this.getProjectName() + ", estimatedTransactionAmount=" + this.getEstimatedTransactionAmount() + ", department=" + this.getDepartment() + ", importanceLevel=" + this.getImportanceLevel() + ", applyDate=" + this.getApplyDate() + ", finalSigningStatus=" + this.getFinalSigningStatus() + ", projectStage=" + this.getProjectStage() + ", dataLinkId=" + this.getDataLinkId() + ", syncState=" + this.getSyncState() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

