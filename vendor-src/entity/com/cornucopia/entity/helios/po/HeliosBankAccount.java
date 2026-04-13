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

@ApiModel(value="com-cornucopia-entity-helios-po-HeliosBankAccount")
@TableName(value="t_helios_bank_account")
public class HeliosBankAccount
implements Serializable {
    @TableId(value="id", type=IdType.INPUT)
    @ApiModelProperty(value="\u4e3b\u952e")
    private String id;
    @TableField(value="bankAccountNo")
    @ApiModelProperty(value="\u94f6\u884c\u8d26\u53f7")
    private String bankAccountNo;
    @TableField(value="employeeID")
    @ApiModelProperty(value="\u5458\u5de5id")
    private String employeeID;
    @TableField(value="bankAccountName")
    @ApiModelProperty(value="\u94f6\u884c\u540d\u79f0")
    private String bankAccountName;
    @TableField(value="branchName")
    @ApiModelProperty(value="\u5f00\u6237\u884c\u540d\u79f0")
    private String branchName;
    @TableField(value="enable")
    @ApiModelProperty(value="\u662f\u5426\u6709\u6548")
    private Boolean enable;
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

    public String getId() {
        return this.id;
    }

    public String getBankAccountNo() {
        return this.bankAccountNo;
    }

    public String getEmployeeID() {
        return this.employeeID;
    }

    public String getBankAccountName() {
        return this.bankAccountName;
    }

    public String getBranchName() {
        return this.branchName;
    }

    public Boolean getEnable() {
        return this.enable;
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

    public void setId(String id) {
        this.id = id;
    }

    public void setBankAccountNo(String bankAccountNo) {
        this.bankAccountNo = bankAccountNo;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public void setBankAccountName(String bankAccountName) {
        this.bankAccountName = bankAccountName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public void setEnable(Boolean enable) {
        this.enable = enable;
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
        if (!(o instanceof HeliosBankAccount)) {
            return false;
        }
        HeliosBankAccount other = (HeliosBankAccount)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$enable = this.getEnable();
        Boolean other$enable = other.getEnable();
        if (this$enable == null ? other$enable != null : !((Object)this$enable).equals(other$enable)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        String this$bankAccountNo = this.getBankAccountNo();
        String other$bankAccountNo = other.getBankAccountNo();
        if (this$bankAccountNo == null ? other$bankAccountNo != null : !this$bankAccountNo.equals(other$bankAccountNo)) {
            return false;
        }
        String this$employeeID = this.getEmployeeID();
        String other$employeeID = other.getEmployeeID();
        if (this$employeeID == null ? other$employeeID != null : !this$employeeID.equals(other$employeeID)) {
            return false;
        }
        String this$bankAccountName = this.getBankAccountName();
        String other$bankAccountName = other.getBankAccountName();
        if (this$bankAccountName == null ? other$bankAccountName != null : !this$bankAccountName.equals(other$bankAccountName)) {
            return false;
        }
        String this$branchName = this.getBranchName();
        String other$branchName = other.getBranchName();
        if (this$branchName == null ? other$branchName != null : !this$branchName.equals(other$branchName)) {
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
        return other instanceof HeliosBankAccount;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $enable = this.getEnable();
        result = result * 59 + ($enable == null ? 43 : ((Object)$enable).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $bankAccountNo = this.getBankAccountNo();
        result = result * 59 + ($bankAccountNo == null ? 43 : $bankAccountNo.hashCode());
        String $employeeID = this.getEmployeeID();
        result = result * 59 + ($employeeID == null ? 43 : $employeeID.hashCode());
        String $bankAccountName = this.getBankAccountName();
        result = result * 59 + ($bankAccountName == null ? 43 : $bankAccountName.hashCode());
        String $branchName = this.getBranchName();
        result = result * 59 + ($branchName == null ? 43 : $branchName.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "HeliosBankAccount(id=" + this.getId() + ", bankAccountNo=" + this.getBankAccountNo() + ", employeeID=" + this.getEmployeeID() + ", bankAccountName=" + this.getBankAccountName() + ", branchName=" + this.getBranchName() + ", enable=" + this.getEnable() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

