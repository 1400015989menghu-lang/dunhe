/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.annotation.TableField
 *  com.baomidou.mybatisplus.annotation.TableName
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.nc.dto;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;

@ApiModel(value="com-cornucopia-entity-nc-dto-NcDepartmentDTO")
@TableName(value="V_DEPTV")
public class NcDepartmentDTO
implements Serializable {
    @TableField(value="DEPTCODE")
    @ApiModelProperty(value="")
    private String deptcode;
    @TableField(value="DEPTPK")
    @ApiModelProperty(value="")
    private String deptpk;
    @TableField(value="DEPTNAME")
    @ApiModelProperty(value="")
    private String deptname;
    @TableField(value="PK_ORG")
    @ApiModelProperty(value="")
    private String pkOrg;
    @TableField(value="ORGCODE")
    @ApiModelProperty(value="")
    private String orgcode;
    @TableField(value="ORGNAME")
    @ApiModelProperty(value="")
    private String orgname;
    @TableField(value="PARENTDEPTPK")
    @ApiModelProperty(value="")
    private String parentdeptpk;
    @TableField(value="PARENTDEPTCODE")
    @ApiModelProperty(value="")
    private String parentdeptcode;
    @TableField(value="EMPLOYEEID")
    @ApiModelProperty(value="")
    private String employeeid;
    @TableField(value="STATUS")
    @ApiModelProperty(value="")
    private String status;
    @TableField(value="TS")
    @ApiModelProperty(value="")
    private String ts;
    private static final long serialVersionUID = 1L;

    public String getDeptcode() {
        return this.deptcode;
    }

    public String getDeptpk() {
        return this.deptpk;
    }

    public String getDeptname() {
        return this.deptname;
    }

    public String getPkOrg() {
        return this.pkOrg;
    }

    public String getOrgcode() {
        return this.orgcode;
    }

    public String getOrgname() {
        return this.orgname;
    }

    public String getParentdeptpk() {
        return this.parentdeptpk;
    }

    public String getParentdeptcode() {
        return this.parentdeptcode;
    }

    public String getEmployeeid() {
        return this.employeeid;
    }

    public String getStatus() {
        return this.status;
    }

    public String getTs() {
        return this.ts;
    }

    public void setDeptcode(String deptcode) {
        this.deptcode = deptcode;
    }

    public void setDeptpk(String deptpk) {
        this.deptpk = deptpk;
    }

    public void setDeptname(String deptname) {
        this.deptname = deptname;
    }

    public void setPkOrg(String pkOrg) {
        this.pkOrg = pkOrg;
    }

    public void setOrgcode(String orgcode) {
        this.orgcode = orgcode;
    }

    public void setOrgname(String orgname) {
        this.orgname = orgname;
    }

    public void setParentdeptpk(String parentdeptpk) {
        this.parentdeptpk = parentdeptpk;
    }

    public void setParentdeptcode(String parentdeptcode) {
        this.parentdeptcode = parentdeptcode;
    }

    public void setEmployeeid(String employeeid) {
        this.employeeid = employeeid;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setTs(String ts) {
        this.ts = ts;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof NcDepartmentDTO)) {
            return false;
        }
        NcDepartmentDTO other = (NcDepartmentDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$deptcode = this.getDeptcode();
        String other$deptcode = other.getDeptcode();
        if (this$deptcode == null ? other$deptcode != null : !this$deptcode.equals(other$deptcode)) {
            return false;
        }
        String this$deptpk = this.getDeptpk();
        String other$deptpk = other.getDeptpk();
        if (this$deptpk == null ? other$deptpk != null : !this$deptpk.equals(other$deptpk)) {
            return false;
        }
        String this$deptname = this.getDeptname();
        String other$deptname = other.getDeptname();
        if (this$deptname == null ? other$deptname != null : !this$deptname.equals(other$deptname)) {
            return false;
        }
        String this$pkOrg = this.getPkOrg();
        String other$pkOrg = other.getPkOrg();
        if (this$pkOrg == null ? other$pkOrg != null : !this$pkOrg.equals(other$pkOrg)) {
            return false;
        }
        String this$orgcode = this.getOrgcode();
        String other$orgcode = other.getOrgcode();
        if (this$orgcode == null ? other$orgcode != null : !this$orgcode.equals(other$orgcode)) {
            return false;
        }
        String this$orgname = this.getOrgname();
        String other$orgname = other.getOrgname();
        if (this$orgname == null ? other$orgname != null : !this$orgname.equals(other$orgname)) {
            return false;
        }
        String this$parentdeptpk = this.getParentdeptpk();
        String other$parentdeptpk = other.getParentdeptpk();
        if (this$parentdeptpk == null ? other$parentdeptpk != null : !this$parentdeptpk.equals(other$parentdeptpk)) {
            return false;
        }
        String this$parentdeptcode = this.getParentdeptcode();
        String other$parentdeptcode = other.getParentdeptcode();
        if (this$parentdeptcode == null ? other$parentdeptcode != null : !this$parentdeptcode.equals(other$parentdeptcode)) {
            return false;
        }
        String this$employeeid = this.getEmployeeid();
        String other$employeeid = other.getEmployeeid();
        if (this$employeeid == null ? other$employeeid != null : !this$employeeid.equals(other$employeeid)) {
            return false;
        }
        String this$status = this.getStatus();
        String other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) {
            return false;
        }
        String this$ts = this.getTs();
        String other$ts = other.getTs();
        return !(this$ts == null ? other$ts != null : !this$ts.equals(other$ts));
    }

    protected boolean canEqual(Object other) {
        return other instanceof NcDepartmentDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $deptcode = this.getDeptcode();
        result = result * 59 + ($deptcode == null ? 43 : $deptcode.hashCode());
        String $deptpk = this.getDeptpk();
        result = result * 59 + ($deptpk == null ? 43 : $deptpk.hashCode());
        String $deptname = this.getDeptname();
        result = result * 59 + ($deptname == null ? 43 : $deptname.hashCode());
        String $pkOrg = this.getPkOrg();
        result = result * 59 + ($pkOrg == null ? 43 : $pkOrg.hashCode());
        String $orgcode = this.getOrgcode();
        result = result * 59 + ($orgcode == null ? 43 : $orgcode.hashCode());
        String $orgname = this.getOrgname();
        result = result * 59 + ($orgname == null ? 43 : $orgname.hashCode());
        String $parentdeptpk = this.getParentdeptpk();
        result = result * 59 + ($parentdeptpk == null ? 43 : $parentdeptpk.hashCode());
        String $parentdeptcode = this.getParentdeptcode();
        result = result * 59 + ($parentdeptcode == null ? 43 : $parentdeptcode.hashCode());
        String $employeeid = this.getEmployeeid();
        result = result * 59 + ($employeeid == null ? 43 : $employeeid.hashCode());
        String $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : $status.hashCode());
        String $ts = this.getTs();
        result = result * 59 + ($ts == null ? 43 : $ts.hashCode());
        return result;
    }

    public String toString() {
        return "NcDepartmentDTO(deptcode=" + this.getDeptcode() + ", deptpk=" + this.getDeptpk() + ", deptname=" + this.getDeptname() + ", pkOrg=" + this.getPkOrg() + ", orgcode=" + this.getOrgcode() + ", orgname=" + this.getOrgname() + ", parentdeptpk=" + this.getParentdeptpk() + ", parentdeptcode=" + this.getParentdeptcode() + ", employeeid=" + this.getEmployeeid() + ", status=" + this.getStatus() + ", ts=" + this.getTs() + ")";
    }
}

