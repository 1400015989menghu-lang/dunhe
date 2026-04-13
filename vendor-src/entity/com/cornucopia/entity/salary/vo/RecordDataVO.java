/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.salary.vo;

import com.cornucopia.entity.salary.vo.FieldVO;
import java.util.List;

public class RecordDataVO {
    private String recordId;
    private Boolean editAble;
    List<FieldVO> fields;

    public String getRecordId() {
        return this.recordId;
    }

    public Boolean getEditAble() {
        return this.editAble;
    }

    public List<FieldVO> getFields() {
        return this.fields;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public void setEditAble(Boolean editAble) {
        this.editAble = editAble;
    }

    public void setFields(List<FieldVO> fields) {
        this.fields = fields;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RecordDataVO)) {
            return false;
        }
        RecordDataVO other = (RecordDataVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$editAble = this.getEditAble();
        Boolean other$editAble = other.getEditAble();
        if (this$editAble == null ? other$editAble != null : !((Object)this$editAble).equals(other$editAble)) {
            return false;
        }
        String this$recordId = this.getRecordId();
        String other$recordId = other.getRecordId();
        if (this$recordId == null ? other$recordId != null : !this$recordId.equals(other$recordId)) {
            return false;
        }
        List<FieldVO> this$fields = this.getFields();
        List<FieldVO> other$fields = other.getFields();
        return !(this$fields == null ? other$fields != null : !((Object)this$fields).equals(other$fields));
    }

    protected boolean canEqual(Object other) {
        return other instanceof RecordDataVO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $editAble = this.getEditAble();
        result = result * 59 + ($editAble == null ? 43 : ((Object)$editAble).hashCode());
        String $recordId = this.getRecordId();
        result = result * 59 + ($recordId == null ? 43 : $recordId.hashCode());
        List<FieldVO> $fields = this.getFields();
        result = result * 59 + ($fields == null ? 43 : ((Object)$fields).hashCode());
        return result;
    }

    public String toString() {
        return "RecordDataVO(recordId=" + this.getRecordId() + ", editAble=" + this.getEditAble() + ", fields=" + this.getFields() + ")";
    }
}

