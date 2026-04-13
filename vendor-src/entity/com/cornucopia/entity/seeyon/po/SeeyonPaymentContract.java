/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.annotation.IdType
 *  com.baomidou.mybatisplus.annotation.TableField
 *  com.baomidou.mybatisplus.annotation.TableId
 *  com.baomidou.mybatisplus.annotation.TableName
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.seeyon.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-seeyon-po-SeeyonPaymentContract")
@TableName(value="t_seeyon_payment_contract")
public class SeeyonPaymentContract
implements Serializable {
    @TableId(value="flowNo", type=IdType.INPUT)
    @ApiModelProperty(value="\u6d41\u6c34\u53f7")
    private String flowNo;
    @TableField(value="date")
    @ApiModelProperty(value="\u65e5\u671f")
    private String date;
    @TableField(value="applyId")
    @ApiModelProperty(value="\u7533\u8bf7\u4eba")
    private String applyId;
    @TableField(value="contractDate")
    @ApiModelProperty(value="\u5408\u540c\u65e5\u671f")
    private String contractDate;
    @TableField(value="contractCode")
    @ApiModelProperty(value="\u5408\u540c\u7f16\u7801")
    private String contractCode;
    @TableField(value="contractType")
    @ApiModelProperty(value="\u5408\u540c\u7c7b\u578b")
    private String contractType;
    @TableField(value="partnerName")
    @ApiModelProperty(value="\u5408\u4f5c\u65b9\u540d\u79f0")
    private String partnerName;
    @TableField(value="contractName")
    @ApiModelProperty(value="\u5408\u540c\u540d\u79f0")
    private String contractName;
    @TableField(value="projectName")
    @ApiModelProperty(value="\u9879\u76ee\u540d\u79f0")
    private String projectName;
    @TableField(value="contractMoney")
    @ApiModelProperty(value="\u5408\u540c\u91d1\u989d")
    private String contractMoney;
    @TableField(value="paymentType")
    @ApiModelProperty(value="\u4ed8\u6b3e\u65b9\u5f0f")
    private String paymentType;
    @TableField(value="projectMasterManager")
    @ApiModelProperty(value="\u9879\u76ee\u8d1f\u8d23\u4ebaid")
    private String projectMasterManager;
    @TableField(value="supplierCode")
    @ApiModelProperty(value="\u4f9b\u5e94\u5546\u7f16\u53f7")
    private String supplierCode;
    @TableField(value="bankName")
    @ApiModelProperty(value="\u5f00\u6237\u884c\u540d\u79f0")
    private String bankName;
    @TableField(value="contactPerson")
    @ApiModelProperty(value="\u8054\u7cfb\u4eba")
    private String contactPerson;
    @TableField(value="contactDetails")
    @ApiModelProperty(value="\u8054\u7cfb\u65b9\u5f0f")
    private String contactDetails;
    @TableField(value="bankAccountNumber")
    @ApiModelProperty(value="\u5f00\u6237\u884c\u8d26\u53f7")
    private String bankAccountNumber;
    @TableField(value="isBackToBack")
    @ApiModelProperty(value="\u662f\u5426\u80cc\u9760\u80cc\u4ed8\u6b3e")
    private String isBackToBack;
    @TableField(value="attachmentId")
    @ApiModelProperty(value="\u9644\u4ef6id")
    private String attachmentId;
    @TableField(value="dataLinkId")
    @ApiModelProperty(value="\u5bf9\u5e94\u6613\u5feb\u62a5id")
    private String dataLinkId;
    @TableField(value="dataLinkKeys")
    @ApiModelProperty(value="\u6613\u5feb\u62a5\u9644\u4ef6\u5c5e\u6027")
    private String dataLinkKeys;
    @TableField(value="syncState")
    @ApiModelProperty(value="\u540c\u6b65\u72b6\u6001 1\uff1a\u672a\u540c\u6b65\uff0c2\uff1a\u5df2\u540c\u6b65\uff0c3\uff1a\u540c\u6b65\u5931\u8d25")
    private Integer syncState;
    @TableField(value="createTime")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date createTime;
    @TableField(value="updateTime")
    @ApiModelProperty(value="\u66f4\u65b0\u65f6\u95f4")
    private Date updateTime;
    @TableField(value="isDelete")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Boolean isDelete;
    private static final long serialVersionUID = 1L;

    public String getFlowNo() {
        return this.flowNo;
    }

    public String getDate() {
        return this.date;
    }

    public String getApplyId() {
        return this.applyId;
    }

    public String getContractDate() {
        return this.contractDate;
    }

    public String getContractCode() {
        return this.contractCode;
    }

    public String getContractType() {
        return this.contractType;
    }

    public String getPartnerName() {
        return this.partnerName;
    }

    public String getContractName() {
        return this.contractName;
    }

    public String getProjectName() {
        return this.projectName;
    }

    public String getContractMoney() {
        return this.contractMoney;
    }

    public String getPaymentType() {
        return this.paymentType;
    }

    public String getProjectMasterManager() {
        return this.projectMasterManager;
    }

    public String getSupplierCode() {
        return this.supplierCode;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getContactPerson() {
        return this.contactPerson;
    }

    public String getContactDetails() {
        return this.contactDetails;
    }

    public String getBankAccountNumber() {
        return this.bankAccountNumber;
    }

    public String getIsBackToBack() {
        return this.isBackToBack;
    }

    public String getAttachmentId() {
        return this.attachmentId;
    }

    public String getDataLinkId() {
        return this.dataLinkId;
    }

    public String getDataLinkKeys() {
        return this.dataLinkKeys;
    }

    public Integer getSyncState() {
        return this.syncState;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public Date getUpdateTime() {
        return this.updateTime;
    }

    public Boolean getIsDelete() {
        return this.isDelete;
    }

    public void setFlowNo(String flowNo) {
        this.flowNo = flowNo;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setApplyId(String applyId) {
        this.applyId = applyId;
    }

    public void setContractDate(String contractDate) {
        this.contractDate = contractDate;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    public void setContractType(String contractType) {
        this.contractType = contractType;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = partnerName;
    }

    public void setContractName(String contractName) {
        this.contractName = contractName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setContractMoney(String contractMoney) {
        this.contractMoney = contractMoney;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public void setProjectMasterManager(String projectMasterManager) {
        this.projectMasterManager = projectMasterManager;
    }

    public void setSupplierCode(String supplierCode) {
        this.supplierCode = supplierCode;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public void setContactDetails(String contactDetails) {
        this.contactDetails = contactDetails;
    }

    public void setBankAccountNumber(String bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }

    public void setIsBackToBack(String isBackToBack) {
        this.isBackToBack = isBackToBack;
    }

    public void setAttachmentId(String attachmentId) {
        this.attachmentId = attachmentId;
    }

    public void setDataLinkId(String dataLinkId) {
        this.dataLinkId = dataLinkId;
    }

    public void setDataLinkKeys(String dataLinkKeys) {
        this.dataLinkKeys = dataLinkKeys;
    }

    public void setSyncState(Integer syncState) {
        this.syncState = syncState;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public void setIsDelete(Boolean isDelete) {
        this.isDelete = isDelete;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SeeyonPaymentContract)) {
            return false;
        }
        SeeyonPaymentContract other = (SeeyonPaymentContract)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$syncState = this.getSyncState();
        Integer other$syncState = other.getSyncState();
        if (this$syncState == null ? other$syncState != null : !((Object)this$syncState).equals(other$syncState)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$flowNo = this.getFlowNo();
        String other$flowNo = other.getFlowNo();
        if (this$flowNo == null ? other$flowNo != null : !this$flowNo.equals(other$flowNo)) {
            return false;
        }
        String this$date = this.getDate();
        String other$date = other.getDate();
        if (this$date == null ? other$date != null : !this$date.equals(other$date)) {
            return false;
        }
        String this$applyId = this.getApplyId();
        String other$applyId = other.getApplyId();
        if (this$applyId == null ? other$applyId != null : !this$applyId.equals(other$applyId)) {
            return false;
        }
        String this$contractDate = this.getContractDate();
        String other$contractDate = other.getContractDate();
        if (this$contractDate == null ? other$contractDate != null : !this$contractDate.equals(other$contractDate)) {
            return false;
        }
        String this$contractCode = this.getContractCode();
        String other$contractCode = other.getContractCode();
        if (this$contractCode == null ? other$contractCode != null : !this$contractCode.equals(other$contractCode)) {
            return false;
        }
        String this$contractType = this.getContractType();
        String other$contractType = other.getContractType();
        if (this$contractType == null ? other$contractType != null : !this$contractType.equals(other$contractType)) {
            return false;
        }
        String this$partnerName = this.getPartnerName();
        String other$partnerName = other.getPartnerName();
        if (this$partnerName == null ? other$partnerName != null : !this$partnerName.equals(other$partnerName)) {
            return false;
        }
        String this$contractName = this.getContractName();
        String other$contractName = other.getContractName();
        if (this$contractName == null ? other$contractName != null : !this$contractName.equals(other$contractName)) {
            return false;
        }
        String this$projectName = this.getProjectName();
        String other$projectName = other.getProjectName();
        if (this$projectName == null ? other$projectName != null : !this$projectName.equals(other$projectName)) {
            return false;
        }
        String this$contractMoney = this.getContractMoney();
        String other$contractMoney = other.getContractMoney();
        if (this$contractMoney == null ? other$contractMoney != null : !this$contractMoney.equals(other$contractMoney)) {
            return false;
        }
        String this$paymentType = this.getPaymentType();
        String other$paymentType = other.getPaymentType();
        if (this$paymentType == null ? other$paymentType != null : !this$paymentType.equals(other$paymentType)) {
            return false;
        }
        String this$projectMasterManager = this.getProjectMasterManager();
        String other$projectMasterManager = other.getProjectMasterManager();
        if (this$projectMasterManager == null ? other$projectMasterManager != null : !this$projectMasterManager.equals(other$projectMasterManager)) {
            return false;
        }
        String this$supplierCode = this.getSupplierCode();
        String other$supplierCode = other.getSupplierCode();
        if (this$supplierCode == null ? other$supplierCode != null : !this$supplierCode.equals(other$supplierCode)) {
            return false;
        }
        String this$bankName = this.getBankName();
        String other$bankName = other.getBankName();
        if (this$bankName == null ? other$bankName != null : !this$bankName.equals(other$bankName)) {
            return false;
        }
        String this$contactPerson = this.getContactPerson();
        String other$contactPerson = other.getContactPerson();
        if (this$contactPerson == null ? other$contactPerson != null : !this$contactPerson.equals(other$contactPerson)) {
            return false;
        }
        String this$contactDetails = this.getContactDetails();
        String other$contactDetails = other.getContactDetails();
        if (this$contactDetails == null ? other$contactDetails != null : !this$contactDetails.equals(other$contactDetails)) {
            return false;
        }
        String this$bankAccountNumber = this.getBankAccountNumber();
        String other$bankAccountNumber = other.getBankAccountNumber();
        if (this$bankAccountNumber == null ? other$bankAccountNumber != null : !this$bankAccountNumber.equals(other$bankAccountNumber)) {
            return false;
        }
        String this$isBackToBack = this.getIsBackToBack();
        String other$isBackToBack = other.getIsBackToBack();
        if (this$isBackToBack == null ? other$isBackToBack != null : !this$isBackToBack.equals(other$isBackToBack)) {
            return false;
        }
        String this$attachmentId = this.getAttachmentId();
        String other$attachmentId = other.getAttachmentId();
        if (this$attachmentId == null ? other$attachmentId != null : !this$attachmentId.equals(other$attachmentId)) {
            return false;
        }
        String this$dataLinkId = this.getDataLinkId();
        String other$dataLinkId = other.getDataLinkId();
        if (this$dataLinkId == null ? other$dataLinkId != null : !this$dataLinkId.equals(other$dataLinkId)) {
            return false;
        }
        String this$dataLinkKeys = this.getDataLinkKeys();
        String other$dataLinkKeys = other.getDataLinkKeys();
        if (this$dataLinkKeys == null ? other$dataLinkKeys != null : !this$dataLinkKeys.equals(other$dataLinkKeys)) {
            return false;
        }
        Date this$createTime = this.getCreateTime();
        Date other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !((Object)this$createTime).equals(other$createTime)) {
            return false;
        }
        Date this$updateTime = this.getUpdateTime();
        Date other$updateTime = other.getUpdateTime();
        return !(this$updateTime == null ? other$updateTime != null : !((Object)this$updateTime).equals(other$updateTime));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SeeyonPaymentContract;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $syncState = this.getSyncState();
        result = result * 59 + ($syncState == null ? 43 : ((Object)$syncState).hashCode());
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $flowNo = this.getFlowNo();
        result = result * 59 + ($flowNo == null ? 43 : $flowNo.hashCode());
        String $date = this.getDate();
        result = result * 59 + ($date == null ? 43 : $date.hashCode());
        String $applyId = this.getApplyId();
        result = result * 59 + ($applyId == null ? 43 : $applyId.hashCode());
        String $contractDate = this.getContractDate();
        result = result * 59 + ($contractDate == null ? 43 : $contractDate.hashCode());
        String $contractCode = this.getContractCode();
        result = result * 59 + ($contractCode == null ? 43 : $contractCode.hashCode());
        String $contractType = this.getContractType();
        result = result * 59 + ($contractType == null ? 43 : $contractType.hashCode());
        String $partnerName = this.getPartnerName();
        result = result * 59 + ($partnerName == null ? 43 : $partnerName.hashCode());
        String $contractName = this.getContractName();
        result = result * 59 + ($contractName == null ? 43 : $contractName.hashCode());
        String $projectName = this.getProjectName();
        result = result * 59 + ($projectName == null ? 43 : $projectName.hashCode());
        String $contractMoney = this.getContractMoney();
        result = result * 59 + ($contractMoney == null ? 43 : $contractMoney.hashCode());
        String $paymentType = this.getPaymentType();
        result = result * 59 + ($paymentType == null ? 43 : $paymentType.hashCode());
        String $projectMasterManager = this.getProjectMasterManager();
        result = result * 59 + ($projectMasterManager == null ? 43 : $projectMasterManager.hashCode());
        String $supplierCode = this.getSupplierCode();
        result = result * 59 + ($supplierCode == null ? 43 : $supplierCode.hashCode());
        String $bankName = this.getBankName();
        result = result * 59 + ($bankName == null ? 43 : $bankName.hashCode());
        String $contactPerson = this.getContactPerson();
        result = result * 59 + ($contactPerson == null ? 43 : $contactPerson.hashCode());
        String $contactDetails = this.getContactDetails();
        result = result * 59 + ($contactDetails == null ? 43 : $contactDetails.hashCode());
        String $bankAccountNumber = this.getBankAccountNumber();
        result = result * 59 + ($bankAccountNumber == null ? 43 : $bankAccountNumber.hashCode());
        String $isBackToBack = this.getIsBackToBack();
        result = result * 59 + ($isBackToBack == null ? 43 : $isBackToBack.hashCode());
        String $attachmentId = this.getAttachmentId();
        result = result * 59 + ($attachmentId == null ? 43 : $attachmentId.hashCode());
        String $dataLinkId = this.getDataLinkId();
        result = result * 59 + ($dataLinkId == null ? 43 : $dataLinkId.hashCode());
        String $dataLinkKeys = this.getDataLinkKeys();
        result = result * 59 + ($dataLinkKeys == null ? 43 : $dataLinkKeys.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonPaymentContract(flowNo=" + this.getFlowNo() + ", date=" + this.getDate() + ", applyId=" + this.getApplyId() + ", contractDate=" + this.getContractDate() + ", contractCode=" + this.getContractCode() + ", contractType=" + this.getContractType() + ", partnerName=" + this.getPartnerName() + ", contractName=" + this.getContractName() + ", projectName=" + this.getProjectName() + ", contractMoney=" + this.getContractMoney() + ", paymentType=" + this.getPaymentType() + ", projectMasterManager=" + this.getProjectMasterManager() + ", supplierCode=" + this.getSupplierCode() + ", bankName=" + this.getBankName() + ", contactPerson=" + this.getContactPerson() + ", contactDetails=" + this.getContactDetails() + ", bankAccountNumber=" + this.getBankAccountNumber() + ", isBackToBack=" + this.getIsBackToBack() + ", attachmentId=" + this.getAttachmentId() + ", dataLinkId=" + this.getDataLinkId() + ", dataLinkKeys=" + this.getDataLinkKeys() + ", syncState=" + this.getSyncState() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

