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

@ApiModel(value="SeeyonDepartment", description="\u81f4\u8fdcOA\u90e8\u95e8\u4fe1\u606f\u5b9e\u4f53")
@TableName(value="t_seeyon_department")
public class SeeyonDepartment
implements Serializable {
    @TableId(value="id", type=IdType.INPUT)
    @ApiModelProperty(value="\u90e8\u95e8id")
    private Long id;
    @TableField(value="`code`")
    @ApiModelProperty(value="\u90e8\u95e8\u4ee3\u7801")
    private String code;
    @TableField(value="`name`")
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String name;
    @TableField(value="sortId")
    @ApiModelProperty(value="\u6392\u5e8f\u53f7")
    private Integer sortId;
    @TableField(value="`path`")
    @ApiModelProperty(value="\u8def\u5f84")
    private String path;
    @TableField(value="superior")
    @ApiModelProperty(value="\u4e0a\u7ea7\u90e8\u95e8Id,\u4e00\u7ea7\u672c\u95e8\u5219\u4e3a\u6240\u5c5e\u5355\u4f4dId")
    private Long superior;
    @TableField(value="parentPath")
    @ApiModelProperty(value="\u7236\u90e8\u95e8\u8def\u5f84")
    private String parentPath;
    @TableField(value="enabled")
    @ApiModelProperty(value="\u662f\u5426\u542f\u7528")
    private Boolean enabled;
    @TableField(value="isDeleted")
    @ApiModelProperty(value="\u662f\u5426\u5220\u9664")
    private Boolean isDeleted;
    @TableField(value="`status`")
    @ApiModelProperty(value="\u72b6\u6001")
    private Integer status;
    @TableField(value="orgAccountId")
    @ApiModelProperty(value="\u6240\u5c5e\u5355\u4f4did")
    private Long orgAccountId;
    @TableField(value="shortName")
    @ApiModelProperty(value="\u5355\u4f4d\u7b80\u79f0")
    private String shortName;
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

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public Integer getSortId() {
        return this.sortId;
    }

    public String getPath() {
        return this.path;
    }

    public Long getSuperior() {
        return this.superior;
    }

    public String getParentPath() {
        return this.parentPath;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public Boolean getIsDeleted() {
        return this.isDeleted;
    }

    public Integer getStatus() {
        return this.status;
    }

    public Long getOrgAccountId() {
        return this.orgAccountId;
    }

    public String getShortName() {
        return this.shortName;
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

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSortId(Integer sortId) {
        this.sortId = sortId;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public void setSuperior(Long superior) {
        this.superior = superior;
    }

    public void setParentPath(String parentPath) {
        this.parentPath = parentPath;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setOrgAccountId(Long orgAccountId) {
        this.orgAccountId = orgAccountId;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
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
        if (!(o instanceof SeeyonDepartment)) {
            return false;
        }
        SeeyonDepartment other = (SeeyonDepartment)o;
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
        Long this$superior = this.getSuperior();
        Long other$superior = other.getSuperior();
        if (this$superior == null ? other$superior != null : !((Object)this$superior).equals(other$superior)) {
            return false;
        }
        Boolean this$enabled = this.getEnabled();
        Boolean other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !((Object)this$enabled).equals(other$enabled)) {
            return false;
        }
        Boolean this$isDeleted = this.getIsDeleted();
        Boolean other$isDeleted = other.getIsDeleted();
        if (this$isDeleted == null ? other$isDeleted != null : !((Object)this$isDeleted).equals(other$isDeleted)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Long this$orgAccountId = this.getOrgAccountId();
        Long other$orgAccountId = other.getOrgAccountId();
        if (this$orgAccountId == null ? other$orgAccountId != null : !((Object)this$orgAccountId).equals(other$orgAccountId)) {
            return false;
        }
        Integer this$d = this.getD();
        Integer other$d = other.getD();
        if (this$d == null ? other$d != null : !((Object)this$d).equals(other$d)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$path = this.getPath();
        String other$path = other.getPath();
        if (this$path == null ? other$path != null : !this$path.equals(other$path)) {
            return false;
        }
        String this$parentPath = this.getParentPath();
        String other$parentPath = other.getParentPath();
        if (this$parentPath == null ? other$parentPath != null : !this$parentPath.equals(other$parentPath)) {
            return false;
        }
        String this$shortName = this.getShortName();
        String other$shortName = other.getShortName();
        if (this$shortName == null ? other$shortName != null : !this$shortName.equals(other$shortName)) {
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
        return other instanceof SeeyonDepartment;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $sortId = this.getSortId();
        result = result * 59 + ($sortId == null ? 43 : ((Object)$sortId).hashCode());
        Long $superior = this.getSuperior();
        result = result * 59 + ($superior == null ? 43 : ((Object)$superior).hashCode());
        Boolean $enabled = this.getEnabled();
        result = result * 59 + ($enabled == null ? 43 : ((Object)$enabled).hashCode());
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Long $orgAccountId = this.getOrgAccountId();
        result = result * 59 + ($orgAccountId == null ? 43 : ((Object)$orgAccountId).hashCode());
        Integer $d = this.getD();
        result = result * 59 + ($d == null ? 43 : ((Object)$d).hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $path = this.getPath();
        result = result * 59 + ($path == null ? 43 : $path.hashCode());
        String $parentPath = this.getParentPath();
        result = result * 59 + ($parentPath == null ? 43 : $parentPath.hashCode());
        String $shortName = this.getShortName();
        result = result * 59 + ($shortName == null ? 43 : $shortName.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonDepartment(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", sortId=" + this.getSortId() + ", path=" + this.getPath() + ", superior=" + this.getSuperior() + ", parentPath=" + this.getParentPath() + ", enabled=" + this.getEnabled() + ", isDeleted=" + this.getIsDeleted() + ", status=" + this.getStatus() + ", orgAccountId=" + this.getOrgAccountId() + ", shortName=" + this.getShortName() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", d=" + this.getD() + ")";
    }
}

