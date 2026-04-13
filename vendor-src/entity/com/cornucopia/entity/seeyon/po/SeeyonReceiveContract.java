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

@ApiModel(value="\u6536\u6b3e\u5408\u540c")
@TableName(value="t_seeyon_receive_contract")
public class SeeyonReceiveContract
implements Serializable {
    @TableId(value="flowNo", type=IdType.INPUT)
    @ApiModelProperty(value="\u6d41\u6c34\u53f7")
    private String flowNo;
    @TableField(value="applyId")
    @ApiModelProperty(value="\u7533\u8bf7\u4ebaid")
    private String applyId;
    @TableField(value="contractDate")
    @ApiModelProperty(value="\u5408\u540c\u65e5\u671f")
    private String contractDate;
    @TableField(value="contractCode")
    @ApiModelProperty(value="\u5408\u540c\u7f16\u53f7")
    private String contractCode;
    @TableField(value="contractType")
    @ApiModelProperty(value="\u5408\u540c\u7c7b\u578b")
    private String contractType;
    @TableField(value="clientsName")
    @ApiModelProperty(value="\u5ba2\u6237\u540d\u79f0")
    private String clientsName;
    @TableField(value="projectCode")
    @ApiModelProperty(value="\u7acb\u9879\u5355\u7f16\u53f7")
    private String projectCode;
    @TableField(value="projectName")
    @ApiModelProperty(value="\u9879\u76ee\u540d\u79f0")
    private String projectName;
    @TableField(value="projectAttribute")
    @ApiModelProperty(value="\u9879\u76ee\u5c5e\u6027")
    private String projectAttribute;
    @TableField(value="contractMoney")
    @ApiModelProperty(value="\u5408\u540c\u91d1\u989d")
    private String contractMoney;
    @TableField(value="receiveType")
    @ApiModelProperty(value="\u6536\u6b3e\u65b9\u5f0f")
    private String receiveType;
    @TableField(value="department")
    @ApiModelProperty(value="\u6240\u5c5e\u90e8\u95e8")
    private String department;
    @TableField(value="estimatedDeveloper")
    @ApiModelProperty(value="\u5f00\u53d1\u4eba\u5929\u9884\u4f30")
    private String estimatedDeveloper;
    @TableField(value="estimatedImplement")
    @ApiModelProperty(value="\u5b9e\u65bd\u4eba\u5929\u9884\u4f30")
    private String estimatedImplement;
    @TableField(value="estimatedConstructionCost")
    @ApiModelProperty(value="\u5efa\u8bbe\u671f\u8d39\u7528\u9884\u4f30")
    private String estimatedConstructionCost;
    @TableField(value="estimatedServiceCost")
    @ApiModelProperty(value="\u670d\u52a1\u671f\u8d39\u7528\u9884\u4f30")
    private String estimatedServiceCost;
    @TableField(value="estimatedServiceTravelCost")
    @ApiModelProperty(value="\u670d\u52a1\u671f\u5dee\u65c5\u53ca\u5176\u4ed6\u9884\u7b97\u9884\u4f30")
    private String estimatedServiceTravelCost;
    @TableField(value="estimatedConstructionLaborCost")
    @ApiModelProperty(value="\u5efa\u8bbe\u671f\u4eba\u529b\u6210\u672c\u9884\u4f30")
    private String estimatedConstructionLaborCost;
    @TableField(value="estimatedConstructionTravelCost")
    @ApiModelProperty(value="\u5efa\u8bbe\u671f\u5dee\u65c5\u53ca\u5176\u4ed6\u9884\u7b97\u9884\u4f30")
    private String estimatedConstructionTravelCost;
    @TableField(value="estimatedServiceLaborCost")
    @ApiModelProperty(value="\u670d\u52a1\u671f\u4eba\u529b\u6210\u672c\u9884\u4f30")
    private String estimatedServiceLaborCost;
    @TableField(value="estimatedProjectTotalCost")
    @ApiModelProperty(value="\u9879\u76ee\u9884\u7b97\u5408\u8ba1\u9884\u4f30")
    private String estimatedProjectTotalCost;
    @TableField(value="projectMasterManager")
    @ApiModelProperty(value="\u9879\u76ee\u8d1f\u8d23\u4ebaid")
    private String projectMasterManager;
    @TableField(value="salesManager")
    @ApiModelProperty(value="\u9500\u552e\u4eba\u5458id")
    private String salesManager;
    @TableField(value="attachmentId")
    @ApiModelProperty(value="\u9644\u4ef6id")
    private String attachmentId;
    @TableField(value="dataLinkId")
    @ApiModelProperty(value="\u5bf9\u5e94\u6613\u5feb\u62a5id")
    private String dataLinkId;
    @TableField(value="dataLinkKeys")
    @ApiModelProperty(value="")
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

    public String getClientsName() {
        return this.clientsName;
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public String getProjectName() {
        return this.projectName;
    }

    public String getProjectAttribute() {
        return this.projectAttribute;
    }

    public String getContractMoney() {
        return this.contractMoney;
    }

    public String getReceiveType() {
        return this.receiveType;
    }

    public String getDepartment() {
        return this.department;
    }

    public String getEstimatedDeveloper() {
        return this.estimatedDeveloper;
    }

    public String getEstimatedImplement() {
        return this.estimatedImplement;
    }

    public String getEstimatedConstructionCost() {
        return this.estimatedConstructionCost;
    }

    public String getEstimatedServiceCost() {
        return this.estimatedServiceCost;
    }

    public String getEstimatedServiceTravelCost() {
        return this.estimatedServiceTravelCost;
    }

    public String getEstimatedConstructionLaborCost() {
        return this.estimatedConstructionLaborCost;
    }

    public String getEstimatedConstructionTravelCost() {
        return this.estimatedConstructionTravelCost;
    }

    public String getEstimatedServiceLaborCost() {
        return this.estimatedServiceLaborCost;
    }

    public String getEstimatedProjectTotalCost() {
        return this.estimatedProjectTotalCost;
    }

    public String getProjectMasterManager() {
        return this.projectMasterManager;
    }

    public String getSalesManager() {
        return this.salesManager;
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

    public void setClientsName(String clientsName) {
        this.clientsName = clientsName;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setProjectAttribute(String projectAttribute) {
        this.projectAttribute = projectAttribute;
    }

    public void setContractMoney(String contractMoney) {
        this.contractMoney = contractMoney;
    }

    public void setReceiveType(String receiveType) {
        this.receiveType = receiveType;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setEstimatedDeveloper(String estimatedDeveloper) {
        this.estimatedDeveloper = estimatedDeveloper;
    }

    public void setEstimatedImplement(String estimatedImplement) {
        this.estimatedImplement = estimatedImplement;
    }

    public void setEstimatedConstructionCost(String estimatedConstructionCost) {
        this.estimatedConstructionCost = estimatedConstructionCost;
    }

    public void setEstimatedServiceCost(String estimatedServiceCost) {
        this.estimatedServiceCost = estimatedServiceCost;
    }

    public void setEstimatedServiceTravelCost(String estimatedServiceTravelCost) {
        this.estimatedServiceTravelCost = estimatedServiceTravelCost;
    }

    public void setEstimatedConstructionLaborCost(String estimatedConstructionLaborCost) {
        this.estimatedConstructionLaborCost = estimatedConstructionLaborCost;
    }

    public void setEstimatedConstructionTravelCost(String estimatedConstructionTravelCost) {
        this.estimatedConstructionTravelCost = estimatedConstructionTravelCost;
    }

    public void setEstimatedServiceLaborCost(String estimatedServiceLaborCost) {
        this.estimatedServiceLaborCost = estimatedServiceLaborCost;
    }

    public void setEstimatedProjectTotalCost(String estimatedProjectTotalCost) {
        this.estimatedProjectTotalCost = estimatedProjectTotalCost;
    }

    public void setProjectMasterManager(String projectMasterManager) {
        this.projectMasterManager = projectMasterManager;
    }

    public void setSalesManager(String salesManager) {
        this.salesManager = salesManager;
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
        if (!(o instanceof SeeyonReceiveContract)) {
            return false;
        }
        SeeyonReceiveContract other = (SeeyonReceiveContract)o;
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
        String this$clientsName = this.getClientsName();
        String other$clientsName = other.getClientsName();
        if (this$clientsName == null ? other$clientsName != null : !this$clientsName.equals(other$clientsName)) {
            return false;
        }
        String this$projectCode = this.getProjectCode();
        String other$projectCode = other.getProjectCode();
        if (this$projectCode == null ? other$projectCode != null : !this$projectCode.equals(other$projectCode)) {
            return false;
        }
        String this$projectName = this.getProjectName();
        String other$projectName = other.getProjectName();
        if (this$projectName == null ? other$projectName != null : !this$projectName.equals(other$projectName)) {
            return false;
        }
        String this$projectAttribute = this.getProjectAttribute();
        String other$projectAttribute = other.getProjectAttribute();
        if (this$projectAttribute == null ? other$projectAttribute != null : !this$projectAttribute.equals(other$projectAttribute)) {
            return false;
        }
        String this$contractMoney = this.getContractMoney();
        String other$contractMoney = other.getContractMoney();
        if (this$contractMoney == null ? other$contractMoney != null : !this$contractMoney.equals(other$contractMoney)) {
            return false;
        }
        String this$receiveType = this.getReceiveType();
        String other$receiveType = other.getReceiveType();
        if (this$receiveType == null ? other$receiveType != null : !this$receiveType.equals(other$receiveType)) {
            return false;
        }
        String this$department = this.getDepartment();
        String other$department = other.getDepartment();
        if (this$department == null ? other$department != null : !this$department.equals(other$department)) {
            return false;
        }
        String this$estimatedDeveloper = this.getEstimatedDeveloper();
        String other$estimatedDeveloper = other.getEstimatedDeveloper();
        if (this$estimatedDeveloper == null ? other$estimatedDeveloper != null : !this$estimatedDeveloper.equals(other$estimatedDeveloper)) {
            return false;
        }
        String this$estimatedImplement = this.getEstimatedImplement();
        String other$estimatedImplement = other.getEstimatedImplement();
        if (this$estimatedImplement == null ? other$estimatedImplement != null : !this$estimatedImplement.equals(other$estimatedImplement)) {
            return false;
        }
        String this$estimatedConstructionCost = this.getEstimatedConstructionCost();
        String other$estimatedConstructionCost = other.getEstimatedConstructionCost();
        if (this$estimatedConstructionCost == null ? other$estimatedConstructionCost != null : !this$estimatedConstructionCost.equals(other$estimatedConstructionCost)) {
            return false;
        }
        String this$estimatedServiceCost = this.getEstimatedServiceCost();
        String other$estimatedServiceCost = other.getEstimatedServiceCost();
        if (this$estimatedServiceCost == null ? other$estimatedServiceCost != null : !this$estimatedServiceCost.equals(other$estimatedServiceCost)) {
            return false;
        }
        String this$estimatedServiceTravelCost = this.getEstimatedServiceTravelCost();
        String other$estimatedServiceTravelCost = other.getEstimatedServiceTravelCost();
        if (this$estimatedServiceTravelCost == null ? other$estimatedServiceTravelCost != null : !this$estimatedServiceTravelCost.equals(other$estimatedServiceTravelCost)) {
            return false;
        }
        String this$estimatedConstructionLaborCost = this.getEstimatedConstructionLaborCost();
        String other$estimatedConstructionLaborCost = other.getEstimatedConstructionLaborCost();
        if (this$estimatedConstructionLaborCost == null ? other$estimatedConstructionLaborCost != null : !this$estimatedConstructionLaborCost.equals(other$estimatedConstructionLaborCost)) {
            return false;
        }
        String this$estimatedConstructionTravelCost = this.getEstimatedConstructionTravelCost();
        String other$estimatedConstructionTravelCost = other.getEstimatedConstructionTravelCost();
        if (this$estimatedConstructionTravelCost == null ? other$estimatedConstructionTravelCost != null : !this$estimatedConstructionTravelCost.equals(other$estimatedConstructionTravelCost)) {
            return false;
        }
        String this$estimatedServiceLaborCost = this.getEstimatedServiceLaborCost();
        String other$estimatedServiceLaborCost = other.getEstimatedServiceLaborCost();
        if (this$estimatedServiceLaborCost == null ? other$estimatedServiceLaborCost != null : !this$estimatedServiceLaborCost.equals(other$estimatedServiceLaborCost)) {
            return false;
        }
        String this$estimatedProjectTotalCost = this.getEstimatedProjectTotalCost();
        String other$estimatedProjectTotalCost = other.getEstimatedProjectTotalCost();
        if (this$estimatedProjectTotalCost == null ? other$estimatedProjectTotalCost != null : !this$estimatedProjectTotalCost.equals(other$estimatedProjectTotalCost)) {
            return false;
        }
        String this$projectMasterManager = this.getProjectMasterManager();
        String other$projectMasterManager = other.getProjectMasterManager();
        if (this$projectMasterManager == null ? other$projectMasterManager != null : !this$projectMasterManager.equals(other$projectMasterManager)) {
            return false;
        }
        String this$salesManager = this.getSalesManager();
        String other$salesManager = other.getSalesManager();
        if (this$salesManager == null ? other$salesManager != null : !this$salesManager.equals(other$salesManager)) {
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
        return other instanceof SeeyonReceiveContract;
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
        String $applyId = this.getApplyId();
        result = result * 59 + ($applyId == null ? 43 : $applyId.hashCode());
        String $contractDate = this.getContractDate();
        result = result * 59 + ($contractDate == null ? 43 : $contractDate.hashCode());
        String $contractCode = this.getContractCode();
        result = result * 59 + ($contractCode == null ? 43 : $contractCode.hashCode());
        String $contractType = this.getContractType();
        result = result * 59 + ($contractType == null ? 43 : $contractType.hashCode());
        String $clientsName = this.getClientsName();
        result = result * 59 + ($clientsName == null ? 43 : $clientsName.hashCode());
        String $projectCode = this.getProjectCode();
        result = result * 59 + ($projectCode == null ? 43 : $projectCode.hashCode());
        String $projectName = this.getProjectName();
        result = result * 59 + ($projectName == null ? 43 : $projectName.hashCode());
        String $projectAttribute = this.getProjectAttribute();
        result = result * 59 + ($projectAttribute == null ? 43 : $projectAttribute.hashCode());
        String $contractMoney = this.getContractMoney();
        result = result * 59 + ($contractMoney == null ? 43 : $contractMoney.hashCode());
        String $receiveType = this.getReceiveType();
        result = result * 59 + ($receiveType == null ? 43 : $receiveType.hashCode());
        String $department = this.getDepartment();
        result = result * 59 + ($department == null ? 43 : $department.hashCode());
        String $estimatedDeveloper = this.getEstimatedDeveloper();
        result = result * 59 + ($estimatedDeveloper == null ? 43 : $estimatedDeveloper.hashCode());
        String $estimatedImplement = this.getEstimatedImplement();
        result = result * 59 + ($estimatedImplement == null ? 43 : $estimatedImplement.hashCode());
        String $estimatedConstructionCost = this.getEstimatedConstructionCost();
        result = result * 59 + ($estimatedConstructionCost == null ? 43 : $estimatedConstructionCost.hashCode());
        String $estimatedServiceCost = this.getEstimatedServiceCost();
        result = result * 59 + ($estimatedServiceCost == null ? 43 : $estimatedServiceCost.hashCode());
        String $estimatedServiceTravelCost = this.getEstimatedServiceTravelCost();
        result = result * 59 + ($estimatedServiceTravelCost == null ? 43 : $estimatedServiceTravelCost.hashCode());
        String $estimatedConstructionLaborCost = this.getEstimatedConstructionLaborCost();
        result = result * 59 + ($estimatedConstructionLaborCost == null ? 43 : $estimatedConstructionLaborCost.hashCode());
        String $estimatedConstructionTravelCost = this.getEstimatedConstructionTravelCost();
        result = result * 59 + ($estimatedConstructionTravelCost == null ? 43 : $estimatedConstructionTravelCost.hashCode());
        String $estimatedServiceLaborCost = this.getEstimatedServiceLaborCost();
        result = result * 59 + ($estimatedServiceLaborCost == null ? 43 : $estimatedServiceLaborCost.hashCode());
        String $estimatedProjectTotalCost = this.getEstimatedProjectTotalCost();
        result = result * 59 + ($estimatedProjectTotalCost == null ? 43 : $estimatedProjectTotalCost.hashCode());
        String $projectMasterManager = this.getProjectMasterManager();
        result = result * 59 + ($projectMasterManager == null ? 43 : $projectMasterManager.hashCode());
        String $salesManager = this.getSalesManager();
        result = result * 59 + ($salesManager == null ? 43 : $salesManager.hashCode());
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
        return "SeeyonReceiveContract(flowNo=" + this.getFlowNo() + ", applyId=" + this.getApplyId() + ", contractDate=" + this.getContractDate() + ", contractCode=" + this.getContractCode() + ", contractType=" + this.getContractType() + ", clientsName=" + this.getClientsName() + ", projectCode=" + this.getProjectCode() + ", projectName=" + this.getProjectName() + ", projectAttribute=" + this.getProjectAttribute() + ", contractMoney=" + this.getContractMoney() + ", receiveType=" + this.getReceiveType() + ", department=" + this.getDepartment() + ", estimatedDeveloper=" + this.getEstimatedDeveloper() + ", estimatedImplement=" + this.getEstimatedImplement() + ", estimatedConstructionCost=" + this.getEstimatedConstructionCost() + ", estimatedServiceCost=" + this.getEstimatedServiceCost() + ", estimatedServiceTravelCost=" + this.getEstimatedServiceTravelCost() + ", estimatedConstructionLaborCost=" + this.getEstimatedConstructionLaborCost() + ", estimatedConstructionTravelCost=" + this.getEstimatedConstructionTravelCost() + ", estimatedServiceLaborCost=" + this.getEstimatedServiceLaborCost() + ", estimatedProjectTotalCost=" + this.getEstimatedProjectTotalCost() + ", projectMasterManager=" + this.getProjectMasterManager() + ", salesManager=" + this.getSalesManager() + ", attachmentId=" + this.getAttachmentId() + ", dataLinkId=" + this.getDataLinkId() + ", dataLinkKeys=" + this.getDataLinkKeys() + ", syncState=" + this.getSyncState() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

