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
package com.cornucopia.entity.zhongying;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(value="com-cornucopia-entity-zhongying-CertificateType")
@TableName(value="t_certificate_type")
public class CertificateType
implements Serializable {
    @TableId(value="enum_code", type=IdType.INPUT)
    @ApiModelProperty(value="\u7f16\u7801")
    private Integer enumCode;
    @TableField(value="enum_desc")
    @ApiModelProperty(value="\u540d\u79f0")
    private String enumDesc;
    private static final long serialVersionUID = 1L;
    public static final String COL_ENUM_CODE = "enum_code";
    public static final String COL_ENUM_DESC = "enum_desc";

    public Integer getEnumCode() {
        return this.enumCode;
    }

    public String getEnumDesc() {
        return this.enumDesc;
    }

    public void setEnumCode(Integer enumCode) {
        this.enumCode = enumCode;
    }

    public void setEnumDesc(String enumDesc) {
        this.enumDesc = enumDesc;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CertificateType)) {
            return false;
        }
        CertificateType other = (CertificateType)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$enumCode = this.getEnumCode();
        Integer other$enumCode = other.getEnumCode();
        if (this$enumCode == null ? other$enumCode != null : !((Object)this$enumCode).equals(other$enumCode)) {
            return false;
        }
        String this$enumDesc = this.getEnumDesc();
        String other$enumDesc = other.getEnumDesc();
        return !(this$enumDesc == null ? other$enumDesc != null : !this$enumDesc.equals(other$enumDesc));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CertificateType;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $enumCode = this.getEnumCode();
        result = result * 59 + ($enumCode == null ? 43 : ((Object)$enumCode).hashCode());
        String $enumDesc = this.getEnumDesc();
        result = result * 59 + ($enumDesc == null ? 43 : $enumDesc.hashCode());
        return result;
    }

    public String toString() {
        return "CertificateType(enumCode=" + this.getEnumCode() + ", enumDesc=" + this.getEnumDesc() + ")";
    }
}

