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

@ApiModel(value="t_seeyon_location")
@TableName(value="t_seeyon_location")
public class SeeyonLocation
implements Serializable {
    @TableId(value="location_name", type=IdType.INPUT)
    @ApiModelProperty(value="")
    private String locationName;
    @TableField(value="location_value")
    @ApiModelProperty(value="")
    private String locationValue;
    @TableField(value="gmt_create")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date gmtCreate;
    @TableField(value="gmt_modified")
    @ApiModelProperty(value="\u4fee\u6539\u65f6\u95f4")
    private Date gmtModified;
    @TableField(value="is_deleted")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Boolean isDeleted;
    @TableField(value="uk_token")
    @ApiModelProperty(value="")
    private Long ukToken;
    private static final long serialVersionUID = 1L;

    public String getLocationName() {
        return this.locationName;
    }

    public String getLocationValue() {
        return this.locationValue;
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

    public Long getUkToken() {
        return this.ukToken;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public void setLocationValue(String locationValue) {
        this.locationValue = locationValue;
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

    public void setUkToken(Long ukToken) {
        this.ukToken = ukToken;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SeeyonLocation)) {
            return false;
        }
        SeeyonLocation other = (SeeyonLocation)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$isDeleted = this.getIsDeleted();
        Boolean other$isDeleted = other.getIsDeleted();
        if (this$isDeleted == null ? other$isDeleted != null : !((Object)this$isDeleted).equals(other$isDeleted)) {
            return false;
        }
        Long this$ukToken = this.getUkToken();
        Long other$ukToken = other.getUkToken();
        if (this$ukToken == null ? other$ukToken != null : !((Object)this$ukToken).equals(other$ukToken)) {
            return false;
        }
        String this$locationName = this.getLocationName();
        String other$locationName = other.getLocationName();
        if (this$locationName == null ? other$locationName != null : !this$locationName.equals(other$locationName)) {
            return false;
        }
        String this$locationValue = this.getLocationValue();
        String other$locationValue = other.getLocationValue();
        if (this$locationValue == null ? other$locationValue != null : !this$locationValue.equals(other$locationValue)) {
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
        return other instanceof SeeyonLocation;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        Long $ukToken = this.getUkToken();
        result = result * 59 + ($ukToken == null ? 43 : ((Object)$ukToken).hashCode());
        String $locationName = this.getLocationName();
        result = result * 59 + ($locationName == null ? 43 : $locationName.hashCode());
        String $locationValue = this.getLocationValue();
        result = result * 59 + ($locationValue == null ? 43 : $locationValue.hashCode());
        Date $gmtCreate = this.getGmtCreate();
        result = result * 59 + ($gmtCreate == null ? 43 : ((Object)$gmtCreate).hashCode());
        Date $gmtModified = this.getGmtModified();
        result = result * 59 + ($gmtModified == null ? 43 : ((Object)$gmtModified).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonLocation(locationName=" + this.getLocationName() + ", locationValue=" + this.getLocationValue() + ", gmtCreate=" + this.getGmtCreate() + ", gmtModified=" + this.getGmtModified() + ", isDeleted=" + this.getIsDeleted() + ", ukToken=" + this.getUkToken() + ")";
    }
}

