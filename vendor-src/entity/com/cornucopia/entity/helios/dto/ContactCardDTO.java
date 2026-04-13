/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.helios.dto;

public class ContactCardDTO {
    private String cardExpiredTime;
    private String cardNo;
    private String cardType;
    private String cardTypeName;
    private String concatCardOID;
    private Boolean enable;
    private String firstName;
    private String lastName;
    private String nationalityCode;

    public String getCardExpiredTime() {
        return this.cardExpiredTime;
    }

    public String getCardNo() {
        return this.cardNo;
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getCardTypeName() {
        return this.cardTypeName;
    }

    public String getConcatCardOID() {
        return this.concatCardOID;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getNationalityCode() {
        return this.nationalityCode;
    }

    public void setCardExpiredTime(String cardExpiredTime) {
        this.cardExpiredTime = cardExpiredTime;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    public void setCardTypeName(String cardTypeName) {
        this.cardTypeName = cardTypeName;
    }

    public void setConcatCardOID(String concatCardOID) {
        this.concatCardOID = concatCardOID;
    }

    public void setEnable(Boolean enable) {
        this.enable = enable;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setNationalityCode(String nationalityCode) {
        this.nationalityCode = nationalityCode;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ContactCardDTO)) {
            return false;
        }
        ContactCardDTO other = (ContactCardDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$enable = this.getEnable();
        Boolean other$enable = other.getEnable();
        if (this$enable == null ? other$enable != null : !((Object)this$enable).equals(other$enable)) {
            return false;
        }
        String this$cardExpiredTime = this.getCardExpiredTime();
        String other$cardExpiredTime = other.getCardExpiredTime();
        if (this$cardExpiredTime == null ? other$cardExpiredTime != null : !this$cardExpiredTime.equals(other$cardExpiredTime)) {
            return false;
        }
        String this$cardNo = this.getCardNo();
        String other$cardNo = other.getCardNo();
        if (this$cardNo == null ? other$cardNo != null : !this$cardNo.equals(other$cardNo)) {
            return false;
        }
        String this$cardType = this.getCardType();
        String other$cardType = other.getCardType();
        if (this$cardType == null ? other$cardType != null : !this$cardType.equals(other$cardType)) {
            return false;
        }
        String this$cardTypeName = this.getCardTypeName();
        String other$cardTypeName = other.getCardTypeName();
        if (this$cardTypeName == null ? other$cardTypeName != null : !this$cardTypeName.equals(other$cardTypeName)) {
            return false;
        }
        String this$concatCardOID = this.getConcatCardOID();
        String other$concatCardOID = other.getConcatCardOID();
        if (this$concatCardOID == null ? other$concatCardOID != null : !this$concatCardOID.equals(other$concatCardOID)) {
            return false;
        }
        String this$firstName = this.getFirstName();
        String other$firstName = other.getFirstName();
        if (this$firstName == null ? other$firstName != null : !this$firstName.equals(other$firstName)) {
            return false;
        }
        String this$lastName = this.getLastName();
        String other$lastName = other.getLastName();
        if (this$lastName == null ? other$lastName != null : !this$lastName.equals(other$lastName)) {
            return false;
        }
        String this$nationalityCode = this.getNationalityCode();
        String other$nationalityCode = other.getNationalityCode();
        return !(this$nationalityCode == null ? other$nationalityCode != null : !this$nationalityCode.equals(other$nationalityCode));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ContactCardDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $enable = this.getEnable();
        result = result * 59 + ($enable == null ? 43 : ((Object)$enable).hashCode());
        String $cardExpiredTime = this.getCardExpiredTime();
        result = result * 59 + ($cardExpiredTime == null ? 43 : $cardExpiredTime.hashCode());
        String $cardNo = this.getCardNo();
        result = result * 59 + ($cardNo == null ? 43 : $cardNo.hashCode());
        String $cardType = this.getCardType();
        result = result * 59 + ($cardType == null ? 43 : $cardType.hashCode());
        String $cardTypeName = this.getCardTypeName();
        result = result * 59 + ($cardTypeName == null ? 43 : $cardTypeName.hashCode());
        String $concatCardOID = this.getConcatCardOID();
        result = result * 59 + ($concatCardOID == null ? 43 : $concatCardOID.hashCode());
        String $firstName = this.getFirstName();
        result = result * 59 + ($firstName == null ? 43 : $firstName.hashCode());
        String $lastName = this.getLastName();
        result = result * 59 + ($lastName == null ? 43 : $lastName.hashCode());
        String $nationalityCode = this.getNationalityCode();
        result = result * 59 + ($nationalityCode == null ? 43 : $nationalityCode.hashCode());
        return result;
    }

    public String toString() {
        return "ContactCardDTO(cardExpiredTime=" + this.getCardExpiredTime() + ", cardNo=" + this.getCardNo() + ", cardType=" + this.getCardType() + ", cardTypeName=" + this.getCardTypeName() + ", concatCardOID=" + this.getConcatCardOID() + ", enable=" + this.getEnable() + ", firstName=" + this.getFirstName() + ", lastName=" + this.getLastName() + ", nationalityCode=" + this.getNationalityCode() + ")";
    }
}

