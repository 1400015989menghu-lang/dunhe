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
package com.cornucopia.entity.seeyon.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="SeeyonMember", description="\u81f4\u8fdcOA\u5458\u5de5\u4fe1\u606f")
@TableName(value="t_seeyon_member")
public class SeeyonMember
implements Serializable {
    @TableId(value="id", type=IdType.INPUT)
    @ApiModelProperty(value="\u5458\u5de5id")
    private Long id;
    @TableField(value="`name`")
    @ApiModelProperty(value="\u59d3\u540d")
    private String name;
    @TableField(value="`code`")
    @ApiModelProperty(value="\u4eba\u5458\u7f16\u7801")
    private String code;
    @TableField(value="sortId")
    @ApiModelProperty(value="\u6392\u5e8f\u53f7")
    private Integer sortId;
    @TableField(value="isDeleted")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0\uff1atrue\u4e3a\u5df2\u5220\u9664")
    private Boolean isDeleted;
    @TableField(value="enabled")
    @ApiModelProperty(value="\u8d26\u6237\u72b6\u6001\uff1atrue\u4e3a\u542f\u7528\uff0cfalse\u4e3a\u505c\u7528")
    private Boolean enabled;
    @TableField(value="orgDepartmentId")
    @ApiModelProperty(value="\u6240\u5c5e\u90e8\u95e8id")
    private Long orgDepartmentId;
    @TableField(value="telNumber")
    @ApiModelProperty(value="\u624b\u673a\u53f7")
    private String telNumber;
    @TableField(value="emailAddress")
    @ApiModelProperty(value="\u90ae\u7bb1\u5730\u5740")
    private String emailAddress;
    @TableField(value="loginName")
    @ApiModelProperty(value="\u767b\u5f55\u540d")
    private String loginName;
    @TableField(value="ticket")
    @ApiModelProperty(value="\u8ba4\u8bc1ticket")
    private String ticket;
    @TableField(value="createTime")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date createTime;
    @TableField(value="updateTime")
    @ApiModelProperty(value="\u66f4\u65b0\u65f6\u95f4")
    private Date updateTime;
    @TableField(value="d")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Integer d;
    private static final long serialVersionUID = 1L;

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCode() {
        return this.code;
    }

    public Integer getSortId() {
        return this.sortId;
    }

    public Boolean getIsDeleted() {
        return this.isDeleted;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public Long getOrgDepartmentId() {
        return this.orgDepartmentId;
    }

    public String getTelNumber() {
        return this.telNumber;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public String getLoginName() {
        return this.loginName;
    }

    public String getTicket() {
        return this.ticket;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public Date getUpdateTime() {
        return this.updateTime;
    }

    public Integer getD() {
        return this.d;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setSortId(Integer sortId) {
        this.sortId = sortId;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public void setOrgDepartmentId(Long orgDepartmentId) {
        this.orgDepartmentId = orgDepartmentId;
    }

    public void setTelNumber(String telNumber) {
        this.telNumber = telNumber;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public void setD(Integer d) {
        this.d = d;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SeeyonMember)) {
            return false;
        }
        SeeyonMember other = (SeeyonMember)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$sortId = this.getSortId();
        Integer other$sortId = other.getSortId();
        if (this$sortId == null ? other$sortId != null : !((Object)this$sortId).equals(other$sortId)) {
            return false;
        }
        Boolean this$isDeleted = this.getIsDeleted();
        Boolean other$isDeleted = other.getIsDeleted();
        if (this$isDeleted == null ? other$isDeleted != null : !((Object)this$isDeleted).equals(other$isDeleted)) {
            return false;
        }
        Boolean this$enabled = this.getEnabled();
        Boolean other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !((Object)this$enabled).equals(other$enabled)) {
            return false;
        }
        Long this$orgDepartmentId = this.getOrgDepartmentId();
        Long other$orgDepartmentId = other.getOrgDepartmentId();
        if (this$orgDepartmentId == null ? other$orgDepartmentId != null : !((Object)this$orgDepartmentId).equals(other$orgDepartmentId)) {
            return false;
        }
        Integer this$d = this.getD();
        Integer other$d = other.getD();
        if (this$d == null ? other$d != null : !((Object)this$d).equals(other$d)) {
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
        String this$telNumber = this.getTelNumber();
        String other$telNumber = other.getTelNumber();
        if (this$telNumber == null ? other$telNumber != null : !this$telNumber.equals(other$telNumber)) {
            return false;
        }
        String this$emailAddress = this.getEmailAddress();
        String other$emailAddress = other.getEmailAddress();
        if (this$emailAddress == null ? other$emailAddress != null : !this$emailAddress.equals(other$emailAddress)) {
            return false;
        }
        String this$loginName = this.getLoginName();
        String other$loginName = other.getLoginName();
        if (this$loginName == null ? other$loginName != null : !this$loginName.equals(other$loginName)) {
            return false;
        }
        String this$ticket = this.getTicket();
        String other$ticket = other.getTicket();
        if (this$ticket == null ? other$ticket != null : !this$ticket.equals(other$ticket)) {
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
        return other instanceof SeeyonMember;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $sortId = this.getSortId();
        result = result * 59 + ($sortId == null ? 43 : ((Object)$sortId).hashCode());
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        Boolean $enabled = this.getEnabled();
        result = result * 59 + ($enabled == null ? 43 : ((Object)$enabled).hashCode());
        Long $orgDepartmentId = this.getOrgDepartmentId();
        result = result * 59 + ($orgDepartmentId == null ? 43 : ((Object)$orgDepartmentId).hashCode());
        Integer $d = this.getD();
        result = result * 59 + ($d == null ? 43 : ((Object)$d).hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $telNumber = this.getTelNumber();
        result = result * 59 + ($telNumber == null ? 43 : $telNumber.hashCode());
        String $emailAddress = this.getEmailAddress();
        result = result * 59 + ($emailAddress == null ? 43 : $emailAddress.hashCode());
        String $loginName = this.getLoginName();
        result = result * 59 + ($loginName == null ? 43 : $loginName.hashCode());
        String $ticket = this.getTicket();
        result = result * 59 + ($ticket == null ? 43 : $ticket.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonMember(id=" + this.getId() + ", name=" + this.getName() + ", code=" + this.getCode() + ", sortId=" + this.getSortId() + ", isDeleted=" + this.getIsDeleted() + ", enabled=" + this.getEnabled() + ", orgDepartmentId=" + this.getOrgDepartmentId() + ", telNumber=" + this.getTelNumber() + ", emailAddress=" + this.getEmailAddress() + ", loginName=" + this.getLoginName() + ", ticket=" + this.getTicket() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", d=" + this.getD() + ")";
    }
}

