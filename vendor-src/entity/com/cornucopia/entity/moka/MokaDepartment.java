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
package com.cornucopia.entity.moka;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="t_moka_department")
@TableName(value="t_moka_department")
public class MokaDepartment
implements Serializable {
    @TableId(value="departmentId", type=IdType.INPUT)
    @ApiModelProperty(value="\u90e8\u95e8id")
    private Long departmentid;
    @TableField(value="departmentCode", updateStrategy=FieldStrategy.IGNORED)
    @ApiModelProperty(value="\u90e8\u95e8\u7f16\u7801")
    private String departmentcode;
    @TableField(value="`name`")
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String name;
    @TableField(value="parentCode", updateStrategy=FieldStrategy.IGNORED)
    @ApiModelProperty(value="\u7236\u90e8\u95e8\u7f16\u7801")
    private String parentcode;
    @TableField(value="deletedByApi")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Integer deletedbyapi;
    @TableField(value="`type`")
    @ApiModelProperty(value="\u90e8\u95e8\u7c7b\u578b")
    private Integer type;
    @TableField(value="createTime")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date createtime;
    @TableField(value="updateTime")
    @ApiModelProperty(value="\u66f4\u65b0\u65f6\u95f4")
    private Date updatetime;
    @TableField(value="isDeleted")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Boolean isdeleted;
    private static final long serialVersionUID = 1L;
    public static final String COL_DEPARTMENTID = "departmentId";
    public static final String COL_DEPARTMENTCODE = "departmentCode";
    public static final String COL_NAME = "name";
    public static final String COL_PARENTCODE = "parentCode";
    public static final String COL_DELETEDBYAPI = "deletedByApi";
    public static final String COL_TYPE = "type";
    public static final String COL_CREATETIME = "createTime";
    public static final String COL_UPDATETIME = "updateTime";
    public static final String COL_ISDELETED = "isDeleted";

    public Long getDepartmentid() {
        return this.departmentid;
    }

    public String getDepartmentcode() {
        return this.departmentcode;
    }

    public String getName() {
        return this.name;
    }

    public String getParentcode() {
        return this.parentcode;
    }

    public Integer getDeletedbyapi() {
        return this.deletedbyapi;
    }

    public Integer getType() {
        return this.type;
    }

    public Date getCreatetime() {
        return this.createtime;
    }

    public Date getUpdatetime() {
        return this.updatetime;
    }

    public Boolean getIsdeleted() {
        return this.isdeleted;
    }

    public void setDepartmentid(Long departmentid) {
        this.departmentid = departmentid;
    }

    public void setDepartmentcode(String departmentcode) {
        this.departmentcode = departmentcode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParentcode(String parentcode) {
        this.parentcode = parentcode;
    }

    public void setDeletedbyapi(Integer deletedbyapi) {
        this.deletedbyapi = deletedbyapi;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
    }

    public void setIsdeleted(Boolean isdeleted) {
        this.isdeleted = isdeleted;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MokaDepartment)) {
            return false;
        }
        MokaDepartment other = (MokaDepartment)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$departmentid = this.getDepartmentid();
        Long other$departmentid = other.getDepartmentid();
        if (this$departmentid == null ? other$departmentid != null : !((Object)this$departmentid).equals(other$departmentid)) {
            return false;
        }
        Integer this$deletedbyapi = this.getDeletedbyapi();
        Integer other$deletedbyapi = other.getDeletedbyapi();
        if (this$deletedbyapi == null ? other$deletedbyapi != null : !((Object)this$deletedbyapi).equals(other$deletedbyapi)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)this$type).equals(other$type)) {
            return false;
        }
        Boolean this$isdeleted = this.getIsdeleted();
        Boolean other$isdeleted = other.getIsdeleted();
        if (this$isdeleted == null ? other$isdeleted != null : !((Object)this$isdeleted).equals(other$isdeleted)) {
            return false;
        }
        String this$departmentcode = this.getDepartmentcode();
        String other$departmentcode = other.getDepartmentcode();
        if (this$departmentcode == null ? other$departmentcode != null : !this$departmentcode.equals(other$departmentcode)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$parentcode = this.getParentcode();
        String other$parentcode = other.getParentcode();
        if (this$parentcode == null ? other$parentcode != null : !this$parentcode.equals(other$parentcode)) {
            return false;
        }
        Date this$createtime = this.getCreatetime();
        Date other$createtime = other.getCreatetime();
        if (this$createtime == null ? other$createtime != null : !((Object)this$createtime).equals(other$createtime)) {
            return false;
        }
        Date this$updatetime = this.getUpdatetime();
        Date other$updatetime = other.getUpdatetime();
        return !(this$updatetime == null ? other$updatetime != null : !((Object)this$updatetime).equals(other$updatetime));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MokaDepartment;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $departmentid = this.getDepartmentid();
        result = result * 59 + ($departmentid == null ? 43 : ((Object)$departmentid).hashCode());
        Integer $deletedbyapi = this.getDeletedbyapi();
        result = result * 59 + ($deletedbyapi == null ? 43 : ((Object)$deletedbyapi).hashCode());
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        Boolean $isdeleted = this.getIsdeleted();
        result = result * 59 + ($isdeleted == null ? 43 : ((Object)$isdeleted).hashCode());
        String $departmentcode = this.getDepartmentcode();
        result = result * 59 + ($departmentcode == null ? 43 : $departmentcode.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $parentcode = this.getParentcode();
        result = result * 59 + ($parentcode == null ? 43 : $parentcode.hashCode());
        Date $createtime = this.getCreatetime();
        result = result * 59 + ($createtime == null ? 43 : ((Object)$createtime).hashCode());
        Date $updatetime = this.getUpdatetime();
        result = result * 59 + ($updatetime == null ? 43 : ((Object)$updatetime).hashCode());
        return result;
    }

    public String toString() {
        return "MokaDepartment(departmentid=" + this.getDepartmentid() + ", departmentcode=" + this.getDepartmentcode() + ", name=" + this.getName() + ", parentcode=" + this.getParentcode() + ", deletedbyapi=" + this.getDeletedbyapi() + ", type=" + this.getType() + ", createtime=" + this.getCreatetime() + ", updatetime=" + this.getUpdatetime() + ", isdeleted=" + this.getIsdeleted() + ")";
    }
}

