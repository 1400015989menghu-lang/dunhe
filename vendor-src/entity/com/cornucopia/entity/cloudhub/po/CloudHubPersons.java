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
package com.cornucopia.entity.cloudhub.po;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-cloudhub-po-CloudHubPersons")
@TableName(value="t_cloud_hub_persons")
public class CloudHubPersons
implements Serializable {
    @TableId(value="openId", type=IdType.INPUT)
    @ApiModelProperty(value="\u5458\u5de5id")
    private String openId;
    @TableField(value="name")
    @ApiModelProperty(value="\u5458\u5de5\u540d\u79f0")
    private String name;
    @TableField(value="phone")
    @ApiModelProperty(value="\u624b\u673a\u53f7")
    private String phone;
    @TableField(value="email")
    @ApiModelProperty(value="\u90ae\u7bb1")
    private String email;
    @TableField(value="gender")
    @ApiModelProperty(value="\u6027\u522b,0: \u4e0d\u786e\u5b9a; 1: \u7537; 2: \u5973")
    private String gender;
    @TableField(value="jobNo")
    @ApiModelProperty(value="\u804c\u4f4d\u7f16\u7801")
    private String jobNo;
    @TableField(value="jobTitle")
    @ApiModelProperty(value="\u804c\u79f0")
    private String jobTitle;
    @TableField(value="jobLevel")
    @ApiModelProperty(value="\u804c\u4f4d\u7ea7\u522b")
    private String jobLevel;
    @TableField(value="globalId")
    @ApiModelProperty(value="\u5168\u5c40id")
    private String globalId;
    @TableField(value="isAdmin")
    @ApiModelProperty(value="\u662f\u5426\u662f\u7ba1\u7406\u5458")
    private String isAdmin;
    @TableField(value="department")
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String department;
    @TableField(value="orgId")
    @ApiModelProperty(value="\u90e8\u95e8id")
    private String orgId;
    @TableField(value="weights")
    @ApiModelProperty(value="\u6743\u91cd")
    private String weights;
    @TableField(value="status", updateStrategy=FieldStrategy.IGNORED)
    @ApiModelProperty(value="\u72b6\u6001 0: \u6ce8\u9500\uff0c1: \u6b63\u5e38\uff0c2: \u7981\u7528")
    private String status;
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

    public String getOpenId() {
        return this.openId;
    }

    public String getName() {
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getEmail() {
        return this.email;
    }

    public String getGender() {
        return this.gender;
    }

    public String getJobNo() {
        return this.jobNo;
    }

    public String getJobTitle() {
        return this.jobTitle;
    }

    public String getJobLevel() {
        return this.jobLevel;
    }

    public String getGlobalId() {
        return this.globalId;
    }

    public String getIsAdmin() {
        return this.isAdmin;
    }

    public String getDepartment() {
        return this.department;
    }

    public String getOrgId() {
        return this.orgId;
    }

    public String getWeights() {
        return this.weights;
    }

    public String getStatus() {
        return this.status;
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

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setJobNo(String jobNo) {
        this.jobNo = jobNo;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setJobLevel(String jobLevel) {
        this.jobLevel = jobLevel;
    }

    public void setGlobalId(String globalId) {
        this.globalId = globalId;
    }

    public void setIsAdmin(String isAdmin) {
        this.isAdmin = isAdmin;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public void setWeights(String weights) {
        this.weights = weights;
    }

    public void setStatus(String status) {
        this.status = status;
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
        if (!(o instanceof CloudHubPersons)) {
            return false;
        }
        CloudHubPersons other = (CloudHubPersons)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$openId = this.getOpenId();
        String other$openId = other.getOpenId();
        if (this$openId == null ? other$openId != null : !this$openId.equals(other$openId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$phone = this.getPhone();
        String other$phone = other.getPhone();
        if (this$phone == null ? other$phone != null : !this$phone.equals(other$phone)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$gender = this.getGender();
        String other$gender = other.getGender();
        if (this$gender == null ? other$gender != null : !this$gender.equals(other$gender)) {
            return false;
        }
        String this$jobNo = this.getJobNo();
        String other$jobNo = other.getJobNo();
        if (this$jobNo == null ? other$jobNo != null : !this$jobNo.equals(other$jobNo)) {
            return false;
        }
        String this$jobTitle = this.getJobTitle();
        String other$jobTitle = other.getJobTitle();
        if (this$jobTitle == null ? other$jobTitle != null : !this$jobTitle.equals(other$jobTitle)) {
            return false;
        }
        String this$jobLevel = this.getJobLevel();
        String other$jobLevel = other.getJobLevel();
        if (this$jobLevel == null ? other$jobLevel != null : !this$jobLevel.equals(other$jobLevel)) {
            return false;
        }
        String this$globalId = this.getGlobalId();
        String other$globalId = other.getGlobalId();
        if (this$globalId == null ? other$globalId != null : !this$globalId.equals(other$globalId)) {
            return false;
        }
        String this$isAdmin = this.getIsAdmin();
        String other$isAdmin = other.getIsAdmin();
        if (this$isAdmin == null ? other$isAdmin != null : !this$isAdmin.equals(other$isAdmin)) {
            return false;
        }
        String this$department = this.getDepartment();
        String other$department = other.getDepartment();
        if (this$department == null ? other$department != null : !this$department.equals(other$department)) {
            return false;
        }
        String this$orgId = this.getOrgId();
        String other$orgId = other.getOrgId();
        if (this$orgId == null ? other$orgId != null : !this$orgId.equals(other$orgId)) {
            return false;
        }
        String this$weights = this.getWeights();
        String other$weights = other.getWeights();
        if (this$weights == null ? other$weights != null : !this$weights.equals(other$weights)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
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
        return other instanceof CloudHubPersons;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $openId = this.getOpenId();
        result = result * 59 + ($openId == null ? 43 : $openId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $phone = this.getPhone();
        result = result * 59 + ($phone == null ? 43 : $phone.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $gender = this.getGender();
        result = result * 59 + ($gender == null ? 43 : $gender.hashCode());
        String $jobNo = this.getJobNo();
        result = result * 59 + ($jobNo == null ? 43 : $jobNo.hashCode());
        String $jobTitle = this.getJobTitle();
        result = result * 59 + ($jobTitle == null ? 43 : $jobTitle.hashCode());
        String $jobLevel = this.getJobLevel();
        result = result * 59 + ($jobLevel == null ? 43 : $jobLevel.hashCode());
        String $globalId = this.getGlobalId();
        result = result * 59 + ($globalId == null ? 43 : $globalId.hashCode());
        String $isAdmin = this.getIsAdmin();
        result = result * 59 + ($isAdmin == null ? 43 : $isAdmin.hashCode());
        String $department = this.getDepartment();
        result = result * 59 + ($department == null ? 43 : $department.hashCode());
        String $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : $orgId.hashCode());
        String $weights = this.getWeights();
        result = result * 59 + ($weights == null ? 43 : $weights.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "CloudHubPersons(openId=" + this.getOpenId() + ", name=" + this.getName() + ", phone=" + this.getPhone() + ", email=" + this.getEmail() + ", gender=" + this.getGender() + ", jobNo=" + this.getJobNo() + ", jobTitle=" + this.getJobTitle() + ", jobLevel=" + this.getJobLevel() + ", globalId=" + this.getGlobalId() + ", isAdmin=" + this.getIsAdmin() + ", department=" + this.getDepartment() + ", orgId=" + this.getOrgId() + ", weights=" + this.getWeights() + ", status=" + this.getStatus() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

