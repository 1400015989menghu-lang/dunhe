/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.salary.po;

import java.util.List;

public class SalaryJobDictionary {
    private String jobId;
    private String parentId;
    private Integer type;
    private String name;
    private String code;
    private String remark;
    private String introduction;
    private List<String> departmentIds;
    private Integer addtime;
    private Integer modtime;

    public String getJobId() {
        return this.jobId;
    }

    public String getParentId() {
        return this.parentId;
    }

    public Integer getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public String getCode() {
        return this.code;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getIntroduction() {
        return this.introduction;
    }

    public List<String> getDepartmentIds() {
        return this.departmentIds;
    }

    public Integer getAddtime() {
        return this.addtime;
    }

    public Integer getModtime() {
        return this.modtime;
    }

    public void setJobId(String jobId) {
        this.jobId = jobId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setIntroduction(String introduction) {
        this.introduction = introduction;
    }

    public void setDepartmentIds(List<String> departmentIds) {
        this.departmentIds = departmentIds;
    }

    public void setAddtime(Integer addtime) {
        this.addtime = addtime;
    }

    public void setModtime(Integer modtime) {
        this.modtime = modtime;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SalaryJobDictionary)) {
            return false;
        }
        SalaryJobDictionary other = (SalaryJobDictionary)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)this$type).equals(other$type)) {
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
        String this$jobId = this.getJobId();
        String other$jobId = other.getJobId();
        if (this$jobId == null ? other$jobId != null : !this$jobId.equals(other$jobId)) {
            return false;
        }
        String this$parentId = this.getParentId();
        String other$parentId = other.getParentId();
        if (this$parentId == null ? other$parentId != null : !this$parentId.equals(other$parentId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$remark = this.getRemark();
        String other$remark = other.getRemark();
        if (this$remark == null ? other$remark != null : !this$remark.equals(other$remark)) {
            return false;
        }
        String this$introduction = this.getIntroduction();
        String other$introduction = other.getIntroduction();
        if (this$introduction == null ? other$introduction != null : !this$introduction.equals(other$introduction)) {
            return false;
        }
        List<String> this$departmentIds = this.getDepartmentIds();
        List<String> other$departmentIds = other.getDepartmentIds();
        return !(this$departmentIds == null ? other$departmentIds != null : !((Object)this$departmentIds).equals(other$departmentIds));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SalaryJobDictionary;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        Integer $addtime = this.getAddtime();
        result = result * 59 + ($addtime == null ? 43 : ((Object)$addtime).hashCode());
        Integer $modtime = this.getModtime();
        result = result * 59 + ($modtime == null ? 43 : ((Object)$modtime).hashCode());
        String $jobId = this.getJobId();
        result = result * 59 + ($jobId == null ? 43 : $jobId.hashCode());
        String $parentId = this.getParentId();
        result = result * 59 + ($parentId == null ? 43 : $parentId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $remark = this.getRemark();
        result = result * 59 + ($remark == null ? 43 : $remark.hashCode());
        String $introduction = this.getIntroduction();
        result = result * 59 + ($introduction == null ? 43 : $introduction.hashCode());
        List<String> $departmentIds = this.getDepartmentIds();
        result = result * 59 + ($departmentIds == null ? 43 : ((Object)$departmentIds).hashCode());
        return result;
    }

    public String toString() {
        return "SalaryJobDictionary(jobId=" + this.getJobId() + ", parentId=" + this.getParentId() + ", type=" + this.getType() + ", name=" + this.getName() + ", code=" + this.getCode() + ", remark=" + this.getRemark() + ", introduction=" + this.getIntroduction() + ", departmentIds=" + this.getDepartmentIds() + ", addtime=" + this.getAddtime() + ", modtime=" + this.getModtime() + ")";
    }
}

