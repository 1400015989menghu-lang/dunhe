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
package com.cornucopia.entity.moka;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="t_moka_candidate_message")
@TableName(value="t_moka_candidate_message")
public class MokaCandidateMessage
implements Serializable {
    @TableId(value="candidateId", type=IdType.INPUT)
    @ApiModelProperty(value="\u5019\u9009\u4eba\u5728Moka\u4e2d\u7684\u552f\u4e00id")
    private Integer candidateid;
    @TableField(value="applicationId")
    @ApiModelProperty(value="\u5019\u9009\u4eba\u8be5\u7533\u8bf7\u5728Moka\u4e2d\u7684\u552f\u4e00id")
    private Integer applicationid;
    @TableField(value="`name`")
    @ApiModelProperty(value="\u59d3\u540d")
    private String name;
    @TableField(value="phone")
    @ApiModelProperty(value="\u7535\u8bdd")
    private String phone;
    @TableField(value="email")
    @ApiModelProperty(value="\u90ae\u7bb1")
    private String email;
    @TableField(value="checkinDate")
    @ApiModelProperty(value="\u9884\u8ba1\u5165\u804c\u65f6\u95f4")
    private String checkindate;
    @TableField(value="departmentCode")
    @ApiModelProperty(value="\u90e8\u95e8\u7f16\u7801")
    private String departmentcode;
    @TableField(value="companyName")
    @ApiModelProperty(value="\u516c\u53f8\u540d\u79f0")
    private String companyName;
    @TableField(value="syncState")
    @ApiModelProperty(value="\u540c\u6b65\u72b6\u6001")
    private Integer syncstate;
    @TableField(value="createTime")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date createtime;
    @TableField(value="updateTime")
    @ApiModelProperty(value="\u66f4\u65b0\u65f6\u95f4")
    private Date updatetime;
    @TableField(value="is_deleted")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Boolean isDeleted;
    private static final long serialVersionUID = 1L;
    public static final String COL_CANDIDATEID = "candidateId";
    public static final String COL_APPLICATIONID = "applicationId";
    public static final String COL_NAME = "name";
    public static final String COL_PHONE = "phone";
    public static final String COL_EMAIL = "email";
    public static final String COL_CHECKINDATE = "checkinDate";
    public static final String COL_DEPARTMENTCODE = "departmentCode";
    public static final String COL_SYNCSTATE = "syncState";
    public static final String COL_CREATETIME = "createTime";
    public static final String COL_UPDATETIME = "updateTime";
    public static final String COL_IS_DELETED = "is_deleted";

    public Integer getCandidateid() {
        return this.candidateid;
    }

    public Integer getApplicationid() {
        return this.applicationid;
    }

    public String getName() {
        return this.name;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getEmail() {
        return this.email;
    }

    public String getCheckindate() {
        return this.checkindate;
    }

    public String getDepartmentcode() {
        return this.departmentcode;
    }

    public String getCompanyName() {
        return this.companyName;
    }

    public Integer getSyncstate() {
        return this.syncstate;
    }

    public Date getCreatetime() {
        return this.createtime;
    }

    public Date getUpdatetime() {
        return this.updatetime;
    }

    public Boolean getIsDeleted() {
        return this.isDeleted;
    }

    public void setCandidateid(Integer candidateid) {
        this.candidateid = candidateid;
    }

    public void setApplicationid(Integer applicationid) {
        this.applicationid = applicationid;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCheckindate(String checkindate) {
        this.checkindate = checkindate;
    }

    public void setDepartmentcode(String departmentcode) {
        this.departmentcode = departmentcode;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setSyncstate(Integer syncstate) {
        this.syncstate = syncstate;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MokaCandidateMessage)) {
            return false;
        }
        MokaCandidateMessage other = (MokaCandidateMessage)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$candidateid = this.getCandidateid();
        Integer other$candidateid = other.getCandidateid();
        if (this$candidateid == null ? other$candidateid != null : !((Object)this$candidateid).equals(other$candidateid)) {
            return false;
        }
        Integer this$applicationid = this.getApplicationid();
        Integer other$applicationid = other.getApplicationid();
        if (this$applicationid == null ? other$applicationid != null : !((Object)this$applicationid).equals(other$applicationid)) {
            return false;
        }
        Integer this$syncstate = this.getSyncstate();
        Integer other$syncstate = other.getSyncstate();
        if (this$syncstate == null ? other$syncstate != null : !((Object)this$syncstate).equals(other$syncstate)) {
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
        String this$phone = this.getPhone();
        String other$phone = other.getPhone();
        if (this$phone == null ? other$phone != null : !this$phone.equals(other$phone)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$checkindate = this.getCheckindate();
        String other$checkindate = other.getCheckindate();
        if (this$checkindate == null ? other$checkindate != null : !this$checkindate.equals(other$checkindate)) {
            return false;
        }
        String this$departmentcode = this.getDepartmentcode();
        String other$departmentcode = other.getDepartmentcode();
        if (this$departmentcode == null ? other$departmentcode != null : !this$departmentcode.equals(other$departmentcode)) {
            return false;
        }
        String this$companyName = this.getCompanyName();
        String other$companyName = other.getCompanyName();
        if (this$companyName == null ? other$companyName != null : !this$companyName.equals(other$companyName)) {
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
        return other instanceof MokaCandidateMessage;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $candidateid = this.getCandidateid();
        result = result * 59 + ($candidateid == null ? 43 : ((Object)$candidateid).hashCode());
        Integer $applicationid = this.getApplicationid();
        result = result * 59 + ($applicationid == null ? 43 : ((Object)$applicationid).hashCode());
        Integer $syncstate = this.getSyncstate();
        result = result * 59 + ($syncstate == null ? 43 : ((Object)$syncstate).hashCode());
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $phone = this.getPhone();
        result = result * 59 + ($phone == null ? 43 : $phone.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $checkindate = this.getCheckindate();
        result = result * 59 + ($checkindate == null ? 43 : $checkindate.hashCode());
        String $departmentcode = this.getDepartmentcode();
        result = result * 59 + ($departmentcode == null ? 43 : $departmentcode.hashCode());
        String $companyName = this.getCompanyName();
        result = result * 59 + ($companyName == null ? 43 : $companyName.hashCode());
        Date $createtime = this.getCreatetime();
        result = result * 59 + ($createtime == null ? 43 : ((Object)$createtime).hashCode());
        Date $updatetime = this.getUpdatetime();
        result = result * 59 + ($updatetime == null ? 43 : ((Object)$updatetime).hashCode());
        return result;
    }

    public String toString() {
        return "MokaCandidateMessage(candidateid=" + this.getCandidateid() + ", applicationid=" + this.getApplicationid() + ", name=" + this.getName() + ", phone=" + this.getPhone() + ", email=" + this.getEmail() + ", checkindate=" + this.getCheckindate() + ", departmentcode=" + this.getDepartmentcode() + ", companyName=" + this.getCompanyName() + ", syncstate=" + this.getSyncstate() + ", createtime=" + this.getCreatetime() + ", updatetime=" + this.getUpdatetime() + ", isDeleted=" + this.getIsDeleted() + ")";
    }
}

