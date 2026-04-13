/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.helios.vo;

import com.cornucopia.entity.helios.dto.ContactBankAccountDTO;
import com.cornucopia.entity.helios.dto.ContactCardDTO;
import com.cornucopia.entity.helios.po.HeliosEmployee;
import java.util.List;

public class HeliosEmployeeVO
extends HeliosEmployee {
    private String directManagerEmpoyeeId;
    private String language;
    private Boolean coverModeForUse;
    private List<ContactCardDTO> contactCards;
    private List<ContactCardDTO> contactCardDTOs;
    private List<ContactBankAccountDTO> contactBankAccounts;
    private List<ContactBankAccountDTO> contactBankAccountDTOs;

    public String getDirectManagerEmpoyeeId() {
        return this.directManagerEmpoyeeId;
    }

    public String getLanguage() {
        return this.language;
    }

    public Boolean getCoverModeForUse() {
        return this.coverModeForUse;
    }

    public List<ContactCardDTO> getContactCards() {
        return this.contactCards;
    }

    public List<ContactCardDTO> getContactCardDTOs() {
        return this.contactCardDTOs;
    }

    public List<ContactBankAccountDTO> getContactBankAccounts() {
        return this.contactBankAccounts;
    }

    public List<ContactBankAccountDTO> getContactBankAccountDTOs() {
        return this.contactBankAccountDTOs;
    }

    public void setDirectManagerEmpoyeeId(String directManagerEmpoyeeId) {
        this.directManagerEmpoyeeId = directManagerEmpoyeeId;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public void setCoverModeForUse(Boolean coverModeForUse) {
        this.coverModeForUse = coverModeForUse;
    }

    public void setContactCards(List<ContactCardDTO> contactCards) {
        this.contactCards = contactCards;
    }

    public void setContactCardDTOs(List<ContactCardDTO> contactCardDTOs) {
        this.contactCardDTOs = contactCardDTOs;
    }

    public void setContactBankAccounts(List<ContactBankAccountDTO> contactBankAccounts) {
        this.contactBankAccounts = contactBankAccounts;
    }

    public void setContactBankAccountDTOs(List<ContactBankAccountDTO> contactBankAccountDTOs) {
        this.contactBankAccountDTOs = contactBankAccountDTOs;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HeliosEmployeeVO)) {
            return false;
        }
        HeliosEmployeeVO other = (HeliosEmployeeVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$coverModeForUse = this.getCoverModeForUse();
        Boolean other$coverModeForUse = other.getCoverModeForUse();
        if (this$coverModeForUse == null ? other$coverModeForUse != null : !((Object)this$coverModeForUse).equals(other$coverModeForUse)) {
            return false;
        }
        String this$directManagerEmpoyeeId = this.getDirectManagerEmpoyeeId();
        String other$directManagerEmpoyeeId = other.getDirectManagerEmpoyeeId();
        if (this$directManagerEmpoyeeId == null ? other$directManagerEmpoyeeId != null : !this$directManagerEmpoyeeId.equals(other$directManagerEmpoyeeId)) {
            return false;
        }
        String this$language = this.getLanguage();
        String other$language = other.getLanguage();
        if (this$language == null ? other$language != null : !this$language.equals(other$language)) {
            return false;
        }
        List<ContactCardDTO> this$contactCards = this.getContactCards();
        List<ContactCardDTO> other$contactCards = other.getContactCards();
        if (this$contactCards == null ? other$contactCards != null : !((Object)this$contactCards).equals(other$contactCards)) {
            return false;
        }
        List<ContactCardDTO> this$contactCardDTOs = this.getContactCardDTOs();
        List<ContactCardDTO> other$contactCardDTOs = other.getContactCardDTOs();
        if (this$contactCardDTOs == null ? other$contactCardDTOs != null : !((Object)this$contactCardDTOs).equals(other$contactCardDTOs)) {
            return false;
        }
        List<ContactBankAccountDTO> this$contactBankAccounts = this.getContactBankAccounts();
        List<ContactBankAccountDTO> other$contactBankAccounts = other.getContactBankAccounts();
        if (this$contactBankAccounts == null ? other$contactBankAccounts != null : !((Object)this$contactBankAccounts).equals(other$contactBankAccounts)) {
            return false;
        }
        List<ContactBankAccountDTO> this$contactBankAccountDTOs = this.getContactBankAccountDTOs();
        List<ContactBankAccountDTO> other$contactBankAccountDTOs = other.getContactBankAccountDTOs();
        return !(this$contactBankAccountDTOs == null ? other$contactBankAccountDTOs != null : !((Object)this$contactBankAccountDTOs).equals(other$contactBankAccountDTOs));
    }

    @Override
    protected boolean canEqual(Object other) {
        return other instanceof HeliosEmployeeVO;
    }

    @Override
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $coverModeForUse = this.getCoverModeForUse();
        result = result * 59 + ($coverModeForUse == null ? 43 : ((Object)$coverModeForUse).hashCode());
        String $directManagerEmpoyeeId = this.getDirectManagerEmpoyeeId();
        result = result * 59 + ($directManagerEmpoyeeId == null ? 43 : $directManagerEmpoyeeId.hashCode());
        String $language = this.getLanguage();
        result = result * 59 + ($language == null ? 43 : $language.hashCode());
        List<ContactCardDTO> $contactCards = this.getContactCards();
        result = result * 59 + ($contactCards == null ? 43 : ((Object)$contactCards).hashCode());
        List<ContactCardDTO> $contactCardDTOs = this.getContactCardDTOs();
        result = result * 59 + ($contactCardDTOs == null ? 43 : ((Object)$contactCardDTOs).hashCode());
        List<ContactBankAccountDTO> $contactBankAccounts = this.getContactBankAccounts();
        result = result * 59 + ($contactBankAccounts == null ? 43 : ((Object)$contactBankAccounts).hashCode());
        List<ContactBankAccountDTO> $contactBankAccountDTOs = this.getContactBankAccountDTOs();
        result = result * 59 + ($contactBankAccountDTOs == null ? 43 : ((Object)$contactBankAccountDTOs).hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "HeliosEmployeeVO(directManagerEmpoyeeId=" + this.getDirectManagerEmpoyeeId() + ", language=" + this.getLanguage() + ", coverModeForUse=" + this.getCoverModeForUse() + ", contactCards=" + this.getContactCards() + ", contactCardDTOs=" + this.getContactCardDTOs() + ", contactBankAccounts=" + this.getContactBankAccounts() + ", contactBankAccountDTOs=" + this.getContactBankAccountDTOs() + ")";
    }
}

