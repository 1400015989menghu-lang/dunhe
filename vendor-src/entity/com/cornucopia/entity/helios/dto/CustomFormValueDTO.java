/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.helios.dto;

public class CustomFormValueDTO {
    private String fieldOID;
    private String value;
    private String fieldCode;

    public String getFieldOID() {
        return this.fieldOID;
    }

    public String getValue() {
        return this.value;
    }

    public String getFieldCode() {
        return this.fieldCode;
    }

    public void setFieldOID(String fieldOID) {
        this.fieldOID = fieldOID;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public void setFieldCode(String fieldCode) {
        this.fieldCode = fieldCode;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CustomFormValueDTO)) {
            return false;
        }
        CustomFormValueDTO other = (CustomFormValueDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$fieldOID = this.getFieldOID();
        String other$fieldOID = other.getFieldOID();
        if (this$fieldOID == null ? other$fieldOID != null : !this$fieldOID.equals(other$fieldOID)) {
            return false;
        }
        String this$value = this.getValue();
        String other$value = other.getValue();
        if (this$value == null ? other$value != null : !this$value.equals(other$value)) {
            return false;
        }
        String this$fieldCode = this.getFieldCode();
        String other$fieldCode = other.getFieldCode();
        return !(this$fieldCode == null ? other$fieldCode != null : !this$fieldCode.equals(other$fieldCode));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CustomFormValueDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $fieldOID = this.getFieldOID();
        result = result * 59 + ($fieldOID == null ? 43 : $fieldOID.hashCode());
        String $value = this.getValue();
        result = result * 59 + ($value == null ? 43 : $value.hashCode());
        String $fieldCode = this.getFieldCode();
        result = result * 59 + ($fieldCode == null ? 43 : $fieldCode.hashCode());
        return result;
    }

    public String toString() {
        return "CustomFormValueDTO(fieldOID=" + this.getFieldOID() + ", value=" + this.getValue() + ", fieldCode=" + this.getFieldCode() + ")";
    }
}

