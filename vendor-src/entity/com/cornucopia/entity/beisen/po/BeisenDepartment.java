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

@ApiModel(value="com-cornucopia-entity-beisen-po-BeisenDepartment")
@TableName(value="t_beisen_department")
public class BeisenDepartment
implements Serializable {
    @TableId(value="oId", type=IdType.INPUT)
    @ApiModelProperty(value="\u7ec4\u7ec7\u5355\u5143id")
    private String oId;
    @TableField(value="name")
    @ApiModelProperty(value="\u540d\u79f0")
    private String name;
    @TableField(value="code")
    @ApiModelProperty(value="\u7f16\u7801")
    private String code;
    @TableField(value="establishDate")
    @ApiModelProperty(value="\u8bbe\u7acb\u65e5\u671f")
    private String establishDate;
    @TableField(value="pOIdOrgAdmin")
    @ApiModelProperty(value="\u884c\u653f\u7ef4\u5ea6\u4e0a\u7ea7")
    private String pOIdOrgAdmin;
    @TableField(value="personInCharge")
    @ApiModelProperty(value="\u90e8\u95e8\u8d1f\u8d23\u4eba")
    private String personInCharge;
    @TableField(value="status", updateStrategy=FieldStrategy.IGNORED)
    @ApiModelProperty(value="\u72b6\u6001")
    private Integer status;
    @TableField(value="stdIsDeleted")
    @ApiModelProperty(value="\u5220\u9664\u72b6\u6001")
    private Boolean stdIsDeleted;
    @TableField(value="thirdId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u90e8\u95e8id")
    private String thirdId;
    @TableField(value="thirdParentId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u7236\u90e8\u95e8id")
    private String thirdParentId;
    @TableField(value="thirdPersonInCharge")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u90e8\u95e8\u8d1f\u8d23\u4ebaid")
    private String thirdPersonInCharge;
    @TableField(value="createTime")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date createTime;
    @TableField(value="updateTime")
    @ApiModelProperty(value="\u66f4\u65b0\u65f6\u95f4")
    private Date updateTime;
    @TableField(value="isDelete")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bc6")
    private Boolean isDelete;
    private static final long serialVersionUID = 1L;

    public String getOId() {
        return this.oId;
    }

    public String getName() {
        return this.name;
    }

    public String getCode() {
        return this.code;
    }

    public String getEstablishDate() {
        return this.establishDate;
    }

    public String getPOIdOrgAdmin() {
        return this.pOIdOrgAdmin;
    }

    public String getPersonInCharge() {
        return this.personInCharge;
    }

    public Integer getStatus() {
        return this.status;
    }

    public Boolean getStdIsDeleted() {
        return this.stdIsDeleted;
    }

    public String getThirdId() {
        return this.thirdId;
    }

    public String getThirdParentId() {
        return this.thirdParentId;
    }

    public String getThirdPersonInCharge() {
        return this.thirdPersonInCharge;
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

    public void setOId(String oId) {
        this.oId = oId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setEstablishDate(String establishDate) {
        this.establishDate = establishDate;
    }

    public void setPOIdOrgAdmin(String pOIdOrgAdmin) {
        this.pOIdOrgAdmin = pOIdOrgAdmin;
    }

    public void setPersonInCharge(String personInCharge) {
        this.personInCharge = personInCharge;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setStdIsDeleted(Boolean stdIsDeleted) {
        this.stdIsDeleted = stdIsDeleted;
    }

    public void setThirdId(String thirdId) {
        this.thirdId = thirdId;
    }

    public void setThirdParentId(String thirdParentId) {
        this.thirdParentId = thirdParentId;
    }

    public void setThirdPersonInCharge(String thirdPersonInCharge) {
        this.thirdPersonInCharge = thirdPersonInCharge;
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
        if (!(o instanceof BeisenDepartment)) {
            return false;
        }
        BeisenDepartment other = (BeisenDepartment)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Boolean this$stdIsDeleted = this.getStdIsDeleted();
        Boolean other$stdIsDeleted = other.getStdIsDeleted();
        if (this$stdIsDeleted == null ? other$stdIsDeleted != null : !((Object)this$stdIsDeleted).equals(other$stdIsDeleted)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$oId = this.getOId();
        String other$oId = other.getOId();
        if (this$oId == null ? other$oId != null : !this$oId.equals(other$oId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$establishDate = this.getEstablishDate();
        String other$establishDate = other.getEstablishDate();
        if (this$establishDate == null ? other$establishDate != null : !this$establishDate.equals(other$establishDate)) {
            return false;
        }
        String this$pOIdOrgAdmin = this.getPOIdOrgAdmin();
        String other$pOIdOrgAdmin = other.getPOIdOrgAdmin();
        if (this$pOIdOrgAdmin == null ? other$pOIdOrgAdmin != null : !this$pOIdOrgAdmin.equals(other$pOIdOrgAdmin)) {
            return false;
        }
        String this$personInCharge = this.getPersonInCharge();
        String other$personInCharge = other.getPersonInCharge();
        if (this$personInCharge == null ? other$personInCharge != null : !this$personInCharge.equals(other$personInCharge)) {
            return false;
        }
        String this$thirdId = this.getThirdId();
        String other$thirdId = other.getThirdId();
        if (this$thirdId == null ? other$thirdId != null : !this$thirdId.equals(other$thirdId)) {
            return false;
        }
        String this$thirdParentId = this.getThirdParentId();
        String other$thirdParentId = other.getThirdParentId();
        if (this$thirdParentId == null ? other$thirdParentId != null : !this$thirdParentId.equals(other$thirdParentId)) {
            return false;
        }
        String this$thirdPersonInCharge = this.getThirdPersonInCharge();
        String other$thirdPersonInCharge = other.getThirdPersonInCharge();
        if (this$thirdPersonInCharge == null ? other$thirdPersonInCharge != null : !this$thirdPersonInCharge.equals(other$thirdPersonInCharge)) {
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
        return other instanceof BeisenDepartment;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Boolean $stdIsDeleted = this.getStdIsDeleted();
        result = result * 59 + ($stdIsDeleted == null ? 43 : ((Object)$stdIsDeleted).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $oId = this.getOId();
        result = result * 59 + ($oId == null ? 43 : $oId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $establishDate = this.getEstablishDate();
        result = result * 59 + ($establishDate == null ? 43 : $establishDate.hashCode());
        String $pOIdOrgAdmin = this.getPOIdOrgAdmin();
        result = result * 59 + ($pOIdOrgAdmin == null ? 43 : $pOIdOrgAdmin.hashCode());
        String $personInCharge = this.getPersonInCharge();
        result = result * 59 + ($personInCharge == null ? 43 : $personInCharge.hashCode());
        String $thirdId = this.getThirdId();
        result = result * 59 + ($thirdId == null ? 43 : $thirdId.hashCode());
        String $thirdParentId = this.getThirdParentId();
        result = result * 59 + ($thirdParentId == null ? 43 : $thirdParentId.hashCode());
        String $thirdPersonInCharge = this.getThirdPersonInCharge();
        result = result * 59 + ($thirdPersonInCharge == null ? 43 : $thirdPersonInCharge.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "BeisenDepartment(oId=" + this.getOId() + ", name=" + this.getName() + ", code=" + this.getCode() + ", establishDate=" + this.getEstablishDate() + ", pOIdOrgAdmin=" + this.getPOIdOrgAdmin() + ", personInCharge=" + this.getPersonInCharge() + ", status=" + this.getStatus() + ", stdIsDeleted=" + this.getStdIsDeleted() + ", thirdId=" + this.getThirdId() + ", thirdParentId=" + this.getThirdParentId() + ", thirdPersonInCharge=" + this.getThirdPersonInCharge() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

