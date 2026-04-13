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

@ApiModel(value="t_salary_flow_type")
@TableName(value="t_salary_flow_type")
public class SalaryFlowType
implements Serializable {
    @TableId(value="flow_type_id", type=IdType.INPUT)
    @ApiModelProperty(value="\u5ba1\u6279\u7c7b\u578bid")
    private Long flowTypeId;
    @TableField(value="`name`")
    @ApiModelProperty(value="\u5ba1\u6279\u7c7b\u578b\u540d\u79f0")
    private String name;
    @TableField(value="gmt_create")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date gmtCreate;
    @TableField(value="gmt_modified")
    @ApiModelProperty(value="\u4fee\u6539\u65f6\u95f4")
    private Date gmtModified;
    @TableField(value="is_deleted")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Boolean isDeleted;
    private static final long serialVersionUID = 1L;

    public Long getFlowTypeId() {
        return this.flowTypeId;
    }

    public String getName() {
        return this.name;
    }

    public Date getGmtCreate() {
        return this.gmtCreate;
    }

    public Date getGmtModified() {
        return this.gmtModified;
    }

    public Boolean getIsDeleted() {
        return this.isDeleted;
    }

    public void setFlowTypeId(Long flowTypeId) {
        this.flowTypeId = flowTypeId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGmtCreate(Date gmtCreate) {
        this.gmtCreate = gmtCreate;
    }

    public void setGmtModified(Date gmtModified) {
        this.gmtModified = gmtModified;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SalaryFlowType)) {
            return false;
        }
        SalaryFlowType other = (SalaryFlowType)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$flowTypeId = this.getFlowTypeId();
        Long other$flowTypeId = other.getFlowTypeId();
        if (this$flowTypeId == null ? other$flowTypeId != null : !((Object)this$flowTypeId).equals(other$flowTypeId)) {
            return false;
        }
        Boolean this$isDeleted = this.getIsDeleted();
        Boolean other$isDeleted = other.getIsDeleted();
        if (this$isDeleted == null ? other$isDeleted != null : !((Object)this$isDeleted).equals(other$isDeleted)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        Date this$gmtCreate = this.getGmtCreate();
        Date other$gmtCreate = other.getGmtCreate();
        if (this$gmtCreate == null ? other$gmtCreate != null : !((Object)this$gmtCreate).equals(other$gmtCreate)) {
            return false;
        }
        Date this$gmtModified = this.getGmtModified();
        Date other$gmtModified = other.getGmtModified();
        return !(this$gmtModified == null ? other$gmtModified != null : !((Object)this$gmtModified).equals(other$gmtModified));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SalaryFlowType;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $flowTypeId = this.getFlowTypeId();
        result = result * 59 + ($flowTypeId == null ? 43 : ((Object)$flowTypeId).hashCode());
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Date $gmtCreate = this.getGmtCreate();
        result = result * 59 + ($gmtCreate == null ? 43 : ((Object)$gmtCreate).hashCode());
        Date $gmtModified = this.getGmtModified();
        result = result * 59 + ($gmtModified == null ? 43 : ((Object)$gmtModified).hashCode());
        return result;
    }

    public String toString() {
        return "SalaryFlowType(flowTypeId=" + this.getFlowTypeId() + ", name=" + this.getName() + ", gmtCreate=" + this.getGmtCreate() + ", gmtModified=" + this.getGmtModified() + ", isDeleted=" + this.getIsDeleted() + ")";
    }
}

