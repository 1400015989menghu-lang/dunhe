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
package com.cornucopia.entity.salary.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-salary-po-SalaryDepartment")
@TableName(value="t_salary_department")
public class SalaryDepartment
implements Serializable {
    @TableId(value="departmentId", type=IdType.INPUT)
    @ApiModelProperty(value="\u4e3b\u952e\uff0c\u90e8\u95e8id")
    private String departmentId;
    @TableField(value="name")
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String name;
    @TableField(value="parentId")
    @ApiModelProperty(value="\u4e0a\u7ea7\u90e8\u95e8id")
    private String parentId;
    @TableField(value="code")
    @ApiModelProperty(value="\u90e8\u95e8\u7f16\u7801")
    private String code;
    @TableField(value="type")
    @ApiModelProperty(value="\u90e8\u95e8\u7c7b\u578b")
    private Integer type;
    @TableField(value="adminId")
    @ApiModelProperty(value="\u7ba1\u7406\u4ebaid")
    private String adminId;
    @TableField(value="city")
    @ApiModelProperty(value="\u57ce\u5e02")
    private String city;
    @TableField(value="remark")
    @ApiModelProperty(value="\u5907\u6ce8")
    private String remark;
    @TableField(value="needDisable")
    @ApiModelProperty(value="\u5f85\u7981\u7528\u6807\u8bb0")
    private Boolean needDisable;
    @TableField(value="addtime")
    @ApiModelProperty(value="\u6dfb\u52a0\u65f6\u95f4")
    private Long addtime;
    @TableField(value="channel")
    @ApiModelProperty(value="\u6e20\u9053")
    private String channel;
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

    public String getDepartmentId() {
        return this.departmentId;
    }

    public String getName() {
        return this.name;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getCode() {
        return this.code;
    }

    public Integer getType() {
        return this.type;
    }

    public String getAdminId() {
        return this.adminId;
    }

    public String getCity() {
        return this.city;
    }

    public String getRemark() {
        return this.remark;
    }

    public Boolean getNeedDisable() {
        return this.needDisable;
    }

    public Long getAddtime() {
        return this.addtime;
    }

    public String getChannel() {
        return this.channel;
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

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setNeedDisable(Boolean needDisable) {
        this.needDisable = needDisable;
    }

    public void setAddtime(Long addtime) {
        this.addtime = addtime;
    }

    public void setChannel(String channel) {
        this.channel = channel;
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
        if (!(o instanceof SalaryDepartment)) {
            return false;
        }
        SalaryDepartment other = (SalaryDepartment)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)this$type).equals(other$type)) {
            return false;
        }
        Boolean this$needDisable = this.getNeedDisable();
        Boolean other$needDisable = other.getNeedDisable();
        if (this$needDisable == null ? other$needDisable != null : !((Object)this$needDisable).equals(other$needDisable)) {
            return false;
        }
        Long this$addtime = this.getAddtime();
        Long other$addtime = other.getAddtime();
        if (this$addtime == null ? other$addtime != null : !((Object)this$addtime).equals(other$addtime)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$departmentId = this.getDepartmentId();
        String other$departmentId = other.getDepartmentId();
        if (this$departmentId == null ? other$departmentId != null : !this$departmentId.equals(other$departmentId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$parentId = this.getParentId();
        String other$parentId = other.getParentId();
        if (this$parentId == null ? other$parentId != null : !this$parentId.equals(other$parentId)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$adminId = this.getAdminId();
        String other$adminId = other.getAdminId();
        if (this$adminId == null ? other$adminId != null : !this$adminId.equals(other$adminId)) {
            return false;
        }
        String this$city = this.getCity();
        String other$city = other.getCity();
        if (this$city == null ? other$city != null : !this$city.equals(other$city)) {
            return false;
        }
        String this$remark = this.getRemark();
        String other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) {
            return false;
        }
        String this$channel = this.getChannel();
        String other$channel = other.getChannel();
        if (this$channel == null ? other$channel != null : !this$channel.equals(other$channel)) {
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
        return other instanceof SalaryDepartment;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        Boolean $needDisable = this.getNeedDisable();
        result = result * 59 + ($needDisable == null ? 43 : ((Object)$needDisable).hashCode());
        Long $addtime = this.getAddtime();
        result = result * 59 + ($addtime == null ? 43 : ((Object)$addtime).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $departmentId = this.getDepartmentId();
        result = result * 59 + ($departmentId == null ? 43 : $departmentId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $parentId = this.getParentId();
        result = result * 59 + ($parentId == null ? 43 : $parentId.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $adminId = this.getAdminId();
        result = result * 59 + ($adminId == null ? 43 : $adminId.hashCode());
        String $city = this.getCity();
        result = result * 59 + ($city == null ? 43 : $city.hashCode());
        String $remark = this.getRemark();
        result = result * 59 + ($remark == null ? 43 : $remark.hashCode());
        String $channel = this.getChannel();
        result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "SalaryDepartment(departmentId=" + this.getDepartmentId() + ", name=" + this.getName() + ", parentId=" + this.getParentId() + ", code=" + this.getCode() + ", type=" + this.getType() + ", adminId=" + this.getAdminId() + ", city=" + this.getCity() + ", remark=" + this.getRemark() + ", needDisable=" + this.getNeedDisable() + ", addtime=" + this.getAddtime() + ", channel=" + this.getChannel() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

