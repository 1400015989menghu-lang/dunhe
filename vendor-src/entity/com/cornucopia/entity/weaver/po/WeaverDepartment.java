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
package com.cornucopia.entity.weaver.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-weaver-po-WeaverDepartment")
@TableName(value="t_weaver_department")
public class WeaverDepartment
implements Serializable {
    @TableId(value="id", type=IdType.INPUT)
    @ApiModelProperty(value="\u90e8\u95e8id")
    private String id;
    @TableField(value="departmentcode")
    @ApiModelProperty(value="\u7f16\u7801")
    private String departmentcode;
    @TableField(value="departmentname")
    @ApiModelProperty(value="\u5168\u79f0")
    private String departmentname;
    @TableField(value="departmentmark")
    @ApiModelProperty(value="\u7b80\u79f0")
    private String departmentmark;
    @TableField(value="supdepid")
    @ApiModelProperty(value="\u4e0a\u7ea7\u90e8\u95e8id")
    private String supdepid;
    @TableField(value="subcompanyid1")
    @ApiModelProperty(value="\u5206\u90e8id")
    private String subcompanyid1;
    @TableField(value="canceled")
    @ApiModelProperty(value="\u5c01\u5b58\u6807\u5fd7\uff0c1 \u5c01\u5b58\uff0c\u5176\u4ed6\u4e3a\u672a\u5c01\u5b58")
    private String canceled;
    @TableField(value="thirdId")
    @ApiModelProperty(value="")
    private String thirdId;
    @TableField(value="thirdParentId")
    @ApiModelProperty(value="")
    private String thirdParentId;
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

    public String getDepartmentcode() {
        return this.departmentcode;
    }

    public String getDepartmentname() {
        return this.departmentname;
    }

    public String getDepartmentmark() {
        return this.departmentmark;
    }

    public String getSupdepid() {
        return this.supdepid;
    }

    public String getSubcompanyid1() {
        return this.subcompanyid1;
    }

    public String getCanceled() {
        return this.canceled;
    }

    public String getThirdId() {
        return this.thirdId;
    }

    public String getThirdParentId() {
        return this.thirdParentId;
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

    public void setDepartmentcode(String departmentcode) {
        this.departmentcode = departmentcode;
    }

    public void setDepartmentname(String departmentname) {
        this.departmentname = departmentname;
    }

    public void setDepartmentmark(String departmentmark) {
        this.departmentmark = departmentmark;
    }

    public void setSupdepid(String supdepid) {
        this.supdepid = supdepid;
    }

    public void setSubcompanyid1(String subcompanyid1) {
        this.subcompanyid1 = subcompanyid1;
    }

    public void setCanceled(String canceled) {
        this.canceled = canceled;
    }

    public void setThirdId(String thirdId) {
        this.thirdId = thirdId;
    }

    public void setThirdParentId(String thirdParentId) {
        this.thirdParentId = thirdParentId;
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
        if (!(o instanceof WeaverDepartment)) {
            return false;
        }
        WeaverDepartment other = (WeaverDepartment)o;
        if (!other.canEqual(this)) {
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
        String this$departmentcode = this.getDepartmentcode();
        String other$departmentcode = other.getDepartmentcode();
        if (this$departmentcode == null ? other$departmentcode != null : !this$departmentcode.equals(other$departmentcode)) {
            return false;
        }
        String this$departmentname = this.getDepartmentname();
        String other$departmentname = other.getDepartmentname();
        if (this$departmentname == null ? other$departmentname != null : !this$departmentname.equals(other$departmentname)) {
            return false;
        }
        String this$departmentmark = this.getDepartmentmark();
        String other$departmentmark = other.getDepartmentmark();
        if (this$departmentmark == null ? other$departmentmark != null : !this$departmentmark.equals(other$departmentmark)) {
            return false;
        }
        String this$supdepid = this.getSupdepid();
        String other$supdepid = other.getSupdepid();
        if (this$supdepid == null ? other$supdepid != null : !this$supdepid.equals(other$supdepid)) {
            return false;
        }
        String this$subcompanyid1 = this.getSubcompanyid1();
        String other$subcompanyid1 = other.getSubcompanyid1();
        if (this$subcompanyid1 == null ? other$subcompanyid1 != null : !this$subcompanyid1.equals(other$subcompanyid1)) {
            return false;
        }
        String this$canceled = this.getCanceled();
        String other$canceled = other.getCanceled();
        if (this$canceled == null ? other$canceled != null : !this$canceled.equals(other$canceled)) {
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
        return other instanceof WeaverDepartment;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $departmentcode = this.getDepartmentcode();
        result = result * 59 + ($departmentcode == null ? 43 : $departmentcode.hashCode());
        String $departmentname = this.getDepartmentname();
        result = result * 59 + ($departmentname == null ? 43 : $departmentname.hashCode());
        String $departmentmark = this.getDepartmentmark();
        result = result * 59 + ($departmentmark == null ? 43 : $departmentmark.hashCode());
        String $supdepid = this.getSupdepid();
        result = result * 59 + ($supdepid == null ? 43 : $supdepid.hashCode());
        String $subcompanyid1 = this.getSubcompanyid1();
        result = result * 59 + ($subcompanyid1 == null ? 43 : $subcompanyid1.hashCode());
        String $canceled = this.getCanceled();
        result = result * 59 + ($canceled == null ? 43 : $canceled.hashCode());
        String $thirdId = this.getThirdId();
        result = result * 59 + ($thirdId == null ? 43 : $thirdId.hashCode());
        String $thirdParentId = this.getThirdParentId();
        result = result * 59 + ($thirdParentId == null ? 43 : $thirdParentId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "WeaverDepartment(id=" + this.getId() + ", departmentcode=" + this.getDepartmentcode() + ", departmentname=" + this.getDepartmentname() + ", departmentmark=" + this.getDepartmentmark() + ", supdepid=" + this.getSupdepid() + ", subcompanyid1=" + this.getSubcompanyid1() + ", canceled=" + this.getCanceled() + ", thirdId=" + this.getThirdId() + ", thirdParentId=" + this.getThirdParentId() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

