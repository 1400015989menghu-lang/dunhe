/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.cloudhub.dto;

public class CloudHubRoleDefsDTO {
    private String departmentId;
    private String personsId;
    private String hoseDepartmentId;
    private String staffsId;

    public String getDepartmentId() {
        return this.departmentId;
    }

    public String getPersonsId() {
        return this.personsId;
    }

    public String getHoseDepartmentId() {
        return this.hoseDepartmentId;
    }

    public String getStaffsId() {
        return this.staffsId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public void setPersonsId(String personsId) {
        this.personsId = personsId;
    }

    public void setHoseDepartmentId(String hoseDepartmentId) {
        this.hoseDepartmentId = hoseDepartmentId;
    }

    public void setStaffsId(String staffsId) {
        this.staffsId = staffsId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CloudHubRoleDefsDTO)) {
            return false;
        }
        CloudHubRoleDefsDTO other = (CloudHubRoleDefsDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$departmentId = this.getDepartmentId();
        String other$departmentId = other.getDepartmentId();
        if (this$departmentId == null ? other$departmentId != null : !this$departmentId.equals(other$departmentId)) {
            return false;
        }
        String this$personsId = this.getPersonsId();
        String other$personsId = other.getPersonsId();
        if (this$personsId == null ? other$personsId != null : !this$personsId.equals(other$personsId)) {
            return false;
        }
        String this$hoseDepartmentId = this.getHoseDepartmentId();
        String other$hoseDepartmentId = other.getHoseDepartmentId();
        if (this$hoseDepartmentId == null ? other$hoseDepartmentId != null : !this$hoseDepartmentId.equals(other$hoseDepartmentId)) {
            return false;
        }
        String this$staffsId = this.getStaffsId();
        String other$staffsId = other.getStaffsId();
        return !(this$staffsId == null ? other$staffsId != null : !this$staffsId.equals(other$staffsId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CloudHubRoleDefsDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $departmentId = this.getDepartmentId();
        result = result * 59 + ($departmentId == null ? 43 : $departmentId.hashCode());
        String $personsId = this.getPersonsId();
        result = result * 59 + ($personsId == null ? 43 : $personsId.hashCode());
        String $hoseDepartmentId = this.getHoseDepartmentId();
        result = result * 59 + ($hoseDepartmentId == null ? 43 : $hoseDepartmentId.hashCode());
        String $staffsId = this.getStaffsId();
        result = result * 59 + ($staffsId == null ? 43 : $staffsId.hashCode());
        return result;
    }

    public String toString() {
        return "CloudHubRoleDefsDTO(departmentId=" + this.getDepartmentId() + ", personsId=" + this.getPersonsId() + ", hoseDepartmentId=" + this.getHoseDepartmentId() + ", staffsId=" + this.getStaffsId() + ")";
    }
}

