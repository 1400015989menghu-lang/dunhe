/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.salary.vo;

public class FieldVO {
    private String fieldId;
    private String fieldIdName;
    private String fieldValue;
    private String fieldValueName;

    public String getFieldId() {
        return this.fieldId;
    }

    public String getFieldIdName() {
        return this.fieldIdName;
    }

    public String getFieldValue() {
        return this.fieldValue;
    }

    public String getFieldValueName() {
        return this.fieldValueName;
    }

    public void setFieldId(String fieldId) {
        this.fieldId = fieldId;
    }

    public void setFieldIdName(String fieldIdName) {
        this.fieldIdName = fieldIdName;
    }

    public void setFieldValue(String fieldValue) {
        this.fieldValue = fieldValue;
    }

    public void setFieldValueName(String fieldValueName) {
        this.fieldValueName = fieldValueName;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof FieldVO)) {
            return false;
        }
        FieldVO other = (FieldVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$fieldId = this.getFieldId();
        String other$fieldId = other.getFieldId();
        if (this$fieldId == null ? other$fieldId != null : !this$fieldId.equals(other$fieldId)) {
            return false;
        }
        String this$fieldIdName = this.getFieldIdName();
        String other$fieldIdName = other.getFieldIdName();
        if (this$fieldIdName == null ? other$fieldIdName != null : !this$fieldIdName.equals(other$fieldIdName)) {
            return false;
        }
        String this$fieldValue = this.getFieldValue();
        String other$fieldValue = other.getFieldValue();
        if (this$fieldValue == null ? other$fieldValue != null : !this$fieldValue.equals(other$fieldValue)) {
            return false;
        }
        String this$fieldValueName = this.getFieldValueName();
        String other$fieldValueName = other.getFieldValueName();
        return !(this$fieldValueName == null ? other$fieldValueName != null : !this$fieldValueName.equals(other$fieldValueName));
    }

    protected boolean canEqual(Object other) {
        return other instanceof FieldVO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $fieldId = this.getFieldId();
        result = result * 59 + ($fieldId == null ? 43 : $fieldId.hashCode());
        String $fieldIdName = this.getFieldIdName();
        result = result * 59 + ($fieldIdName == null ? 43 : $fieldIdName.hashCode());
        String $fieldValue = this.getFieldValue();
        result = result * 59 + ($fieldValue == null ? 43 : $fieldValue.hashCode());
        String $fieldValueName = this.getFieldValueName();
        result = result * 59 + ($fieldValueName == null ? 43 : $fieldValueName.hashCode());
        return result;
    }

    public String toString() {
        return "FieldVO(fieldId=" + this.getFieldId() + ", fieldIdName=" + this.getFieldIdName() + ", fieldValue=" + this.getFieldValue() + ", fieldValueName=" + this.getFieldValueName() + ")";
    }
}

