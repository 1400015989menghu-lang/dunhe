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

@ApiModel(value="t_salary_job_header")
@TableName(value="t_salary_job_header")
public class SalaryJobHeader
implements Serializable {
    @TableId(value="job_id", type=IdType.INPUT)
    @ApiModelProperty(value="\u5c97\u4f4did")
    private String jobId;
    @TableField(value="job_name")
    @ApiModelProperty(value="\u5c97\u4f4d\u540d\u79f0")
    private String jobName;
    @TableField(value="job_code")
    @ApiModelProperty(value="\u5c97\u4f4d\u7f16\u7801")
    private String jobCode;
    @TableField(value="addtime")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Integer addtime;
    @TableField(value="modtime")
    @ApiModelProperty(value="\u4fee\u6539\u65f6\u95f4")
    private Integer modtime;
    @TableField(value="is_need_disable")
    @ApiModelProperty(value="\u662f\u5426\u9700\u8981\u7981\u7528")
    private Boolean isNeedDisable;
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
    @ApiModelProperty(value="\u903b\u8f91\u5220\u9664token")
    private Long ukToken;
    private static final long serialVersionUID = 1L;

    public String getJobId() {
        return this.jobId;
    }

    public String getJobName() {
        return this.jobName;
    }

    public String getJobCode() {
        return this.jobCode;
    }

    public Integer getAddtime() {
        return this.addtime;
    }

    public Integer getModtime() {
        return this.modtime;
    }

    public Boolean getIsNeedDisable() {
        return this.isNeedDisable;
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

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public void setJobCode(String jobCode) {
        this.jobCode = jobCode;
    }

    public void setAddtime(Integer addtime) {
        this.addtime = addtime;
    }

    public void setModtime(Integer modtime) {
        this.modtime = modtime;
    }

    public void setIsNeedDisable(Boolean isNeedDisable) {
        this.isNeedDisable = isNeedDisable;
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
        if (!(o instanceof SalaryJobHeader)) {
            return false;
        }
        SalaryJobHeader other = (SalaryJobHeader)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$addtime = this.getAddtime();
        Integer other$addtime = other.getAddtime();
        if (this$addtime == null ? other$addtime != null : !((Object)this$addtime).equals(other$addtime)) {
            return false;
        }
        Integer this$modtime = this.getModtime();
        Integer other$modtime = other.getModtime();
        if (this$modtime == null ? other$modtime != null : !((Object)this$modtime).equals(other$modtime)) {
            return false;
        }
        Boolean this$isNeedDisable = this.getIsNeedDisable();
        Boolean other$isNeedDisable = other.getIsNeedDisable();
        if (this$isNeedDisable == null ? other$isNeedDisable != null : !((Object)this$isNeedDisable).equals(other$isNeedDisable)) {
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
        String this$jobId = this.getJobId();
        String other$jobId = other.getJobId();
        if (this$jobId == null ? other$jobId != null : !this$jobId.equals(other$jobId)) {
            return false;
        }
        String this$jobName = this.getJobName();
        String other$jobName = other.getJobName();
        if (this$jobName == null ? other$jobName != null : !this$jobName.equals(other$jobName)) {
            return false;
        }
        String this$jobCode = this.getJobCode();
        String other$jobCode = other.getJobCode();
        if (this$jobCode == null ? other$jobCode != null : !this$jobCode.equals(other$jobCode)) {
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
        return other instanceof SalaryJobHeader;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $addtime = this.getAddtime();
        result = result * 59 + ($addtime == null ? 43 : ((Object)$addtime).hashCode());
        Integer $modtime = this.getModtime();
        result = result * 59 + ($modtime == null ? 43 : ((Object)$modtime).hashCode());
        Boolean $isNeedDisable = this.getIsNeedDisable();
        result = result * 59 + ($isNeedDisable == null ? 43 : ((Object)$isNeedDisable).hashCode());
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        Long $ukToken = this.getUkToken();
        result = result * 59 + ($ukToken == null ? 43 : ((Object)$ukToken).hashCode());
        String $jobId = this.getJobId();
        result = result * 59 + ($jobId == null ? 43 : $jobId.hashCode());
        String $jobName = this.getJobName();
        result = result * 59 + ($jobName == null ? 43 : $jobName.hashCode());
        String $jobCode = this.getJobCode();
        result = result * 59 + ($jobCode == null ? 43 : $jobCode.hashCode());
        Date $gmtCreate = this.getGmtCreate();
        result = result * 59 + ($gmtCreate == null ? 43 : ((Object)$gmtCreate).hashCode());
        Date $gmtModified = this.getGmtModified();
        result = result * 59 + ($gmtModified == null ? 43 : ((Object)$gmtModified).hashCode());
        return result;
    }

    public String toString() {
        return "SalaryJobHeader(jobId=" + this.getJobId() + ", jobName=" + this.getJobName() + ", jobCode=" + this.getJobCode() + ", addtime=" + this.getAddtime() + ", modtime=" + this.getModtime() + ", isNeedDisable=" + this.getIsNeedDisable() + ", gmtCreate=" + this.getGmtCreate() + ", gmtModified=" + this.getGmtModified() + ", isDeleted=" + this.getIsDeleted() + ", ukToken=" + this.getUkToken() + ")";
    }
}

