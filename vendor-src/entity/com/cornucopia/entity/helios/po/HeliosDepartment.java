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

@ApiModel(value="com-cornucopia-entity-helios-po-HeliosDepartment")
@TableName(value="t_helios_department")
public class HeliosDepartment
implements Serializable {
    @TableId(value="departmentOID", type=IdType.INPUT)
    @ApiModelProperty(value="\u4e3b\u952e\uff1a\u521b\u5efa\u7684\u90e8\u95e8OID")
    private String departmentOID;
    @TableField(value="managerOID")
    @ApiModelProperty(value="\u9879\u76ee\u7ecf\u7406OID")
    private String managerOID;
    @TableField(value="managerName")
    @ApiModelProperty(value="\u9879\u76ee\u7ecf\u7406\u59d3\u540d")
    private String managerName;
    @TableField(value="status")
    @ApiModelProperty(value="101--\u542f\u7528;102--\u7981\u7528;103--\u5220\u9664")
    private Integer status;
    @TableField(value="departmentName")
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String departmentName;
    @TableField(value="departmentPath")
    @ApiModelProperty(value="\u90e8\u95e8\u8def\u5f84")
    private String departmentPath;
    @TableField(value="custDeptNumber")
    @ApiModelProperty(value="\u90e8\u95e8\u7f16\u7801")
    private String custDeptNumber;
    @TableField(value="departmentParentOID")
    @ApiModelProperty(value="\u7236\u90e8\u95e8OID")
    private String departmentParentOID;
    @TableField(value="parentCustDeptNumber")
    @ApiModelProperty(value="\u7236\u90e8\u95e8\u7f16\u7801")
    private String parentCustDeptNumber;
    @TableField(value="thirdDepartmentId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u90e8\u95e8id")
    private String thirdDepartmentId;
    @TableField(value="thirdParentDepartmentId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u7236\u90e8\u95e8id")
    private String thirdParentDepartmentId;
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

    public String getDepartmentOID() {
        return this.departmentOID;
    }

    public String getManagerOID() {
        return this.managerOID;
    }

    public String getManagerName() {
        return this.managerName;
    }

    public Integer getStatus() {
        return this.status;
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

    public String getDepartmentParentOID() {
        return this.departmentParentOID;
    }

    public String getParentCustDeptNumber() {
        return this.parentCustDeptNumber;
    }

    public String getThirdDepartmentId() {
        return this.thirdDepartmentId;
    }

    public String getThirdParentDepartmentId() {
        return this.thirdParentDepartmentId;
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

    public void setDepartmentOID(String departmentOID) {
        this.departmentOID = departmentOID;
    }

    public void setManagerOID(String managerOID) {
        this.managerOID = managerOID;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public void setStatus(Integer status) {
        this.status = status;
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

    public void setDepartmentParentOID(String departmentParentOID) {
        this.departmentParentOID = departmentParentOID;
    }

    public void setParentCustDeptNumber(String parentCustDeptNumber) {
        this.parentCustDeptNumber = parentCustDeptNumber;
    }

    public void setThirdDepartmentId(String thirdDepartmentId) {
        this.thirdDepartmentId = thirdDepartmentId;
    }

    public void setThirdParentDepartmentId(String thirdParentDepartmentId) {
        this.thirdParentDepartmentId = thirdParentDepartmentId;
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
        if (!(o instanceof HeliosDepartment)) {
            return false;
        }
        HeliosDepartment other = (HeliosDepartment)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$departmentOID = this.getDepartmentOID();
        String other$departmentOID = other.getDepartmentOID();
        if (this$departmentOID == null ? other$departmentOID != null : !this$departmentOID.equals(other$departmentOID)) {
            return false;
        }
        String this$managerOID = this.getManagerOID();
        String other$managerOID = other.getManagerOID();
        if (this$managerOID == null ? other$managerOID != null : !this$managerOID.equals(other$managerOID)) {
            return false;
        }
        String this$managerName = this.getManagerName();
        String other$managerName = other.getManagerName();
        if (this$managerName == null ? other$managerName != null : !this$managerName.equals(other$managerName)) {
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
        String this$departmentParentOID = this.getDepartmentParentOID();
        String other$departmentParentOID = other.getDepartmentParentOID();
        if (this$departmentParentOID == null ? other$departmentParentOID != null : !this$departmentParentOID.equals(other$departmentParentOID)) {
            return false;
        }
        String this$parentCustDeptNumber = this.getParentCustDeptNumber();
        String other$parentCustDeptNumber = other.getParentCustDeptNumber();
        if (this$parentCustDeptNumber == null ? other$parentCustDeptNumber != null : !this$parentCustDeptNumber.equals(other$parentCustDeptNumber)) {
            return false;
        }
        String this$thirdDepartmentId = this.getThirdDepartmentId();
        String other$thirdDepartmentId = other.getThirdDepartmentId();
        if (this$thirdDepartmentId == null ? other$thirdDepartmentId != null : !this$thirdDepartmentId.equals(other$thirdDepartmentId)) {
            return false;
        }
        String this$thirdParentDepartmentId = this.getThirdParentDepartmentId();
        String other$thirdParentDepartmentId = other.getThirdParentDepartmentId();
        if (this$thirdParentDepartmentId == null ? other$thirdParentDepartmentId != null : !this$thirdParentDepartmentId.equals(other$thirdParentDepartmentId)) {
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
        return other instanceof HeliosDepartment;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $departmentOID = this.getDepartmentOID();
        result = result * 59 + ($departmentOID == null ? 43 : $departmentOID.hashCode());
        String $managerOID = this.getManagerOID();
        result = result * 59 + ($managerOID == null ? 43 : $managerOID.hashCode());
        String $managerName = this.getManagerName();
        result = result * 59 + ($managerName == null ? 43 : $managerName.hashCode());
        String $departmentName = this.getDepartmentName();
        result = result * 59 + ($departmentName == null ? 43 : $departmentName.hashCode());
        String $departmentPath = this.getDepartmentPath();
        result = result * 59 + ($departmentPath == null ? 43 : $departmentPath.hashCode());
        String $custDeptNumber = this.getCustDeptNumber();
        result = result * 59 + ($custDeptNumber == null ? 43 : $custDeptNumber.hashCode());
        String $departmentParentOID = this.getDepartmentParentOID();
        result = result * 59 + ($departmentParentOID == null ? 43 : $departmentParentOID.hashCode());
        String $parentCustDeptNumber = this.getParentCustDeptNumber();
        result = result * 59 + ($parentCustDeptNumber == null ? 43 : $parentCustDeptNumber.hashCode());
        String $thirdDepartmentId = this.getThirdDepartmentId();
        result = result * 59 + ($thirdDepartmentId == null ? 43 : $thirdDepartmentId.hashCode());
        String $thirdParentDepartmentId = this.getThirdParentDepartmentId();
        result = result * 59 + ($thirdParentDepartmentId == null ? 43 : $thirdParentDepartmentId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "HeliosDepartment(departmentOID=" + this.getDepartmentOID() + ", managerOID=" + this.getManagerOID() + ", managerName=" + this.getManagerName() + ", status=" + this.getStatus() + ", departmentName=" + this.getDepartmentName() + ", departmentPath=" + this.getDepartmentPath() + ", custDeptNumber=" + this.getCustDeptNumber() + ", departmentParentOID=" + this.getDepartmentParentOID() + ", parentCustDeptNumber=" + this.getParentCustDeptNumber() + ", thirdDepartmentId=" + this.getThirdDepartmentId() + ", thirdParentDepartmentId=" + this.getThirdParentDepartmentId() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

