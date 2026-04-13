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

@ApiModel(value="com-cornucopia-entity-helios-po-HeliosCertificateCard")
@TableName(value="t_helios_certificate_card")
public class HeliosCertificateCard
implements Serializable {
    @TableId(value="id", type=IdType.INPUT)
    @ApiModelProperty(value="\u4e3b\u952e")
    private String id;
    @TableField(value="cardNo")
    @ApiModelProperty(value="\u8bc1\u4ef6\u53f7")
    private String cardNo;
    @TableField(value="employeeID")
    @ApiModelProperty(value="\u5458\u5de5id")
    private String employeeID;
    @TableField(value="cardType")
    @ApiModelProperty(value="\u8bc1\u7167\u7c7b\u578b")
    private String cardType;
    @TableField(value="enable")
    @ApiModelProperty(value="\u662f\u5426\u542f\u7528")
    private Boolean enable;
    @TableField(value="firstName")
    @ApiModelProperty(value="\u59d3\u540d")
    private String firstName;
    @TableField(value="lastName")
    @ApiModelProperty(value="\u59d3\u540d")
    private String lastName;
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

    public String getCardNo() {
        return this.cardNo;
    }

    public String getEmployeeID() {
        return this.employeeID;
    }

    public String getCardType() {
        return this.cardType;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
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

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public void setEnable(Boolean enable) {
        this.enable = enable;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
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
        if (!(o instanceof HeliosCertificateCard)) {
            return false;
        }
        HeliosCertificateCard other = (HeliosCertificateCard)o;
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
        String this$cardNo = this.getCardNo();
        String other$cardNo = other.getCardNo();
        if (this$cardNo == null ? other$cardNo != null : !this$cardNo.equals(other$cardNo)) {
            return false;
        }
        String this$employeeID = this.getEmployeeID();
        String other$employeeID = other.getEmployeeID();
        if (this$employeeID == null ? other$employeeID != null : !this$employeeID.equals(other$employeeID)) {
            return false;
        }
        String this$cardType = this.getCardType();
        String other$cardType = other.getCardType();
        if (this$cardType == null ? other$cardType != null : !this$cardType.equals(other$cardType)) {
            return false;
        }
        String this$firstName = this.getFirstName();
        String other$firstName = other.getFirstName();
        if (this$firstName == null ? other$firstName != null : !this$firstName.equals(other$firstName)) {
            return false;
        }
        String this$lastName = this.getLastName();
        String other$lastName = other.getLastName();
        if (this$lastName == null ? other$lastName != null : !this$lastName.equals(other$lastName)) {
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
        return other instanceof HeliosCertificateCard;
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
        String $cardNo = this.getCardNo();
        result = result * 59 + ($cardNo == null ? 43 : $cardNo.hashCode());
        String $employeeID = this.getEmployeeID();
        result = result * 59 + ($employeeID == null ? 43 : $employeeID.hashCode());
        String $cardType = this.getCardType();
        result = result * 59 + ($cardType == null ? 43 : $cardType.hashCode());
        String $firstName = this.getFirstName();
        result = result * 59 + ($firstName == null ? 43 : $firstName.hashCode());
        String $lastName = this.getLastName();
        result = result * 59 + ($lastName == null ? 43 : $lastName.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "HeliosCertificateCard(id=" + this.getId() + ", cardNo=" + this.getCardNo() + ", employeeID=" + this.getEmployeeID() + ", cardType=" + this.getCardType() + ", enable=" + this.getEnable() + ", firstName=" + this.getFirstName() + ", lastName=" + this.getLastName() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

