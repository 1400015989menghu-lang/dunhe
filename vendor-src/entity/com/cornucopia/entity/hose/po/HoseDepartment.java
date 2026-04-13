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
package com.cornucopia.entity.hose.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="HoseDepartment", description="\u6613\u5feb\u62a5\u90e8\u95e8\u5b9e\u4f53")
@TableName(value="t_hose_department")
public class HoseDepartment
implements Serializable {
    @TableId(value="id", type=IdType.INPUT)
    @ApiModelProperty(value="\u90e8\u95e8ID")
    private String id;
    @TableField(value="code")
    @ApiModelProperty(value="\u90e8\u95e8\u7f16\u7801")
    private String code;
    @TableField(value="name")
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String name;
    @TableField(value="`order`")
    @ApiModelProperty(value="\u6392\u5e8f\u53f7")
    private Integer order;
    @TableField(value="parentId")
    @ApiModelProperty(value="\u7236\u90e8\u95e8ID")
    private String parentId;
    @TableField(value="active")
    @ApiModelProperty(value="\u505c\u7528\u6216\u542f\u7528\u6807\u8bc6")
    private Boolean active;
    @TableField(value="thirdId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u5e73\u53f0\u7684\u90e8\u95e8id")
    private String thirdId;
    @TableField(value="thirdParentId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u5e73\u53f0\u7684\u7236\u90e8\u95e8id")
    private String thirdParentId;
    @TableField(value="channel")
    @ApiModelProperty(value="\u6e20\u9053")
    private String channel;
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

    public String getId() {
        return this.id;
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public Integer getOrder() {
        return this.order;
    }

    public String getParentId() {
        return this.parentId;
    }

    public Boolean getActive() {
        return this.active;
    }

    public String getThirdId() {
        return this.thirdId;
    }

    public String getThirdParentId() {
        return this.thirdParentId;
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

    public Integer getD() {
        return this.d;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setOrder(Integer order) {
        this.order = order;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void setThirdId(String thirdId) {
        this.thirdId = thirdId;
    }

    public void setThirdParentId(String thirdParentId) {
        this.thirdParentId = thirdParentId;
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

    public void setD(Integer d) {
        this.d = d;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HoseDepartment)) {
            return false;
        }
        HoseDepartment other = (HoseDepartment)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$order = this.getOrder();
        Integer other$order = other.getOrder();
        if (this$order == null ? other$order != null : !((Object)this$order).equals(other$order)) {
            return false;
        }
        Boolean this$active = this.getActive();
        Boolean other$active = other.getActive();
        if (this$active == null ? other$active != null : !((Object)this$active).equals(other$active)) {
            return false;
        }
        Integer this$d = this.getD();
        Integer other$d = other.getD();
        if (this$d == null ? other$d != null : !((Object)this$d).equals(other$d)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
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
        String this$parentId = this.getParentId();
        String other$parentId = other.getParentId();
        if (this$parentId == null ? other$parentId != null : !this$parentId.equals(other$parentId)) {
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
        return other instanceof HoseDepartment;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $order = this.getOrder();
        result = result * 59 + ($order == null ? 43 : ((Object)$order).hashCode());
        Boolean $active = this.getActive();
        result = result * 59 + ($active == null ? 43 : ((Object)$active).hashCode());
        Integer $d = this.getD();
        result = result * 59 + ($d == null ? 43 : ((Object)$d).hashCode());
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $parentId = this.getParentId();
        result = result * 59 + ($parentId == null ? 43 : $parentId.hashCode());
        String $thirdId = this.getThirdId();
        result = result * 59 + ($thirdId == null ? 43 : $thirdId.hashCode());
        String $thirdParentId = this.getThirdParentId();
        result = result * 59 + ($thirdParentId == null ? 43 : $thirdParentId.hashCode());
        String $channel = this.getChannel();
        result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "HoseDepartment(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", order=" + this.getOrder() + ", parentId=" + this.getParentId() + ", active=" + this.getActive() + ", thirdId=" + this.getThirdId() + ", thirdParentId=" + this.getThirdParentId() + ", channel=" + this.getChannel() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", d=" + this.getD() + ")";
    }
}

