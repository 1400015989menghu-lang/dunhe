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

@ApiModel(value="com-cornucopia-entity-helios-po-HeliosEmployee")
@TableName(value="t_helios_employee")
public class HeliosEmployee
implements Serializable {
    @TableId(value="userOID", type=IdType.INPUT)
    @ApiModelProperty(value="\u4e3b\u952e\uff1a\u4eba\u5458OID")
    private String userOID;
    @TableField(value="mobile")
    @ApiModelProperty(value="\u624b\u673a\u53f7")
    private String mobile;
    @TableField(value="fullName")
    @ApiModelProperty(value="\u5168\u540d")
    private String fullName;
    @TableField(value="employeeID")
    @ApiModelProperty(value="\u5458\u5de5\u5de5\u53f7")
    private String employeeID;
    @TableField(value="email")
    @ApiModelProperty(value="\u90ae\u7bb1")
    private String email;
    @TableField(value="status")
    @ApiModelProperty(value="1001--\u6b63\u5e38;1002--\u5f85\u79bb\u804c;1003--\u79bb\u804c")
    private Integer status;
    @TableField(value="title")
    @ApiModelProperty(value="\u804c\u4f4d")
    private String title;
    @TableField(value="departmentOID")
    @ApiModelProperty(value="\u90e8\u95e8OID")
    private String departmentOID;
    @TableField(value="departmentName")
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String departmentName;
    @TableField(value="departmentPath")
    @ApiModelProperty(value="\u90e8\u95e8\u8def\u5f84")
    private String departmentPath;
    @TableField(value="custDeptNumber")
    @ApiModelProperty(value="\u90e8\u95e8\u7f16\u7801")
    private String custDeptNumber;
    @TableField(value="companyOID")
    @ApiModelProperty(value="\u516c\u53f8OID")
    private String companyOID;
    @TableField(value="companyName")
    @ApiModelProperty(value="\u516c\u53f8\u540d\u79f0")
    private String companyName;
    @TableField(value="gender")
    @ApiModelProperty(value="\u6027\u522b\uff0c\u4f20[\u6027\u522b]\uff0c0--\u7537;1--\u5973;2--\u672a\u77e5")
    private Integer gender;
    @TableField(value="genderCode")
    @ApiModelProperty(value="\u6027\u522b\u7f16\u7801\uff0c\u4f20[\u6027\u522b]\uff0c0--\u7537;1--\u5973;2--\u672a\u77e5")
    private String genderCode;
    @TableField(value="entryTime")
    @ApiModelProperty(value="\u5165\u804c\u65f6\u95f4")
    private String entryTime;
    @TableField(value="employeeType")
    @ApiModelProperty(value="\u4eba\u5458\u7c7b\u578b")
    private String employeeType;
    @TableField(value="employeeTypeCode")
    @ApiModelProperty(value="\u4eba\u5458\u7c7b\u578b\u7f16\u7801")
    private String employeeTypeCode;
    @TableField(value="duty")
    @ApiModelProperty(value="\u804c\u52a1")
    private String duty;
    @TableField(value="dutyCode")
    @ApiModelProperty(value="\u804c\u52a1\u7f16\u7801")
    private String dutyCode;
    @TableField(value="`rank`")
    @ApiModelProperty(value="\u7ea7\u522b")
    private String rank;
    @TableField(value="rankCode")
    @ApiModelProperty(value="\u7ea7\u522b\u7f16\u7801")
    private String rankCode;
    @TableField(value="directManager")
    @ApiModelProperty(value="")
    private String directManager;
    @TableField(value="directManagerName")
    @ApiModelProperty(value="")
    private String directManagerName;
    @TableField(value="activated")
    @ApiModelProperty(value="\u662f\u5426\u6fc0\u6d3b")
    private Boolean activated;
    @TableField(value="thirdEmployeeId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u5458\u5de5id")
    private String thirdEmployeeId;
    @TableField(value="thirdDepartmentId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u90e8\u95e8id")
    private String thirdDepartmentId;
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

    public String getUserOID() {
        return this.userOID;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getEmployeeID() {
        return this.employeeID;
    }

    public String getEmail() {
        return this.email;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getTitle() {
        return this.title;
    }

    public String getDepartmentOID() {
        return this.departmentOID;
    }

    public String getDepartmentName() {
        return this.departmentName;
    }

    public String getDepartmentPath() {
        return this.departmentPath;
    }

    public String getCustDeptNumber() {
        return this.custDeptNumber;
    }

    public String getCompanyOID() {
        return this.companyOID;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public Integer getGender() {
        return this.gender;
    }

    public String getGenderCode() {
        return this.genderCode;
    }

    public String getEntryTime() {
        return this.entryTime;
    }

    public String getEmployeeType() {
        return this.employeeType;
    }

    public String getEmployeeTypeCode() {
        return this.employeeTypeCode;
    }

    public String getDuty() {
        return this.duty;
    }

    public String getDutyCode() {
        return this.dutyCode;
    }

    public String getRank() {
        return this.rank;
    }

    public String getRankCode() {
        return this.rankCode;
    }

    public String getDirectManager() {
        return this.directManager;
    }

    public String getDirectManagerName() {
        return this.directManagerName;
    }

    public Boolean getActivated() {
        return this.activated;
    }

    public String getThirdEmployeeId() {
        return this.thirdEmployeeId;
    }

    public String getThirdDepartmentId() {
        return this.thirdDepartmentId;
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

    public void setUserOID(String userOID) {
        this.userOID = userOID;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDepartmentOID(String departmentOID) {
        this.departmentOID = departmentOID;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setDepartmentPath(String departmentPath) {
        this.departmentPath = departmentPath;
    }

    public void setCustDeptNumber(String custDeptNumber) {
        this.custDeptNumber = custDeptNumber;
    }

    public void setCompanyOID(String companyOID) {
        this.companyOID = companyOID;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setGender(Integer gender) {
        this.gender = gender;
    }

    public void setGenderCode(String genderCode) {
        this.genderCode = genderCode;
    }

    public void setEntryTime(String entryTime) {
        this.entryTime = entryTime;
    }

    public void setEmployeeType(String employeeType) {
        this.employeeType = employeeType;
    }

    public void setEmployeeTypeCode(String employeeTypeCode) {
        this.employeeTypeCode = employeeTypeCode;
    }

    public void setDuty(String duty) {
        this.duty = duty;
    }

    public void setDutyCode(String dutyCode) {
        this.dutyCode = dutyCode;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public void setRankCode(String rankCode) {
        this.rankCode = rankCode;
    }

    public void setDirectManager(String directManager) {
        this.directManager = directManager;
    }

    public void setDirectManagerName(String directManagerName) {
        this.directManagerName = directManagerName;
    }

    public void setActivated(Boolean activated) {
        this.activated = activated;
    }

    public void setThirdEmployeeId(String thirdEmployeeId) {
        this.thirdEmployeeId = thirdEmployeeId;
    }

    public void setThirdDepartmentId(String thirdDepartmentId) {
        this.thirdDepartmentId = thirdDepartmentId;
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
        if (!(o instanceof HeliosEmployee)) {
            return false;
        }
        HeliosEmployee other = (HeliosEmployee)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Integer this$gender = this.getGender();
        Integer other$gender = other.getGender();
        if (this$gender == null ? other$gender != null : !((Object)this$gender).equals(other$gender)) {
            return false;
        }
        Boolean this$activated = this.getActivated();
        Boolean other$activated = other.getActivated();
        if (this$activated == null ? other$activated != null : !((Object)this$activated).equals(other$activated)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$userOID = this.getUserOID();
        String other$userOID = other.getUserOID();
        if (this$userOID == null ? other$userOID != null : !this$userOID.equals(other$userOID)) {
            return false;
        }
        String this$mobile = this.getMobile();
        String other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) {
            return false;
        }
        String this$fullName = this.getFullName();
        String other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) {
            return false;
        }
        String this$employeeID = this.getEmployeeID();
        String other$employeeID = other.getEmployeeID();
        if (this$employeeID == null ? other$employeeID != null : !this$employeeID.equals(other$employeeID)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        String this$departmentOID = this.getDepartmentOID();
        String other$departmentOID = other.getDepartmentOID();
        if (this$departmentOID == null ? other$departmentOID != null : !this$departmentOID.equals(other$departmentOID)) {
            return false;
        }
        String this$departmentName = this.getDepartmentName();
        String other$departmentName = other.getDepartmentName();
        if (this$departmentName == null ? other$departmentName != null : !this$departmentName.equals(other$departmentName)) {
            return false;
        }
        String this$departmentPath = this.getDepartmentPath();
        String other$departmentPath = other.getDepartmentPath();
        if (this$departmentPath == null ? other$departmentPath != null : !this$departmentPath.equals(other$departmentPath)) {
            return false;
        }
        String this$custDeptNumber = this.getCustDeptNumber();
        String other$custDeptNumber = other.getCustDeptNumber();
        if (this$custDeptNumber == null ? other$custDeptNumber != null : !this$custDeptNumber.equals(other$custDeptNumber)) {
            return false;
        }
        String this$companyOID = this.getCompanyOID();
        String other$companyOID = other.getCompanyOID();
        if (this$companyOID == null ? other$companyOID != null : !this$companyOID.equals(other$companyOID)) {
            return false;
        }
        String this$companyName = this.getCompanyName();
        String other$companyName = other.getCompanyName();
        if (this$companyName == null ? other$companyName != null : !this$companyName.equals(other$companyName)) {
            return false;
        }
        String this$genderCode = this.getGenderCode();
        String other$genderCode = other.getGenderCode();
        if (this$genderCode == null ? other$genderCode != null : !this$genderCode.equals(other$genderCode)) {
            return false;
        }
        String this$entryTime = this.getEntryTime();
        String other$entryTime = other.getEntryTime();
        if (this$entryTime == null ? other$entryTime != null : !this$entryTime.equals(other$entryTime)) {
            return false;
        }
        String this$employeeType = this.getEmployeeType();
        String other$employeeType = other.getEmployeeType();
        if (this$employeeType == null ? other$employeeType != null : !this$employeeType.equals(other$employeeType)) {
            return false;
        }
        String this$employeeTypeCode = this.getEmployeeTypeCode();
        String other$employeeTypeCode = other.getEmployeeTypeCode();
        if (this$employeeTypeCode == null ? other$employeeTypeCode != null : !this$employeeTypeCode.equals(other$employeeTypeCode)) {
            return false;
        }
        String this$duty = this.getDuty();
        String other$duty = other.getDuty();
        if (this$duty == null ? other$duty != null : !this$duty.equals(other$duty)) {
            return false;
        }
        String this$dutyCode = this.getDutyCode();
        String other$dutyCode = other.getDutyCode();
        if (this$dutyCode == null ? other$dutyCode != null : !this$dutyCode.equals(other$dutyCode)) {
            return false;
        }
        String this$rank = this.getRank();
        String other$rank = other.getRank();
        if (this$rank == null ? other$rank != null : !this$rank.equals(other$rank)) {
            return false;
        }
        String this$rankCode = this.getRankCode();
        String other$rankCode = other.getRankCode();
        if (this$rankCode == null ? other$rankCode != null : !this$rankCode.equals(other$rankCode)) {
            return false;
        }
        String this$directManager = this.getDirectManager();
        String other$directManager = other.getDirectManager();
        if (this$directManager == null ? other$directManager != null : !this$directManager.equals(other$directManager)) {
            return false;
        }
        String this$directManagerName = this.getDirectManagerName();
        String other$directManagerName = other.getDirectManagerName();
        if (this$directManagerName == null ? other$directManagerName != null : !this$directManagerName.equals(other$directManagerName)) {
            return false;
        }
        String this$thirdEmployeeId = this.getThirdEmployeeId();
        String other$thirdEmployeeId = other.getThirdEmployeeId();
        if (this$thirdEmployeeId == null ? other$thirdEmployeeId != null : !this$thirdEmployeeId.equals(other$thirdEmployeeId)) {
            return false;
        }
        String this$thirdDepartmentId = this.getThirdDepartmentId();
        String other$thirdDepartmentId = other.getThirdDepartmentId();
        if (this$thirdDepartmentId == null ? other$thirdDepartmentId != null : !this$thirdDepartmentId.equals(other$thirdDepartmentId)) {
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
        return other instanceof HeliosEmployee;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Integer $gender = this.getGender();
        result = result * 59 + ($gender == null ? 43 : ((Object)$gender).hashCode());
        Boolean $activated = this.getActivated();
        result = result * 59 + ($activated == null ? 43 : ((Object)$activated).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $userOID = this.getUserOID();
        result = result * 59 + ($userOID == null ? 43 : $userOID.hashCode());
        String $mobile = this.getMobile();
        result = result * 59 + ($mobile == null ? 43 : $mobile.hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $employeeID = this.getEmployeeID();
        result = result * 59 + ($employeeID == null ? 43 : $employeeID.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        String $departmentOID = this.getDepartmentOID();
        result = result * 59 + ($departmentOID == null ? 43 : $departmentOID.hashCode());
        String $departmentName = this.getDepartmentName();
        result = result * 59 + ($departmentName == null ? 43 : $departmentName.hashCode());
        String $departmentPath = this.getDepartmentPath();
        result = result * 59 + ($departmentPath == null ? 43 : $departmentPath.hashCode());
        String $custDeptNumber = this.getCustDeptNumber();
        result = result * 59 + ($custDeptNumber == null ? 43 : $custDeptNumber.hashCode());
        String $companyOID = this.getCompanyOID();
        result = result * 59 + ($companyOID == null ? 43 : $companyOID.hashCode());
        String $companyName = this.getCompanyName();
        result = result * 59 + ($companyName == null ? 43 : $companyName.hashCode());
        String $genderCode = this.getGenderCode();
        result = result * 59 + ($genderCode == null ? 43 : $genderCode.hashCode());
        String $entryTime = this.getEntryTime();
        result = result * 59 + ($entryTime == null ? 43 : $entryTime.hashCode());
        String $employeeType = this.getEmployeeType();
        result = result * 59 + ($employeeType == null ? 43 : $employeeType.hashCode());
        String $employeeTypeCode = this.getEmployeeTypeCode();
        result = result * 59 + ($employeeTypeCode == null ? 43 : $employeeTypeCode.hashCode());
        String $duty = this.getDuty();
        result = result * 59 + ($duty == null ? 43 : $duty.hashCode());
        String $dutyCode = this.getDutyCode();
        result = result * 59 + ($dutyCode == null ? 43 : $dutyCode.hashCode());
        String $rank = this.getRank();
        result = result * 59 + ($rank == null ? 43 : $rank.hashCode());
        String $rankCode = this.getRankCode();
        result = result * 59 + ($rankCode == null ? 43 : $rankCode.hashCode());
        String $directManager = this.getDirectManager();
        result = result * 59 + ($directManager == null ? 43 : $directManager.hashCode());
        String $directManagerName = this.getDirectManagerName();
        result = result * 59 + ($directManagerName == null ? 43 : $directManagerName.hashCode());
        String $thirdEmployeeId = this.getThirdEmployeeId();
        result = result * 59 + ($thirdEmployeeId == null ? 43 : $thirdEmployeeId.hashCode());
        String $thirdDepartmentId = this.getThirdDepartmentId();
        result = result * 59 + ($thirdDepartmentId == null ? 43 : $thirdDepartmentId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "HeliosEmployee(userOID=" + this.getUserOID() + ", mobile=" + this.getMobile() + ", fullName=" + this.getFullName() + ", employeeID=" + this.getEmployeeID() + ", email=" + this.getEmail() + ", status=" + this.getStatus() + ", title=" + this.getTitle() + ", departmentOID=" + this.getDepartmentOID() + ", departmentName=" + this.getDepartmentName() + ", departmentPath=" + this.getDepartmentPath() + ", custDeptNumber=" + this.getCustDeptNumber() + ", companyOID=" + this.getCompanyOID() + ", companyName=" + this.getCompanyName() + ", gender=" + this.getGender() + ", genderCode=" + this.getGenderCode() + ", entryTime=" + this.getEntryTime() + ", employeeType=" + this.getEmployeeType() + ", employeeTypeCode=" + this.getEmployeeTypeCode() + ", duty=" + this.getDuty() + ", dutyCode=" + this.getDutyCode() + ", rank=" + this.getRank() + ", rankCode=" + this.getRankCode() + ", directManager=" + this.getDirectManager() + ", directManagerName=" + this.getDirectManagerName() + ", activated=" + this.getActivated() + ", thirdEmployeeId=" + this.getThirdEmployeeId() + ", thirdDepartmentId=" + this.getThirdDepartmentId() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

