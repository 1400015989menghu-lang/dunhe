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

@ApiModel(value="com-cornucopia-entity-seeyon-po-SeeyonWorkingHour")
@TableName(value="t_seeyon_working_hour")
public class SeeyonWorkingHour
implements Serializable {
    @TableId(value="flowNo", type=IdType.INPUT)
    @ApiModelProperty(value="\u6d41\u6c34\u53f7")
    private String flowNo;
    @TableField(value="date")
    @ApiModelProperty(value="\u65e5\u671f")
    private String date;
    @TableField(value="applyId")
    @ApiModelProperty(value="\u7533\u8bf7\u4ebaid")
    private String applyId;
    @TableField(value="applyDepartment")
    @ApiModelProperty(value="\u63d0\u4ea4\u90e8\u95e8")
    private String applyDepartment;
    @TableField(value="levelOneDepartment")
    @ApiModelProperty(value="\u4e00\u7ea7\u90e8\u95e8")
    private String levelOneDepartment;
    @TableField(value="levelTwoDepartment")
    @ApiModelProperty(value="\u4e8c\u7ea7\u90e8\u95e8")
    private String levelTwoDepartment;
    @TableField(value="logDate")
    @ApiModelProperty(value="\u65e5\u5fd7\u65e5\u671f")
    private String logDate;
    @TableField(value="projectCode")
    @ApiModelProperty(value="\u9879\u76ee\u7f16\u53f7")
    private String projectCode;
    @TableField(value="projectName")
    @ApiModelProperty(value="\u9879\u76ee\u540d\u79f0")
    private String projectName;
    @TableField(value="contractCode")
    @ApiModelProperty(value="\u5408\u540c\u7f16\u53f7")
    private String contractCode;
    @TableField(value="contractName")
    @ApiModelProperty(value="\u5408\u540c\u540d\u79f0")
    private String contractName;
    @TableField(value="labor")
    @ApiModelProperty(value="\u9879\u76ee\u5de5\u65f6")
    private String labor;
    @TableField(value="productCode")
    @ApiModelProperty(value="\u4ea7\u54c1\u7f16\u53f7")
    private String productCode;
    @TableField(value="productName")
    @ApiModelProperty(value="\u4ea7\u54c1\u540d\u79f0")
    private String productName;
    @TableField(value="productManager")
    @ApiModelProperty(value="\u4ea7\u54c1\u7ecf\u7406")
    private String productManager;
    @TableField(value="laborCost")
    @ApiModelProperty(value="\u5de5\u65f6\u6210\u672c")
    private String laborCost;
    @TableField(value="projectState")
    @ApiModelProperty(value="\u9879\u76ee\u72b6\u6001")
    private String projectState;
    @TableField(value="dataLinkId")
    @ApiModelProperty(value="\u5bf9\u5e94\u6613\u5feb\u62a5id")
    private String dataLinkId;
    @TableField(value="receiveContractDataLinkId")
    @ApiModelProperty(value="\u6536\u6b3e\u5408\u540c\u5bf9\u5e94\u6613\u5feb\u62a5id")
    private String receiveContractDataLinkId;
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

    public String getApplyDepartment() {
        return this.applyDepartment;
    }

    public String getLevelOneDepartment() {
        return this.levelOneDepartment;
    }

    public String getLevelTwoDepartment() {
        return this.levelTwoDepartment;
    }

    public String getLogDate() {
        return this.logDate;
    }

    public String getProjectCode() {
        return this.projectCode;
    }

    public String getProjectName() {
        return this.projectName;
    }

    public String getContractCode() {
        return this.contractCode;
    }

    public String getContractName() {
        return this.contractName;
    }

    public String getLabor() {
        return this.labor;
    }

    public String getProductCode() {
        return this.productCode;
    }

    public String getProductName() {
        return this.productName;
    }

    public String getProductManager() {
        return this.productManager;
    }

    public String getLaborCost() {
        return this.laborCost;
    }

    public String getProjectState() {
        return this.projectState;
    }

    public String getDataLinkId() {
        return this.dataLinkId;
    }

    public String getReceiveContractDataLinkId() {
        return this.receiveContractDataLinkId;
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

    public void setApplyDepartment(String applyDepartment) {
        this.applyDepartment = applyDepartment;
    }

    public void setLevelOneDepartment(String levelOneDepartment) {
        this.levelOneDepartment = levelOneDepartment;
    }

    public void setLevelTwoDepartment(String levelTwoDepartment) {
        this.levelTwoDepartment = levelTwoDepartment;
    }

    public void setLogDate(String logDate) {
        this.logDate = logDate;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public void setContractCode(String contractCode) {
        this.contractCode = contractCode;
    }

    public void setContractName(String contractName) {
        this.contractName = contractName;
    }

    public void setLabor(String labor) {
        this.labor = labor;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setProductManager(String productManager) {
        this.productManager = productManager;
    }

    public void setLaborCost(String laborCost) {
        this.laborCost = laborCost;
    }

    public void setProjectState(String projectState) {
        this.projectState = projectState;
    }

    public void setDataLinkId(String dataLinkId) {
        this.dataLinkId = dataLinkId;
    }

    public void setReceiveContractDataLinkId(String receiveContractDataLinkId) {
        this.receiveContractDataLinkId = receiveContractDataLinkId;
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
        if (!(o instanceof SeeyonWorkingHour)) {
            return false;
        }
        SeeyonWorkingHour other = (SeeyonWorkingHour)o;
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
        String this$applyDepartment = this.getApplyDepartment();
        String other$applyDepartment = other.getApplyDepartment();
        if (this$applyDepartment == null ? other$applyDepartment != null : !this$applyDepartment.equals(other$applyDepartment)) {
            return false;
        }
        String this$levelOneDepartment = this.getLevelOneDepartment();
        String other$levelOneDepartment = other.getLevelOneDepartment();
        if (this$levelOneDepartment == null ? other$levelOneDepartment != null : !this$levelOneDepartment.equals(other$levelOneDepartment)) {
            return false;
        }
        String this$levelTwoDepartment = this.getLevelTwoDepartment();
        String other$levelTwoDepartment = other.getLevelTwoDepartment();
        if (this$levelTwoDepartment == null ? other$levelTwoDepartment != null : !this$levelTwoDepartment.equals(other$levelTwoDepartment)) {
            return false;
        }
        String this$logDate = this.getLogDate();
        String other$logDate = other.getLogDate();
        if (this$logDate == null ? other$logDate != null : !this$logDate.equals(other$logDate)) {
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
        String this$contractCode = this.getContractCode();
        String other$contractCode = other.getContractCode();
        if (this$contractCode == null ? other$contractCode != null : !this$contractCode.equals(other$contractCode)) {
            return false;
        }
        String this$contractName = this.getContractName();
        String other$contractName = other.getContractName();
        if (this$contractName == null ? other$contractName != null : !this$contractName.equals(other$contractName)) {
            return false;
        }
        String this$labor = this.getLabor();
        String other$labor = other.getLabor();
        if (this$labor == null ? other$labor != null : !this$labor.equals(other$labor)) {
            return false;
        }
        String this$productCode = this.getProductCode();
        String other$productCode = other.getProductCode();
        if (this$productCode == null ? other$productCode != null : !this$productCode.equals(other$productCode)) {
            return false;
        }
        String this$productName = this.getProductName();
        String other$productName = other.getProductName();
        if (this$productName == null ? other$productName != null : !this$productName.equals(other$productName)) {
            return false;
        }
        String this$productManager = this.getProductManager();
        String other$productManager = other.getProductManager();
        if (this$productManager == null ? other$productManager != null : !this$productManager.equals(other$productManager)) {
            return false;
        }
        String this$laborCost = this.getLaborCost();
        String other$laborCost = other.getLaborCost();
        if (this$laborCost == null ? other$laborCost != null : !this$laborCost.equals(other$laborCost)) {
            return false;
        }
        String this$projectState = this.getProjectState();
        String other$projectState = other.getProjectState();
        if (this$projectState == null ? other$projectState != null : !this$projectState.equals(other$projectState)) {
            return false;
        }
        String this$dataLinkId = this.getDataLinkId();
        String other$dataLinkId = other.getDataLinkId();
        if (this$dataLinkId == null ? other$dataLinkId != null : !this$dataLinkId.equals(other$dataLinkId)) {
            return false;
        }
        String this$receiveContractDataLinkId = this.getReceiveContractDataLinkId();
        String other$receiveContractDataLinkId = other.getReceiveContractDataLinkId();
        if (this$receiveContractDataLinkId == null ? other$receiveContractDataLinkId != null : !this$receiveContractDataLinkId.equals(other$receiveContractDataLinkId)) {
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
        return other instanceof SeeyonWorkingHour;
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
        String $applyDepartment = this.getApplyDepartment();
        result = result * 59 + ($applyDepartment == null ? 43 : $applyDepartment.hashCode());
        String $levelOneDepartment = this.getLevelOneDepartment();
        result = result * 59 + ($levelOneDepartment == null ? 43 : $levelOneDepartment.hashCode());
        String $levelTwoDepartment = this.getLevelTwoDepartment();
        result = result * 59 + ($levelTwoDepartment == null ? 43 : $levelTwoDepartment.hashCode());
        String $logDate = this.getLogDate();
        result = result * 59 + ($logDate == null ? 43 : $logDate.hashCode());
        String $projectCode = this.getProjectCode();
        result = result * 59 + ($projectCode == null ? 43 : $projectCode.hashCode());
        String $projectName = this.getProjectName();
        result = result * 59 + ($projectName == null ? 43 : $projectName.hashCode());
        String $contractCode = this.getContractCode();
        result = result * 59 + ($contractCode == null ? 43 : $contractCode.hashCode());
        String $contractName = this.getContractName();
        result = result * 59 + ($contractName == null ? 43 : $contractName.hashCode());
        String $labor = this.getLabor();
        result = result * 59 + ($labor == null ? 43 : $labor.hashCode());
        String $productCode = this.getProductCode();
        result = result * 59 + ($productCode == null ? 43 : $productCode.hashCode());
        String $productName = this.getProductName();
        result = result * 59 + ($productName == null ? 43 : $productName.hashCode());
        String $productManager = this.getProductManager();
        result = result * 59 + ($productManager == null ? 43 : $productManager.hashCode());
        String $laborCost = this.getLaborCost();
        result = result * 59 + ($laborCost == null ? 43 : $laborCost.hashCode());
        String $projectState = this.getProjectState();
        result = result * 59 + ($projectState == null ? 43 : $projectState.hashCode());
        String $dataLinkId = this.getDataLinkId();
        result = result * 59 + ($dataLinkId == null ? 43 : $dataLinkId.hashCode());
        String $receiveContractDataLinkId = this.getReceiveContractDataLinkId();
        result = result * 59 + ($receiveContractDataLinkId == null ? 43 : $receiveContractDataLinkId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonWorkingHour(flowNo=" + this.getFlowNo() + ", date=" + this.getDate() + ", applyId=" + this.getApplyId() + ", applyDepartment=" + this.getApplyDepartment() + ", levelOneDepartment=" + this.getLevelOneDepartment() + ", levelTwoDepartment=" + this.getLevelTwoDepartment() + ", logDate=" + this.getLogDate() + ", projectCode=" + this.getProjectCode() + ", projectName=" + this.getProjectName() + ", contractCode=" + this.getContractCode() + ", contractName=" + this.getContractName() + ", labor=" + this.getLabor() + ", productCode=" + this.getProductCode() + ", productName=" + this.getProductName() + ", productManager=" + this.getProductManager() + ", laborCost=" + this.getLaborCost() + ", projectState=" + this.getProjectState() + ", dataLinkId=" + this.getDataLinkId() + ", receiveContractDataLinkId=" + this.getReceiveContractDataLinkId() + ", syncState=" + this.getSyncState() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

