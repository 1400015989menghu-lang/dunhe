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
package com.cornucopia.entity.salary.po;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-salary-po-SalaryEmployee")
@TableName(value="t_salary_employee")
public class SalaryEmployee
implements Serializable {
    @TableId(value="employeeId", type=IdType.INPUT)
    @ApiModelProperty(value="\u4e3b\u952e\uff0c\u5458\u5de5id")
    private String employeeId;
    @TableField(value="name")
    @ApiModelProperty(value="\u59d3\u540d")
    private String name;
    @TableField(value="mobile")
    @ApiModelProperty(value="\u624b\u673a\u53f7")
    private String mobile;
    @TableField(value="entryDate")
    @ApiModelProperty(value="\u5165\u804c\u65f6\u95f4\uff0c\u683c\u5f0f\uff1ayyyy-MM-dd")
    private String entryDate;
    @TableField(value="hireType", updateStrategy=FieldStrategy.IGNORED)
    @ApiModelProperty(value="\u8058\u7528\u7c7b\u578b,0-\u6b63\u5f0f,10-\u5b9e\u4e60,11-\u52b3\u52a1,12-\u987e\u95ee,13-\u8fd4\u8058,14-\u5916\u5305")
    private Integer hireType;
    @TableField(value="status", updateStrategy=FieldStrategy.IGNORED)
    @ApiModelProperty(value="\u5458\u5de5\u72b6\u6001\uff0c0:\u5728\u804c\u5458\u5de5\u30011:\u79bb\u804c\u5458\u5de5\u30012:\u5f85\u5165\u804c\u30018:\u5220\u9664")
    private Integer status;
    @TableField(value="dismissionType", updateStrategy=FieldStrategy.IGNORED)
    @ApiModelProperty(value="\u79bb\u804c\u7c7b\u578b\uff0c0\u8868\u793a\u4e3b\u52a8\u79bb\u804c,1\u8868\u793a\u88ab\u52a8\u79bb\u804c,2\u8868\u793a\u9000\u4f11")
    private Integer dismissionType;
    @TableField(value="dismissionReason")
    @ApiModelProperty(value="\u79bb\u804c\u539f\u56e0")
    private String dismissionReason;
    @TableField(value="dismissionDate")
    @ApiModelProperty(value="\u79bb\u804c\u65e5\u671f\uff0c\u683c\u5f0f\uff1ayyyy-MM-dd")
    private String dismissionDate;
    @TableField(value="fields")
    @ApiModelProperty(value="\u5458\u5de5\u5b57\u6bb5\u4fe1\u606f")
    private String fields;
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

    public String getEmployeeId() {
        return this.employeeId;
    }

    public String getName() {
        return this.name;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getEntryDate() {
        return this.entryDate;
    }

    public Integer getHireType() {
        return this.hireType;
    }

    public Integer getStatus() {
        return this.status;
    }

    public Integer getDismissionType() {
        return this.dismissionType;
    }

    public String getDismissionReason() {
        return this.dismissionReason;
    }

    public String getDismissionDate() {
        return this.dismissionDate;
    }

    public String getFields() {
        return this.fields;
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

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setEntryDate(String entryDate) {
        this.entryDate = entryDate;
    }

    public void setHireType(Integer hireType) {
        this.hireType = hireType;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setDismissionType(Integer dismissionType) {
        this.dismissionType = dismissionType;
    }

    public void setDismissionReason(String dismissionReason) {
        this.dismissionReason = dismissionReason;
    }

    public void setDismissionDate(String dismissionDate) {
        this.dismissionDate = dismissionDate;
    }

    public void setFields(String fields) {
        this.fields = fields;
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
        if (!(o instanceof SalaryEmployee)) {
            return false;
        }
        SalaryEmployee other = (SalaryEmployee)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$hireType = this.getHireType();
        Integer other$hireType = other.getHireType();
        if (this$hireType == null ? other$hireType != null : !((Object)this$hireType).equals(other$hireType)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Integer this$dismissionType = this.getDismissionType();
        Integer other$dismissionType = other.getDismissionType();
        if (this$dismissionType == null ? other$dismissionType != null : !((Object)this$dismissionType).equals(other$dismissionType)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$employeeId = this.getEmployeeId();
        String other$employeeId = other.getEmployeeId();
        if (this$employeeId == null ? other$employeeId != null : !this$employeeId.equals(other$employeeId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$mobile = this.getMobile();
        String other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) {
            return false;
        }
        String this$entryDate = this.getEntryDate();
        String other$entryDate = other.getEntryDate();
        if (this$entryDate == null ? other$entryDate != null : !this$entryDate.equals(other$entryDate)) {
            return false;
        }
        String this$dismissionReason = this.getDismissionReason();
        String other$dismissionReason = other.getDismissionReason();
        if (this$dismissionReason == null ? other$dismissionReason != null : !this$dismissionReason.equals(other$dismissionReason)) {
            return false;
        }
        String this$dismissionDate = this.getDismissionDate();
        String other$dismissionDate = other.getDismissionDate();
        if (this$dismissionDate == null ? other$dismissionDate != null : !this$dismissionDate.equals(other$dismissionDate)) {
            return false;
        }
        String this$fields = this.getFields();
        String other$fields = other.getFields();
        if (this$fields == null ? other$fields != null : !this$fields.equals(other$fields)) {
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
        return other instanceof SalaryEmployee;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $hireType = this.getHireType();
        result = result * 59 + ($hireType == null ? 43 : ((Object)$hireType).hashCode());
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Integer $dismissionType = this.getDismissionType();
        result = result * 59 + ($dismissionType == null ? 43 : ((Object)$dismissionType).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $employeeId = this.getEmployeeId();
        result = result * 59 + ($employeeId == null ? 43 : $employeeId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $mobile = this.getMobile();
        result = result * 59 + ($mobile == null ? 43 : $mobile.hashCode());
        String $entryDate = this.getEntryDate();
        result = result * 59 + ($entryDate == null ? 43 : $entryDate.hashCode());
        String $dismissionReason = this.getDismissionReason();
        result = result * 59 + ($dismissionReason == null ? 43 : $dismissionReason.hashCode());
        String $dismissionDate = this.getDismissionDate();
        result = result * 59 + ($dismissionDate == null ? 43 : $dismissionDate.hashCode());
        String $fields = this.getFields();
        result = result * 59 + ($fields == null ? 43 : $fields.hashCode());
        String $channel = this.getChannel();
        result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "SalaryEmployee(employeeId=" + this.getEmployeeId() + ", name=" + this.getName() + ", mobile=" + this.getMobile() + ", entryDate=" + this.getEntryDate() + ", hireType=" + this.getHireType() + ", status=" + this.getStatus() + ", dismissionType=" + this.getDismissionType() + ", dismissionReason=" + this.getDismissionReason() + ", dismissionDate=" + this.getDismissionDate() + ", fields=" + this.getFields() + ", channel=" + this.getChannel() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

