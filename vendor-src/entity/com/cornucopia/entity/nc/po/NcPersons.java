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
package com.cornucopia.entity.nc.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-nc-po-NcPersons")
@TableName(value="t_nc_persons")
public class NcPersons
implements Serializable {
    @TableId(value="psnCode", type=IdType.INPUT)
    @ApiModelProperty(value="")
    private String psnCode;
    @TableField(value="orgCode")
    @ApiModelProperty(value="")
    private String orgCode;
    @TableField(value="deptCode")
    @ApiModelProperty(value="")
    private String deptCode;
    @TableField(value="psnName")
    @ApiModelProperty(value="")
    private String psnName;
    @TableField(value="mobile")
    @ApiModelProperty(value="")
    private String mobile;
    @TableField(value="gender")
    @ApiModelProperty(value="")
    private String gender;
    @TableField(value="status")
    @ApiModelProperty(value="")
    private String status;
    @TableField(value="email")
    @ApiModelProperty(value="")
    private String email;
    @TableField(value="businessLine")
    @ApiModelProperty(value="\u4e1a\u52a1\u7ebf")
    private String businessLine;
    @TableField(value="belonging")
    @ApiModelProperty(value="\u6240\u5c5e\u9879\u76ee")
    private String belonging;
    @TableField(value="agency")
    @ApiModelProperty(value="\u4ee3\u53d1\u673a\u6784")
    private String agency;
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

    public String getPsnCode() {
        return this.psnCode;
    }

    public String getOrgCode() {
        return this.orgCode;
    }

    public String getDeptCode() {
        return this.deptCode;
    }

    public String getPsnName() {
        return this.psnName;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getGender() {
        return this.gender;
    }

    public String getStatus() {
        return this.status;
    }

    public String getEmail() {
        return this.email;
    }

    public String getBusinessLine() {
        return this.businessLine;
    }

    public String getBelonging() {
        return this.belonging;
    }

    public String getAgency() {
        return this.agency;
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

    public void setPsnCode(String psnCode) {
        this.psnCode = psnCode;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public void setPsnName(String psnName) {
        this.psnName = psnName;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBusinessLine(String businessLine) {
        this.businessLine = businessLine;
    }

    public void setBelonging(String belonging) {
        this.belonging = belonging;
    }

    public void setAgency(String agency) {
        this.agency = agency;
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
        if (!(o instanceof NcPersons)) {
            return false;
        }
        NcPersons other = (NcPersons)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$psnCode = this.getPsnCode();
        String other$psnCode = other.getPsnCode();
        if (this$psnCode == null ? other$psnCode != null : !this$psnCode.equals(other$psnCode)) {
            return false;
        }
        String this$orgCode = this.getOrgCode();
        String other$orgCode = other.getOrgCode();
        if (this$orgCode == null ? other$orgCode != null : !this$orgCode.equals(other$orgCode)) {
            return false;
        }
        String this$deptCode = this.getDeptCode();
        String other$deptCode = other.getDeptCode();
        if (this$deptCode == null ? other$deptCode != null : !this$deptCode.equals(other$deptCode)) {
            return false;
        }
        String this$psnName = this.getPsnName();
        String other$psnName = other.getPsnName();
        if (this$psnName == null ? other$psnName != null : !this$psnName.equals(other$psnName)) {
            return false;
        }
        String this$mobile = this.getMobile();
        String other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) {
            return false;
        }
        String this$gender = this.getGender();
        String other$gender = other.getGender();
        if (this$gender == null ? other$gender != null : !this$gender.equals(other$gender)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$businessLine = this.getBusinessLine();
        String other$businessLine = other.getBusinessLine();
        if (this$businessLine == null ? other$businessLine != null : !this$businessLine.equals(other$businessLine)) {
            return false;
        }
        String this$belonging = this.getBelonging();
        String other$belonging = other.getBelonging();
        if (this$belonging == null ? other$belonging != null : !this$belonging.equals(other$belonging)) {
            return false;
        }
        String this$agency = this.getAgency();
        String other$agency = other.getAgency();
        if (this$agency == null ? other$agency != null : !this$agency.equals(other$agency)) {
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
        return other instanceof NcPersons;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $psnCode = this.getPsnCode();
        result = result * 59 + ($psnCode == null ? 43 : $psnCode.hashCode());
        String $orgCode = this.getOrgCode();
        result = result * 59 + ($orgCode == null ? 43 : $orgCode.hashCode());
        String $deptCode = this.getDeptCode();
        result = result * 59 + ($deptCode == null ? 43 : $deptCode.hashCode());
        String $psnName = this.getPsnName();
        result = result * 59 + ($psnName == null ? 43 : $psnName.hashCode());
        String $mobile = this.getMobile();
        result = result * 59 + ($mobile == null ? 43 : $mobile.hashCode());
        String $gender = this.getGender();
        result = result * 59 + ($gender == null ? 43 : $gender.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $businessLine = this.getBusinessLine();
        result = result * 59 + ($businessLine == null ? 43 : $businessLine.hashCode());
        String $belonging = this.getBelonging();
        result = result * 59 + ($belonging == null ? 43 : $belonging.hashCode());
        String $agency = this.getAgency();
        result = result * 59 + ($agency == null ? 43 : $agency.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "NcPersons(psnCode=" + this.getPsnCode() + ", orgCode=" + this.getOrgCode() + ", deptCode=" + this.getDeptCode() + ", psnName=" + this.getPsnName() + ", mobile=" + this.getMobile() + ", gender=" + this.getGender() + ", status=" + this.getStatus() + ", email=" + this.getEmail() + ", businessLine=" + this.getBusinessLine() + ", belonging=" + this.getBelonging() + ", agency=" + this.getAgency() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

