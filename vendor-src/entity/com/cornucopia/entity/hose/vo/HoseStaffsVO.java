/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.hose.vo;

import com.cornucopia.entity.hose.po.HoseStaffs;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

@ApiModel(value="HoseStaffsVO", description="\u6613\u5feb\u62a5\u5458\u5de5\u5c5e\u6027VO")
public class HoseStaffsVO
extends HoseStaffs {
    @ApiModelProperty(value="\u9ed8\u8ba4\u90e8\u95e8id")
    private String defaultDepartment;
    @ApiModelProperty(value="\u662f\u5426\u4fee\u6539\u767b\u5f55\u624b\u673a\u53f7")
    private Boolean modifyAccountPhone;
    @ApiModelProperty(value="\u662f\u5426\u4fee\u6539\u90ae\u7bb1")
    private Boolean modifyAccountEmail;
    @ApiModelProperty(value="\u662f\u5426\u5f3a\u5236\u542f\u7528\u65b0\u7528\u6237\uff0c\u9ed8\u8ba4false")
    private Boolean useNewAccount;
    @ApiModelProperty(value="\u6240\u5c5e\u90e8\u95e8\u6570\u7ec4")
    private List<String> departmentsArray;

    public String getDefaultDepartment() {
        return this.defaultDepartment;
    }

    public Boolean getModifyAccountPhone() {
        return this.modifyAccountPhone;
    }

    public Boolean getModifyAccountEmail() {
        return this.modifyAccountEmail;
    }

    public Boolean getUseNewAccount() {
        return this.useNewAccount;
    }

    public List<String> getDepartmentsArray() {
        return this.departmentsArray;
    }

    public void setDefaultDepartment(String defaultDepartment) {
        this.defaultDepartment = defaultDepartment;
    }

    public void setModifyAccountPhone(Boolean modifyAccountPhone) {
        this.modifyAccountPhone = modifyAccountPhone;
    }

    public void setModifyAccountEmail(Boolean modifyAccountEmail) {
        this.modifyAccountEmail = modifyAccountEmail;
    }

    public void setUseNewAccount(Boolean useNewAccount) {
        this.useNewAccount = useNewAccount;
    }

    public void setDepartmentsArray(List<String> departmentsArray) {
        this.departmentsArray = departmentsArray;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HoseStaffsVO)) {
            return false;
        }
        HoseStaffsVO other = (HoseStaffsVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$modifyAccountPhone = this.getModifyAccountPhone();
        Boolean other$modifyAccountPhone = other.getModifyAccountPhone();
        if (this$modifyAccountPhone == null ? other$modifyAccountPhone != null : !((Object)this$modifyAccountPhone).equals(other$modifyAccountPhone)) {
            return false;
        }
        Boolean this$modifyAccountEmail = this.getModifyAccountEmail();
        Boolean other$modifyAccountEmail = other.getModifyAccountEmail();
        if (this$modifyAccountEmail == null ? other$modifyAccountEmail != null : !((Object)this$modifyAccountEmail).equals(other$modifyAccountEmail)) {
            return false;
        }
        Boolean this$useNewAccount = this.getUseNewAccount();
        Boolean other$useNewAccount = other.getUseNewAccount();
        if (this$useNewAccount == null ? other$useNewAccount != null : !((Object)this$useNewAccount).equals(other$useNewAccount)) {
            return false;
        }
        String this$defaultDepartment = this.getDefaultDepartment();
        String other$defaultDepartment = other.getDefaultDepartment();
        if (this$defaultDepartment == null ? other$defaultDepartment != null : !this$defaultDepartment.equals(other$defaultDepartment)) {
            return false;
        }
        List<String> this$departmentsArray = this.getDepartmentsArray();
        List<String> other$departmentsArray = other.getDepartmentsArray();
        return !(this$departmentsArray == null ? other$departmentsArray != null : !((Object)this$departmentsArray).equals(other$departmentsArray));
    }

    @Override
    protected boolean canEqual(Object other) {
        return other instanceof HoseStaffsVO;
    }

    @Override
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $modifyAccountPhone = this.getModifyAccountPhone();
        result = result * 59 + ($modifyAccountPhone == null ? 43 : ((Object)$modifyAccountPhone).hashCode());
        Boolean $modifyAccountEmail = this.getModifyAccountEmail();
        result = result * 59 + ($modifyAccountEmail == null ? 43 : ((Object)$modifyAccountEmail).hashCode());
        Boolean $useNewAccount = this.getUseNewAccount();
        result = result * 59 + ($useNewAccount == null ? 43 : ((Object)$useNewAccount).hashCode());
        String $defaultDepartment = this.getDefaultDepartment();
        result = result * 59 + ($defaultDepartment == null ? 43 : $defaultDepartment.hashCode());
        List<String> $departmentsArray = this.getDepartmentsArray();
        result = result * 59 + ($departmentsArray == null ? 43 : ((Object)$departmentsArray).hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "HoseStaffsVO(defaultDepartment=" + this.getDefaultDepartment() + ", modifyAccountPhone=" + this.getModifyAccountPhone() + ", modifyAccountEmail=" + this.getModifyAccountEmail() + ", useNewAccount=" + this.getUseNewAccount() + ", departmentsArray=" + this.getDepartmentsArray() + ")";
    }
}

