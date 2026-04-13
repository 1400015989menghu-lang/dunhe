/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.salary.vo;

public class CreatePendingParamsVO {
    private String name;
    private String mobile;
    private String email;
    private String entryDate;
    private Integer hireType;
    private Integer laborType;
    private String departmentId;
    private String jobId;
    private Integer sendEmail;
    private Long timestamp;

    public String getName() {
        return this.name;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getEmail() {
        return this.email;
    }

    public String getEntryDate() {
        return this.entryDate;
    }

    public Integer getHireType() {
        return this.hireType;
    }

    public Integer getLaborType() {
        return this.laborType;
    }

    public String getDepartmentId() {
        return this.departmentId;
    }

    public String getJobId() {
        return this.jobId;
    }

    public Integer getSendEmail() {
        return this.sendEmail;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setEntryDate(String entryDate) {
        this.entryDate = entryDate;
    }

    public void setHireType(Integer hireType) {
        this.hireType = hireType;
    }

    public void setLaborType(Integer laborType) {
        this.laborType = laborType;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public void setSendEmail(Integer sendEmail) {
        this.sendEmail = sendEmail;
    }

    public void setTimestamp(Long timestamp) {
        this.timestamp = timestamp;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CreatePendingParamsVO)) {
            return false;
        }
        CreatePendingParamsVO other = (CreatePendingParamsVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$hireType = this.getHireType();
        Integer other$hireType = other.getHireType();
        if (this$hireType == null ? other$hireType != null : !((Object)this$hireType).equals(other$hireType)) {
            return false;
        }
        Integer this$laborType = this.getLaborType();
        Integer other$laborType = other.getLaborType();
        if (this$laborType == null ? other$laborType != null : !((Object)this$laborType).equals(other$laborType)) {
            return false;
        }
        Integer this$sendEmail = this.getSendEmail();
        Integer other$sendEmail = other.getSendEmail();
        if (this$sendEmail == null ? other$sendEmail != null : !((Object)this$sendEmail).equals(other$sendEmail)) {
            return false;
        }
        Long this$timestamp = this.getTimestamp();
        Long other$timestamp = other.getTimestamp();
        if (this$timestamp == null ? other$timestamp != null : !((Object)this$timestamp).equals(other$timestamp)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$mobile = this.getMobile();
        String other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$entryDate = this.getEntryDate();
        String other$entryDate = other.getEntryDate();
        if (this$entryDate == null ? other$entryDate != null : !this$entryDate.equals(other$entryDate)) {
            return false;
        }
        String this$departmentId = this.getDepartmentId();
        String other$departmentId = other.getDepartmentId();
        if (this$departmentId == null ? other$departmentId != null : !this$departmentId.equals(other$departmentId)) {
            return false;
        }
        String this$jobId = this.getJobId();
        String other$jobId = other.getJobId();
        return !(this$jobId == null ? other$jobId != null : !this$jobId.equals(other$jobId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CreatePendingParamsVO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $hireType = this.getHireType();
        result = result * 59 + ($hireType == null ? 43 : ((Object)$hireType).hashCode());
        Integer $laborType = this.getLaborType();
        result = result * 59 + ($laborType == null ? 43 : ((Object)$laborType).hashCode());
        Integer $sendEmail = this.getSendEmail();
        result = result * 59 + ($sendEmail == null ? 43 : ((Object)$sendEmail).hashCode());
        Long $timestamp = this.getTimestamp();
        result = result * 59 + ($timestamp == null ? 43 : ((Object)$timestamp).hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $mobile = this.getMobile();
        result = result * 59 + ($mobile == null ? 43 : $mobile.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $entryDate = this.getEntryDate();
        result = result * 59 + ($entryDate == null ? 43 : $entryDate.hashCode());
        String $departmentId = this.getDepartmentId();
        result = result * 59 + ($departmentId == null ? 43 : $departmentId.hashCode());
        String $jobId = this.getJobId();
        result = result * 59 + ($jobId == null ? 43 : $jobId.hashCode());
        return result;
    }

    public String toString() {
        return "CreatePendingParamsVO(name=" + this.getName() + ", mobile=" + this.getMobile() + ", email=" + this.getEmail() + ", entryDate=" + this.getEntryDate() + ", hireType=" + this.getHireType() + ", laborType=" + this.getLaborType() + ", departmentId=" + this.getDepartmentId() + ", jobId=" + this.getJobId() + ", sendEmail=" + this.getSendEmail() + ", timestamp=" + this.getTimestamp() + ")";
    }
}

