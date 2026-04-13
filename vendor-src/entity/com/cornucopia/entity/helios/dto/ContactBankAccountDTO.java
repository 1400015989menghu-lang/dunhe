/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.helios.dto;

import com.cornucopia.entity.helios.dto.CustomFormValueDTO;
import java.util.List;

public class ContactBankAccountDTO {
    private String bankAccountNo;
    private String bankAccountName;
    private String bankName;
    private String branchName;
    private String isPrimary;
    private Boolean enable;
    private String bankCode;
    private String bankAccountType;
    private String paymentRemark;
    private String companyCode;
    private List<CustomFormValueDTO> customFormValues;
    private String sourceType;

    public String getBankAccountNo() {
        return this.bankAccountNo;
    }

    public String getBankAccountName() {
        return this.bankAccountName;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getBranchName() {
        return this.branchName;
    }

    public String getIsPrimary() {
        return this.isPrimary;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBankAccountType() {
        return this.bankAccountType;
    }

    public String getPaymentRemark() {
        return this.paymentRemark;
    }

    public String getCompanyCode() {
        return this.companyCode;
    }

    public List<CustomFormValueDTO> getCustomFormValues() {
        return this.customFormValues;
    }

    public String getSourceType() {
        return this.sourceType;
    }

    public void setBankAccountNo(String bankAccountNo) {
        this.bankAccountNo = bankAccountNo;
    }

    public void setBankAccountName(String bankAccountName) {
        this.bankAccountName = bankAccountName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public void setIsPrimary(String isPrimary) {
        this.isPrimary = isPrimary;
    }

    public void setEnable(Boolean enable) {
        this.enable = enable;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public void setBankAccountType(String bankAccountType) {
        this.bankAccountType = bankAccountType;
    }

    public void setPaymentRemark(String paymentRemark) {
        this.paymentRemark = paymentRemark;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    public void setCustomFormValues(List<CustomFormValueDTO> customFormValues) {
        this.customFormValues = customFormValues;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ContactBankAccountDTO)) {
            return false;
        }
        ContactBankAccountDTO other = (ContactBankAccountDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$enable = this.getEnable();
        Boolean other$enable = other.getEnable();
        if (this$enable == null ? other$enable != null : !((Object)this$enable).equals(other$enable)) {
            return false;
        }
        String this$bankAccountNo = this.getBankAccountNo();
        String other$bankAccountNo = other.getBankAccountNo();
        if (this$bankAccountNo == null ? other$bankAccountNo != null : !this$bankAccountNo.equals(other$bankAccountNo)) {
            return false;
        }
        String this$bankAccountName = this.getBankAccountName();
        String other$bankAccountName = other.getBankAccountName();
        if (this$bankAccountName == null ? other$bankAccountName != null : !this$bankAccountName.equals(other$bankAccountName)) {
            return false;
        }
        String this$bankName = this.getBankName();
        String other$bankName = other.getBankName();
        if (this$bankName == null ? other$bankName != null : !this$bankName.equals(other$bankName)) {
            return false;
        }
        String this$branchName = this.getBranchName();
        String other$branchName = other.getBranchName();
        if (this$branchName == null ? other$branchName != null : !this$branchName.equals(other$branchName)) {
            return false;
        }
        String this$isPrimary = this.getIsPrimary();
        String other$isPrimary = other.getIsPrimary();
        if (this$isPrimary == null ? other$isPrimary != null : !this$isPrimary.equals(other$isPrimary)) {
            return false;
        }
        String this$bankCode = this.getBankCode();
        String other$bankCode = other.getBankCode();
        if (this$bankCode == null ? other$bankCode != null : !this$bankCode.equals(other$bankCode)) {
            return false;
        }
        String this$bankAccountType = this.getBankAccountType();
        String other$bankAccountType = other.getBankAccountType();
        if (this$bankAccountType == null ? other$bankAccountType != null : !this$bankAccountType.equals(other$bankAccountType)) {
            return false;
        }
        String this$paymentRemark = this.getPaymentRemark();
        String other$paymentRemark = other.getPaymentRemark();
        if (this$paymentRemark == null ? other$paymentRemark != null : !this$paymentRemark.equals(other$paymentRemark)) {
            return false;
        }
        String this$companyCode = this.getCompanyCode();
        String other$companyCode = other.getCompanyCode();
        if (this$companyCode == null ? other$companyCode != null : !this$companyCode.equals(other$companyCode)) {
            return false;
        }
        List<CustomFormValueDTO> this$customFormValues = this.getCustomFormValues();
        List<CustomFormValueDTO> other$customFormValues = other.getCustomFormValues();
        if (this$customFormValues == null ? other$customFormValues != null : !((Object)this$customFormValues).equals(other$customFormValues)) {
            return false;
        }
        String this$sourceType = this.getSourceType();
        String other$sourceType = other.getSourceType();
        return !(this$sourceType == null ? other$sourceType != null : !this$sourceType.equals(other$sourceType));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ContactBankAccountDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $enable = this.getEnable();
        result = result * 59 + ($enable == null ? 43 : ((Object)$enable).hashCode());
        String $bankAccountNo = this.getBankAccountNo();
        result = result * 59 + ($bankAccountNo == null ? 43 : $bankAccountNo.hashCode());
        String $bankAccountName = this.getBankAccountName();
        result = result * 59 + ($bankAccountName == null ? 43 : $bankAccountName.hashCode());
        String $bankName = this.getBankName();
        result = result * 59 + ($bankName == null ? 43 : $bankName.hashCode());
        String $branchName = this.getBranchName();
        result = result * 59 + ($branchName == null ? 43 : $branchName.hashCode());
        String $isPrimary = this.getIsPrimary();
        result = result * 59 + ($isPrimary == null ? 43 : $isPrimary.hashCode());
        String $bankCode = this.getBankCode();
        result = result * 59 + ($bankCode == null ? 43 : $bankCode.hashCode());
        String $bankAccountType = this.getBankAccountType();
        result = result * 59 + ($bankAccountType == null ? 43 : $bankAccountType.hashCode());
        String $paymentRemark = this.getPaymentRemark();
        result = result * 59 + ($paymentRemark == null ? 43 : $paymentRemark.hashCode());
        String $companyCode = this.getCompanyCode();
        result = result * 59 + ($companyCode == null ? 43 : $companyCode.hashCode());
        List<CustomFormValueDTO> $customFormValues = this.getCustomFormValues();
        result = result * 59 + ($customFormValues == null ? 43 : ((Object)$customFormValues).hashCode());
        String $sourceType = this.getSourceType();
        result = result * 59 + ($sourceType == null ? 43 : $sourceType.hashCode());
        return result;
    }

    public String toString() {
        return "ContactBankAccountDTO(bankAccountNo=" + this.getBankAccountNo() + ", bankAccountName=" + this.getBankAccountName() + ", bankName=" + this.getBankName() + ", branchName=" + this.getBranchName() + ", isPrimary=" + this.getIsPrimary() + ", enable=" + this.getEnable() + ", bankCode=" + this.getBankCode() + ", bankAccountType=" + this.getBankAccountType() + ", paymentRemark=" + this.getPaymentRemark() + ", companyCode=" + this.getCompanyCode() + ", customFormValues=" + this.getCustomFormValues() + ", sourceType=" + this.getSourceType() + ")";
    }
}

