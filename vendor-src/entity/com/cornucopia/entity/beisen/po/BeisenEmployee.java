/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.annotation.FieldStrategy
 *  com.baomidou.mybatisplus.annotation.IdType
 *  com.baomidou.mybatisplus.annotation.TableField
 *  com.baomidou.mybatisplus.annotation.TableId
 *  com.baomidou.mybatisplus.annotation.TableName
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.beisen.po;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-beisen-po-BeisenEmployee")
@TableName(value="t_beisen_employee")
public class BeisenEmployee
implements Serializable {
    @TableId(value="userID", type=IdType.INPUT)
    @ApiModelProperty(value="\u5458\u5de5id")
    private String userID;
    @TableField(value="name")
    @ApiModelProperty(value="\u59d3\u540d")
    private String name;
    @TableField(value="email")
    @ApiModelProperty(value="\u90ae\u7bb1")
    private String email;
    @TableField(value="gender")
    @ApiModelProperty(value="\u6027\u522b")
    private Integer gender;
    @TableField(value="approvalStatus")
    @ApiModelProperty(value="\u5ba1\u6279\u72b6\u6001")
    private Integer approvalStatus;
    @TableField(value="inviteForActivation")
    @ApiModelProperty(value="\u9080\u8bf7\u6fc0\u6d3b\u8d26\u53f7")
    private Integer inviteForActivation;
    @TableField(value="mobilePhone")
    @ApiModelProperty(value="\u624b\u673a\u53f7\u7801")
    private String mobilePhone;
    @TableField(value="workEmail")
    @ApiModelProperty(value="\u5de5\u4f5c\u90ae\u7bb1")
    private String workEmail;
    @TableField(value="backupMail")
    @ApiModelProperty(value="\u4e2a\u4eba\u90ae\u7bb1")
    private String backupMail;
    @TableField(value="orderCode")
    @ApiModelProperty(value="\u6392\u5e8f\u7f16\u7801")
    private String orderCode;
    @TableField(value="oIdDepartment")
    @ApiModelProperty(value="\u90e8\u95e8id")
    private String oIdDepartment;
    @TableField(value="isHaveProbation")
    @ApiModelProperty(value="\u662f\u5426\u6709\u8bd5\u7528\u671f")
    private Integer isHaveProbation;
    @TableField(value="jobNumber")
    @ApiModelProperty(value="\u5de5\u53f7")
    private String jobNumber;
    @TableField(value="entryDate")
    @ApiModelProperty(value="\u5165\u804c\u65e5\u671f")
    private String entryDate;
    @TableField(value="isCurrentRecord")
    @ApiModelProperty(value="\u5f53\u524d\u662f\u5426\u751f\u6548")
    private Integer isCurrentRecord;
    @TableField(value="startDate")
    @ApiModelProperty(value="\u751f\u6548\u65e5\u671f")
    private String startDate;
    @TableField(value="employeeStatus", updateStrategy=FieldStrategy.IGNORED)
    @ApiModelProperty(value="\u4eba\u5458\u72b6\u6001")
    private Integer employeeStatus;
    @TableField(value="staffID")
    @ApiModelProperty(value="\u5458\u5de5ID")
    private String staffID;
    @TableField(value="pOIdEmpAdmin")
    @ApiModelProperty(value="\u76f4\u7ebf\u7ecf\u7406")
    private String pOIdEmpAdmin;
    @TableField(value="thirdId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9id")
    private String thirdId;
    @TableField(value="thirdDepartmentId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u90e8\u95e8id")
    private String thirdDepartmentId;
    @TableField(value="thirdEmpAdminId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u76f4\u7ebf\u7ecf\u7406id")
    private String thirdEmpAdminId;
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

    public String getUserID() {
        return this.userID;
    }

    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    public Integer getGender() {
        return this.gender;
    }

    public Integer getApprovalStatus() {
        return this.approvalStatus;
    }

    public Integer getInviteForActivation() {
        return this.inviteForActivation;
    }

    public String getMobilePhone() {
        return this.mobilePhone;
    }

    public String getWorkEmail() {
        return this.workEmail;
    }

    public String getBackupMail() {
        return this.backupMail;
    }

    public String getOrderCode() {
        return this.orderCode;
    }

    public String getOIdDepartment() {
        return this.oIdDepartment;
    }

    public Integer getIsHaveProbation() {
        return this.isHaveProbation;
    }

    public String getJobNumber() {
        return this.jobNumber;
    }

    public String getEntryDate() {
        return this.entryDate;
    }

    public Integer getIsCurrentRecord() {
        return this.isCurrentRecord;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public Integer getEmployeeStatus() {
        return this.employeeStatus;
    }

    public String getStaffID() {
        return this.staffID;
    }

    public String getPOIdEmpAdmin() {
        return this.pOIdEmpAdmin;
    }

    public String getThirdId() {
        return this.thirdId;
    }

    public String getThirdDepartmentId() {
        return this.thirdDepartmentId;
    }

    public String getThirdEmpAdminId() {
        return this.thirdEmpAdminId;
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

    public void setUserID(String userID) {
        this.userID = userID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGender(Integer gender) {
        this.gender = gender;
    }

    public void setApprovalStatus(Integer approvalStatus) {
        this.approvalStatus = approvalStatus;
    }

    public void setInviteForActivation(Integer inviteForActivation) {
        this.inviteForActivation = inviteForActivation;
    }

    public void setMobilePhone(String mobilePhone) {
        this.mobilePhone = mobilePhone;
    }

    public void setWorkEmail(String workEmail) {
        this.workEmail = workEmail;
    }

    public void setBackupMail(String backupMail) {
        this.backupMail = backupMail;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public void setOIdDepartment(String oIdDepartment) {
        this.oIdDepartment = oIdDepartment;
    }

    public void setIsHaveProbation(Integer isHaveProbation) {
        this.isHaveProbation = isHaveProbation;
    }

    public void setJobNumber(String jobNumber) {
        this.jobNumber = jobNumber;
    }

    public void setEntryDate(String entryDate) {
        this.entryDate = entryDate;
    }

    public void setIsCurrentRecord(Integer isCurrentRecord) {
        this.isCurrentRecord = isCurrentRecord;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEmployeeStatus(Integer employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

    public void setStaffID(String staffID) {
        this.staffID = staffID;
    }

    public void setPOIdEmpAdmin(String pOIdEmpAdmin) {
        this.pOIdEmpAdmin = pOIdEmpAdmin;
    }

    public void setThirdId(String thirdId) {
        this.thirdId = thirdId;
    }

    public void setThirdDepartmentId(String thirdDepartmentId) {
        this.thirdDepartmentId = thirdDepartmentId;
    }

    public void setThirdEmpAdminId(String thirdEmpAdminId) {
        this.thirdEmpAdminId = thirdEmpAdminId;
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
        if (!(o instanceof BeisenEmployee)) {
            return false;
        }
        BeisenEmployee other = (BeisenEmployee)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$gender = this.getGender();
        Integer other$gender = other.getGender();
        if (this$gender == null ? other$gender != null : !((Object)this$gender).equals(other$gender)) {
            return false;
        }
        Integer this$approvalStatus = this.getApprovalStatus();
        Integer other$approvalStatus = other.getApprovalStatus();
        if (this$approvalStatus == null ? other$approvalStatus != null : !((Object)this$approvalStatus).equals(other$approvalStatus)) {
            return false;
        }
        Integer this$inviteForActivation = this.getInviteForActivation();
        Integer other$inviteForActivation = other.getInviteForActivation();
        if (this$inviteForActivation == null ? other$inviteForActivation != null : !((Object)this$inviteForActivation).equals(other$inviteForActivation)) {
            return false;
        }
        Integer this$isHaveProbation = this.getIsHaveProbation();
        Integer other$isHaveProbation = other.getIsHaveProbation();
        if (this$isHaveProbation == null ? other$isHaveProbation != null : !((Object)this$isHaveProbation).equals(other$isHaveProbation)) {
            return false;
        }
        Integer this$isCurrentRecord = this.getIsCurrentRecord();
        Integer other$isCurrentRecord = other.getIsCurrentRecord();
        if (this$isCurrentRecord == null ? other$isCurrentRecord != null : !((Object)this$isCurrentRecord).equals(other$isCurrentRecord)) {
            return false;
        }
        Integer this$employeeStatus = this.getEmployeeStatus();
        Integer other$employeeStatus = other.getEmployeeStatus();
        if (this$employeeStatus == null ? other$employeeStatus != null : !((Object)this$employeeStatus).equals(other$employeeStatus)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$userID = this.getUserID();
        String other$userID = other.getUserID();
        if (this$userID == null ? other$userID != null : !this$userID.equals(other$userID)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$mobilePhone = this.getMobilePhone();
        String other$mobilePhone = other.getMobilePhone();
        if (this$mobilePhone == null ? other$mobilePhone != null : !this$mobilePhone.equals(other$mobilePhone)) {
            return false;
        }
        String this$workEmail = this.getWorkEmail();
        String other$workEmail = other.getWorkEmail();
        if (this$workEmail == null ? other$workEmail != null : !this$workEmail.equals(other$workEmail)) {
            return false;
        }
        String this$backupMail = this.getBackupMail();
        String other$backupMail = other.getBackupMail();
        if (this$backupMail == null ? other$backupMail != null : !this$backupMail.equals(other$backupMail)) {
            return false;
        }
        String this$orderCode = this.getOrderCode();
        String other$orderCode = other.getOrderCode();
        if (this$orderCode == null ? other$orderCode != null : !this$orderCode.equals(other$orderCode)) {
            return false;
        }
        String this$oIdDepartment = this.getOIdDepartment();
        String other$oIdDepartment = other.getOIdDepartment();
        if (this$oIdDepartment == null ? other$oIdDepartment != null : !this$oIdDepartment.equals(other$oIdDepartment)) {
            return false;
        }
        String this$jobNumber = this.getJobNumber();
        String other$jobNumber = other.getJobNumber();
        if (this$jobNumber == null ? other$jobNumber != null : !this$jobNumber.equals(other$jobNumber)) {
            return false;
        }
        String this$entryDate = this.getEntryDate();
        String other$entryDate = other.getEntryDate();
        if (this$entryDate == null ? other$entryDate != null : !this$entryDate.equals(other$entryDate)) {
            return false;
        }
        String this$startDate = this.getStartDate();
        String other$startDate = other.getStartDate();
        if (this$startDate == null ? other$startDate != null : !this$startDate.equals(other$startDate)) {
            return false;
        }
        String this$staffID = this.getStaffID();
        String other$staffID = other.getStaffID();
        if (this$staffID == null ? other$staffID != null : !this$staffID.equals(other$staffID)) {
            return false;
        }
        String this$pOIdEmpAdmin = this.getPOIdEmpAdmin();
        String other$pOIdEmpAdmin = other.getPOIdEmpAdmin();
        if (this$pOIdEmpAdmin == null ? other$pOIdEmpAdmin != null : !this$pOIdEmpAdmin.equals(other$pOIdEmpAdmin)) {
            return false;
        }
        String this$thirdId = this.getThirdId();
        String other$thirdId = other.getThirdId();
        if (this$thirdId == null ? other$thirdId != null : !this$thirdId.equals(other$thirdId)) {
            return false;
        }
        String this$thirdDepartmentId = this.getThirdDepartmentId();
        String other$thirdDepartmentId = other.getThirdDepartmentId();
        if (this$thirdDepartmentId == null ? other$thirdDepartmentId != null : !this$thirdDepartmentId.equals(other$thirdDepartmentId)) {
            return false;
        }
        String this$thirdEmpAdminId = this.getThirdEmpAdminId();
        String other$thirdEmpAdminId = other.getThirdEmpAdminId();
        if (this$thirdEmpAdminId == null ? other$thirdEmpAdminId != null : !this$thirdEmpAdminId.equals(other$thirdEmpAdminId)) {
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
        return other instanceof BeisenEmployee;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $gender = this.getGender();
        result = result * 59 + ($gender == null ? 43 : ((Object)$gender).hashCode());
        Integer $approvalStatus = this.getApprovalStatus();
        result = result * 59 + ($approvalStatus == null ? 43 : ((Object)$approvalStatus).hashCode());
        Integer $inviteForActivation = this.getInviteForActivation();
        result = result * 59 + ($inviteForActivation == null ? 43 : ((Object)$inviteForActivation).hashCode());
        Integer $isHaveProbation = this.getIsHaveProbation();
        result = result * 59 + ($isHaveProbation == null ? 43 : ((Object)$isHaveProbation).hashCode());
        Integer $isCurrentRecord = this.getIsCurrentRecord();
        result = result * 59 + ($isCurrentRecord == null ? 43 : ((Object)$isCurrentRecord).hashCode());
        Integer $employeeStatus = this.getEmployeeStatus();
        result = result * 59 + ($employeeStatus == null ? 43 : ((Object)$employeeStatus).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $userID = this.getUserID();
        result = result * 59 + ($userID == null ? 43 : $userID.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $mobilePhone = this.getMobilePhone();
        result = result * 59 + ($mobilePhone == null ? 43 : $mobilePhone.hashCode());
        String $workEmail = this.getWorkEmail();
        result = result * 59 + ($workEmail == null ? 43 : $workEmail.hashCode());
        String $backupMail = this.getBackupMail();
        result = result * 59 + ($backupMail == null ? 43 : $backupMail.hashCode());
        String $orderCode = this.getOrderCode();
        result = result * 59 + ($orderCode == null ? 43 : $orderCode.hashCode());
        String $oIdDepartment = this.getOIdDepartment();
        result = result * 59 + ($oIdDepartment == null ? 43 : $oIdDepartment.hashCode());
        String $jobNumber = this.getJobNumber();
        result = result * 59 + ($jobNumber == null ? 43 : $jobNumber.hashCode());
        String $entryDate = this.getEntryDate();
        result = result * 59 + ($entryDate == null ? 43 : $entryDate.hashCode());
        String $startDate = this.getStartDate();
        result = result * 59 + ($startDate == null ? 43 : $startDate.hashCode());
        String $staffID = this.getStaffID();
        result = result * 59 + ($staffID == null ? 43 : $staffID.hashCode());
        String $pOIdEmpAdmin = this.getPOIdEmpAdmin();
        result = result * 59 + ($pOIdEmpAdmin == null ? 43 : $pOIdEmpAdmin.hashCode());
        String $thirdId = this.getThirdId();
        result = result * 59 + ($thirdId == null ? 43 : $thirdId.hashCode());
        String $thirdDepartmentId = this.getThirdDepartmentId();
        result = result * 59 + ($thirdDepartmentId == null ? 43 : $thirdDepartmentId.hashCode());
        String $thirdEmpAdminId = this.getThirdEmpAdminId();
        result = result * 59 + ($thirdEmpAdminId == null ? 43 : $thirdEmpAdminId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "BeisenEmployee(userID=" + this.getUserID() + ", name=" + this.getName() + ", email=" + this.getEmail() + ", gender=" + this.getGender() + ", approvalStatus=" + this.getApprovalStatus() + ", inviteForActivation=" + this.getInviteForActivation() + ", mobilePhone=" + this.getMobilePhone() + ", workEmail=" + this.getWorkEmail() + ", backupMail=" + this.getBackupMail() + ", orderCode=" + this.getOrderCode() + ", oIdDepartment=" + this.getOIdDepartment() + ", isHaveProbation=" + this.getIsHaveProbation() + ", jobNumber=" + this.getJobNumber() + ", entryDate=" + this.getEntryDate() + ", isCurrentRecord=" + this.getIsCurrentRecord() + ", startDate=" + this.getStartDate() + ", employeeStatus=" + this.getEmployeeStatus() + ", staffID=" + this.getStaffID() + ", pOIdEmpAdmin=" + this.getPOIdEmpAdmin() + ", thirdId=" + this.getThirdId() + ", thirdDepartmentId=" + this.getThirdDepartmentId() + ", thirdEmpAdminId=" + this.getThirdEmpAdminId() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

