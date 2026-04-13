/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.cloudhub.dto;

public class CloudHubDepartmentDTO {
    private String id;
    private String parentId;
    private String name;
    private Integer weights;
    private String department;
    private String changeType;

    public String getId() {
        return this.id;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getName() {
        return this.name;
    }

    public Integer getWeights() {
        return this.weights;
    }

    public String getDepartment() {
        return this.department;
    }

    public String getChangeType() {
        return this.changeType;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeights(Integer weights) {
        this.weights = weights;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setChangeType(String changeType) {
        this.changeType = changeType;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CloudHubDepartmentDTO)) {
            return false;
        }
        CloudHubDepartmentDTO other = (CloudHubDepartmentDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$weights = this.getWeights();
        Integer other$weights = other.getWeights();
        if (this$weights == null ? other$weights != null : !((Object)this$weights).equals(other$weights)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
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
        String this$department = this.getDepartment();
        String other$department = other.getDepartment();
        if (this$department == null ? other$department != null : !this$department.equals(other$department)) {
            return false;
        }
        String this$changeType = this.getChangeType();
        String other$changeType = other.getChangeType();
        return !(this$changeType == null ? other$changeType != null : !this$changeType.equals(other$changeType));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CloudHubDepartmentDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $weights = this.getWeights();
        result = result * 59 + ($weights == null ? 43 : ((Object)$weights).hashCode());
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $parentId = this.getParentId();
        result = result * 59 + ($parentId == null ? 43 : $parentId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $department = this.getDepartment();
        result = result * 59 + ($department == null ? 43 : $department.hashCode());
        String $changeType = this.getChangeType();
        result = result * 59 + ($changeType == null ? 43 : $changeType.hashCode());
        return result;
    }

    public String toString() {
        return "CloudHubDepartmentDTO(id=" + this.getId() + ", parentId=" + this.getParentId() + ", name=" + this.getName() + ", weights=" + this.getWeights() + ", department=" + this.getDepartment() + ", changeType=" + this.getChangeType() + ")";
    }
}

