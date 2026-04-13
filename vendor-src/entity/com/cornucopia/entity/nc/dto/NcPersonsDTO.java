/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.annotation.TableField
 *  com.baomidou.mybatisplus.annotation.TableId
 *  com.baomidou.mybatisplus.annotation.TableName
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.nc.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.math.BigDecimal;

@ApiModel(value="com-cornucopia-entity-nc-po-NcPersons")
@TableName(value="V_PSN")
public class NcPersonsDTO
implements Serializable {
    @TableId(value="PSNCODE")
    @ApiModelProperty(value="")
    private String psncode;
    @TableField(value="PSNNAME")
    @ApiModelProperty(value="")
    private String psnname;
    @TableField(value="ENTRYTIME")
    @ApiModelProperty(value="")
    private String entrytime;
    @TableField(value="LEAVINGDATE")
    @ApiModelProperty(value="")
    private String leavingdate;
    @TableField(value="DEPTCODE")
    @ApiModelProperty(value="")
    private String deptcode;
    @TableField(value="DEPTNAME")
    @ApiModelProperty(value="")
    private String deptname;
    @TableField(value="ORGCODE")
    @ApiModelProperty(value="")
    private String orgcode;
    @TableField(value="CORPORATIONOID")
    @ApiModelProperty(value="")
    private String corporationoid;
    @TableField(value="EMAIL")
    @ApiModelProperty(value="")
    private String email;
    @TableField(value="MOBILE")
    @ApiModelProperty(value="")
    private String mobile;
    @TableField(value="GENDER")
    @ApiModelProperty(value="")
    private BigDecimal gender;
    @TableField(value="CARDTYPE")
    @ApiModelProperty(value="")
    private String cardtype;
    @TableField(value="STATUS")
    @ApiModelProperty(value="")
    private String status;
    @TableField(value="RANKCODE")
    @ApiModelProperty(value="")
    private String rankcode;
    @TableField(value="RANKNAME")
    @ApiModelProperty(value="")
    private String rankname;
    @TableField(value="TS")
    @ApiModelProperty(value="")
    private String ts;
    @TableField(value="DFJG")
    @ApiModelProperty(value="")
    private String dfjg;
    @TableField(value="YWS")
    @ApiModelProperty(value="")
    private String yws;
    @TableField(value="XM")
    @ApiModelProperty(value="")
    private String xm;
    private static final long serialVersionUID = 1L;

    public String getPsncode() {
        return this.psncode;
    }

    public String getPsnname() {
        return this.psnname;
    }

    public String getEntrytime() {
        return this.entrytime;
    }

    public String getLeavingdate() {
        return this.leavingdate;
    }

    public String getDeptcode() {
        return this.deptcode;
    }

    public String getDeptname() {
        return this.deptname;
    }

    public String getOrgcode() {
        return this.orgcode;
    }

    public String getCorporationoid() {
        return this.corporationoid;
    }

    public String getEmail() {
        return this.email;
    }

    public String getMobile() {
        return this.mobile;
    }

    public BigDecimal getGender() {
        return this.gender;
    }

    public String getCardtype() {
        return this.cardtype;
    }

    public String getStatus() {
        return this.status;
    }

    public String getRankcode() {
        return this.rankcode;
    }

    public String getRankname() {
        return this.rankname;
    }

    public String getTs() {
        return this.ts;
    }

    public String getDfjg() {
        return this.dfjg;
    }

    public String getYws() {
        return this.yws;
    }

    public String getXm() {
        return this.xm;
    }

    public void setPsncode(String psncode) {
        this.psncode = psncode;
    }

    public void setPsnname(String psnname) {
        this.psnname = psnname;
    }

    public void setEntrytime(String entrytime) {
        this.entrytime = entrytime;
    }

    public void setLeavingdate(String leavingdate) {
        this.leavingdate = leavingdate;
    }

    public void setDeptcode(String deptcode) {
        this.deptcode = deptcode;
    }

    public void setDeptname(String deptname) {
        this.deptname = deptname;
    }

    public void setOrgcode(String orgcode) {
        this.orgcode = orgcode;
    }

    public void setCorporationoid(String corporationoid) {
        this.corporationoid = corporationoid;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setGender(BigDecimal gender) {
        this.gender = gender;
    }

    public void setCardtype(String cardtype) {
        this.cardtype = cardtype;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setRankcode(String rankcode) {
        this.rankcode = rankcode;
    }

    public void setRankname(String rankname) {
        this.rankname = rankname;
    }

    public void setTs(String ts) {
        this.ts = ts;
    }

    public void setDfjg(String dfjg) {
        this.dfjg = dfjg;
    }

    public void setYws(String yws) {
        this.yws = yws;
    }

    public void setXm(String xm) {
        this.xm = xm;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof NcPersonsDTO)) {
            return false;
        }
        NcPersonsDTO other = (NcPersonsDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$psncode = this.getPsncode();
        String other$psncode = other.getPsncode();
        if (this$psncode == null ? other$psncode != null : !this$psncode.equals(other$psncode)) {
            return false;
        }
        String this$psnname = this.getPsnname();
        String other$psnname = other.getPsnname();
        if (this$psnname == null ? other$psnname != null : !this$psnname.equals(other$psnname)) {
            return false;
        }
        String this$entrytime = this.getEntrytime();
        String other$entrytime = other.getEntrytime();
        if (this$entrytime == null ? other$entrytime != null : !this$entrytime.equals(other$entrytime)) {
            return false;
        }
        String this$leavingdate = this.getLeavingdate();
        String other$leavingdate = other.getLeavingdate();
        if (this$leavingdate == null ? other$leavingdate != null : !this$leavingdate.equals(other$leavingdate)) {
            return false;
        }
        String this$deptcode = this.getDeptcode();
        String other$deptcode = other.getDeptcode();
        if (this$deptcode == null ? other$deptcode != null : !this$deptcode.equals(other$deptcode)) {
            return false;
        }
        String this$deptname = this.getDeptname();
        String other$deptname = other.getDeptname();
        if (this$deptname == null ? other$deptname != null : !this$deptname.equals(other$deptname)) {
            return false;
        }
        String this$orgcode = this.getOrgcode();
        String other$orgcode = other.getOrgcode();
        if (this$orgcode == null ? other$orgcode != null : !this$orgcode.equals(other$orgcode)) {
            return false;
        }
        String this$corporationoid = this.getCorporationoid();
        String other$corporationoid = other.getCorporationoid();
        if (this$corporationoid == null ? other$corporationoid != null : !this$corporationoid.equals(other$corporationoid)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$mobile = this.getMobile();
        String other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) {
            return false;
        }
        BigDecimal this$gender = this.getGender();
        BigDecimal other$gender = other.getGender();
        if (this$gender == null ? other$gender != null : !((Object)this$gender).equals(other$gender)) {
            return false;
        }
        String this$cardtype = this.getCardtype();
        String other$cardtype = other.getCardtype();
        if (this$cardtype == null ? other$cardtype != null : !this$cardtype.equals(other$cardtype)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$rankcode = this.getRankcode();
        String other$rankcode = other.getRankcode();
        if (this$rankcode == null ? other$rankcode != null : !this$rankcode.equals(other$rankcode)) {
            return false;
        }
        String this$rankname = this.getRankname();
        String other$rankname = other.getRankname();
        if (this$rankname == null ? other$rankname != null : !this$rankname.equals(other$rankname)) {
            return false;
        }
        String this$ts = this.getTs();
        String other$ts = other.getTs();
        if (this$ts == null ? other$ts != null : !this$ts.equals(other$ts)) {
            return false;
        }
        String this$dfjg = this.getDfjg();
        String other$dfjg = other.getDfjg();
        if (this$dfjg == null ? other$dfjg != null : !this$dfjg.equals(other$dfjg)) {
            return false;
        }
        String this$yws = this.getYws();
        String other$yws = other.getYws();
        if (this$yws == null ? other$yws != null : !this$yws.equals(other$yws)) {
            return false;
        }
        String this$xm = this.getXm();
        String other$xm = other.getXm();
        return !(this$xm == null ? other$xm != null : !this$xm.equals(other$xm));
    }

    protected boolean canEqual(Object other) {
        return other instanceof NcPersonsDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $psncode = this.getPsncode();
        result = result * 59 + ($psncode == null ? 43 : $psncode.hashCode());
        String $psnname = this.getPsnname();
        result = result * 59 + ($psnname == null ? 43 : $psnname.hashCode());
        String $entrytime = this.getEntrytime();
        result = result * 59 + ($entrytime == null ? 43 : $entrytime.hashCode());
        String $leavingdate = this.getLeavingdate();
        result = result * 59 + ($leavingdate == null ? 43 : $leavingdate.hashCode());
        String $deptcode = this.getDeptcode();
        result = result * 59 + ($deptcode == null ? 43 : $deptcode.hashCode());
        String $deptname = this.getDeptname();
        result = result * 59 + ($deptname == null ? 43 : $deptname.hashCode());
        String $orgcode = this.getOrgcode();
        result = result * 59 + ($orgcode == null ? 43 : $orgcode.hashCode());
        String $corporationoid = this.getCorporationoid();
        result = result * 59 + ($corporationoid == null ? 43 : $corporationoid.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $mobile = this.getMobile();
        result = result * 59 + ($mobile == null ? 43 : $mobile.hashCode());
        BigDecimal $gender = this.getGender();
        result = result * 59 + ($gender == null ? 43 : ((Object)$gender).hashCode());
        String $cardtype = this.getCardtype();
        result = result * 59 + ($cardtype == null ? 43 : $cardtype.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $rankcode = this.getRankcode();
        result = result * 59 + ($rankcode == null ? 43 : $rankcode.hashCode());
        String $rankname = this.getRankname();
        result = result * 59 + ($rankname == null ? 43 : $rankname.hashCode());
        String $ts = this.getTs();
        result = result * 59 + ($ts == null ? 43 : $ts.hashCode());
        String $dfjg = this.getDfjg();
        result = result * 59 + ($dfjg == null ? 43 : $dfjg.hashCode());
        String $yws = this.getYws();
        result = result * 59 + ($yws == null ? 43 : $yws.hashCode());
        String $xm = this.getXm();
        result = result * 59 + ($xm == null ? 43 : $xm.hashCode());
        return result;
    }

    public String toString() {
        return "NcPersonsDTO(psncode=" + this.getPsncode() + ", psnname=" + this.getPsnname() + ", entrytime=" + this.getEntrytime() + ", leavingdate=" + this.getLeavingdate() + ", deptcode=" + this.getDeptcode() + ", deptname=" + this.getDeptname() + ", orgcode=" + this.getOrgcode() + ", corporationoid=" + this.getCorporationoid() + ", email=" + this.getEmail() + ", mobile=" + this.getMobile() + ", gender=" + this.getGender() + ", cardtype=" + this.getCardtype() + ", status=" + this.getStatus() + ", rankcode=" + this.getRankcode() + ", rankname=" + this.getRankname() + ", ts=" + this.getTs() + ", dfjg=" + this.getDfjg() + ", yws=" + this.getYws() + ", xm=" + this.getXm() + ")";
    }
}

