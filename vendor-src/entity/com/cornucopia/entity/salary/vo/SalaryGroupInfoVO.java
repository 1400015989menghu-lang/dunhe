/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.salary.vo;

import com.cornucopia.entity.salary.vo.RecordDataVO;
import java.util.List;

public class SalaryGroupInfoVO {
    private String employeeId;
    private List<RecordDataVO> recordDataList;

    public String getEmployeeId() {
        return this.employeeId;
    }

    public List<RecordDataVO> getRecordDataList() {
        return this.recordDataList;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public void setRecordDataList(List<RecordDataVO> recordDataList) {
        this.recordDataList = recordDataList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SalaryGroupInfoVO)) {
            return false;
        }
        SalaryGroupInfoVO other = (SalaryGroupInfoVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$employeeId = this.getEmployeeId();
        String other$employeeId = other.getEmployeeId();
        if (this$employeeId == null ? other$employeeId != null : !this$employeeId.equals(other$employeeId)) {
            return false;
        }
        List<RecordDataVO> this$recordDataList = this.getRecordDataList();
        List<RecordDataVO> other$recordDataList = other.getRecordDataList();
        return !(this$recordDataList == null ? other$recordDataList != null : !((Object)this$recordDataList).equals(other$recordDataList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SalaryGroupInfoVO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $employeeId = this.getEmployeeId();
        result = result * 59 + ($employeeId == null ? 43 : $employeeId.hashCode());
        List<RecordDataVO> $recordDataList = this.getRecordDataList();
        result = result * 59 + ($recordDataList == null ? 43 : ((Object)$recordDataList).hashCode());
        return result;
    }

    public String toString() {
        return "SalaryGroupInfoVO(employeeId=" + this.getEmployeeId() + ", recordDataList=" + this.getRecordDataList() + ")";
    }
}

