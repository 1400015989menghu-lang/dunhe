/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONArray
 */
package com.cornucopia.entity.seeyon.po;

import com.alibaba.fastjson.JSONArray;

public class SeeyonLevels {
    private Long orgAccountId;
    private Long id;
    private String name;
    private String code;
    private Long createTime;
    private Long updateTime;
    private Integer sortId;
    private Boolean isDeleted;
    private Boolean enabled;
    private Integer externalType;
    private Integer status;
    private String description;
    private JSONArray customerProperties;
    private Integer levelId;
    private Boolean valid;
    private String entityType;
    private String fullName;
    private String i18nNameWithLocale;
    private String dataI18nCategoryName;
    private Integer realSortId;
    private String preName;

    public Long getOrgAccountId() {
        return this.orgAccountId;
    }

    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCode() {
        return this.code;
    }

    public Long getCreateTime() {
        return this.createTime;
    }

    public Long getUpdateTime() {
        return this.updateTime;
    }

    public Integer getSortId() {
        return this.sortId;
    }

    public Boolean getIsDeleted() {
        return this.isDeleted;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public Integer getExternalType() {
        return this.externalType;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getDescription() {
        return this.description;
    }

    public JSONArray getCustomerProperties() {
        return this.customerProperties;
    }

    public Integer getLevelId() {
        return this.levelId;
    }

    public Boolean getValid() {
        return this.valid;
    }

    public String getEntityType() {
        return this.entityType;
    }

    public String getFullName() {
        return this.fullName;
    }

    public String getI18nNameWithLocale() {
        return this.i18nNameWithLocale;
    }

    public String getDataI18nCategoryName() {
        return this.dataI18nCategoryName;
    }

    public Integer getRealSortId() {
        return this.realSortId;
    }

    public String getPreName() {
        return this.preName;
    }

    public void setOrgAccountId(Long orgAccountId) {
        this.orgAccountId = orgAccountId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime;
    }

    public void setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
    }

    public void setSortId(Integer sortId) {
        this.sortId = sortId;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }

    public void setExternalType(Integer externalType) {
        this.externalType = externalType;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCustomerProperties(JSONArray customerProperties) {
        this.customerProperties = customerProperties;
    }

    public void setLevelId(Integer levelId) {
        this.levelId = levelId;
    }

    public void setValid(Boolean valid) {
        this.valid = valid;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setI18nNameWithLocale(String i18nNameWithLocale) {
        this.i18nNameWithLocale = i18nNameWithLocale;
    }

    public void setDataI18nCategoryName(String dataI18nCategoryName) {
        this.dataI18nCategoryName = dataI18nCategoryName;
    }

    public void setRealSortId(Integer realSortId) {
        this.realSortId = realSortId;
    }

    public void setPreName(String preName) {
        this.preName = preName;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SeeyonLevels)) {
            return false;
        }
        SeeyonLevels other = (SeeyonLevels)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$orgAccountId = this.getOrgAccountId();
        Long other$orgAccountId = other.getOrgAccountId();
        if (this$orgAccountId == null ? other$orgAccountId != null : !((Object)this$orgAccountId).equals(other$orgAccountId)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$createTime = this.getCreateTime();
        Long other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !((Object)this$createTime).equals(other$createTime)) {
            return false;
        }
        Long this$updateTime = this.getUpdateTime();
        Long other$updateTime = other.getUpdateTime();
        if (this$updateTime == null ? other$updateTime != null : !((Object)this$updateTime).equals(other$updateTime)) {
            return false;
        }
        Integer this$sortId = this.getSortId();
        Integer other$sortId = other.getSortId();
        if (this$sortId == null ? other$sortId != null : !((Object)this$sortId).equals(other$sortId)) {
            return false;
        }
        Boolean this$isDeleted = this.getIsDeleted();
        Boolean other$isDeleted = other.getIsDeleted();
        if (this$isDeleted == null ? other$isDeleted != null : !((Object)this$isDeleted).equals(other$isDeleted)) {
            return false;
        }
        Boolean this$enabled = this.getEnabled();
        Boolean other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !((Object)this$enabled).equals(other$enabled)) {
            return false;
        }
        Integer this$externalType = this.getExternalType();
        Integer other$externalType = other.getExternalType();
        if (this$externalType == null ? other$externalType != null : !((Object)this$externalType).equals(other$externalType)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Integer this$levelId = this.getLevelId();
        Integer other$levelId = other.getLevelId();
        if (this$levelId == null ? other$levelId != null : !((Object)this$levelId).equals(other$levelId)) {
            return false;
        }
        Boolean this$valid = this.getValid();
        Boolean other$valid = other.getValid();
        if (this$valid == null ? other$valid != null : !((Object)this$valid).equals(other$valid)) {
            return false;
        }
        Integer this$realSortId = this.getRealSortId();
        Integer other$realSortId = other.getRealSortId();
        if (this$realSortId == null ? other$realSortId != null : !((Object)this$realSortId).equals(other$realSortId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        if (this$description == null ? other$description != null : !this$description.equals(other$description)) {
            return false;
        }
        JSONArray this$customerProperties = this.getCustomerProperties();
        JSONArray other$customerProperties = other.getCustomerProperties();
        if (this$customerProperties == null ? other$customerProperties != null : !this$customerProperties.equals(other$customerProperties)) {
            return false;
        }
        String this$entityType = this.getEntityType();
        String other$entityType = other.getEntityType();
        if (this$entityType == null ? other$entityType != null : !this$entityType.equals(other$entityType)) {
            return false;
        }
        String this$fullName = this.getFullName();
        String other$fullName = other.getFullName();
        if (this$fullName == null ? other$fullName != null : !this$fullName.equals(other$fullName)) {
            return false;
        }
        String this$i18nNameWithLocale = this.getI18nNameWithLocale();
        String other$i18nNameWithLocale = other.getI18nNameWithLocale();
        if (this$i18nNameWithLocale == null ? other$i18nNameWithLocale != null : !this$i18nNameWithLocale.equals(other$i18nNameWithLocale)) {
            return false;
        }
        String this$dataI18nCategoryName = this.getDataI18nCategoryName();
        String other$dataI18nCategoryName = other.getDataI18nCategoryName();
        if (this$dataI18nCategoryName == null ? other$dataI18nCategoryName != null : !this$dataI18nCategoryName.equals(other$dataI18nCategoryName)) {
            return false;
        }
        String this$preName = this.getPreName();
        String other$preName = other.getPreName();
        return !(this$preName == null ? other$preName != null : !this$preName.equals(other$preName));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SeeyonLevels;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $orgAccountId = this.getOrgAccountId();
        result = result * 59 + ($orgAccountId == null ? 43 : ((Object)$orgAccountId).hashCode());
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Long $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        Integer $sortId = this.getSortId();
        result = result * 59 + ($sortId == null ? 43 : ((Object)$sortId).hashCode());
        Boolean $isDeleted = this.getIsDeleted();
        result = result * 59 + ($isDeleted == null ? 43 : ((Object)$isDeleted).hashCode());
        Boolean $enabled = this.getEnabled();
        result = result * 59 + ($enabled == null ? 43 : ((Object)$enabled).hashCode());
        Integer $externalType = this.getExternalType();
        result = result * 59 + ($externalType == null ? 43 : ((Object)$externalType).hashCode());
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Integer $levelId = this.getLevelId();
        result = result * 59 + ($levelId == null ? 43 : ((Object)$levelId).hashCode());
        Boolean $valid = this.getValid();
        result = result * 59 + ($valid == null ? 43 : ((Object)$valid).hashCode());
        Integer $realSortId = this.getRealSortId();
        result = result * 59 + ($realSortId == null ? 43 : ((Object)$realSortId).hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        JSONArray $customerProperties = this.getCustomerProperties();
        result = result * 59 + ($customerProperties == null ? 43 : $customerProperties.hashCode());
        String $entityType = this.getEntityType();
        result = result * 59 + ($entityType == null ? 43 : $entityType.hashCode());
        String $fullName = this.getFullName();
        result = result * 59 + ($fullName == null ? 43 : $fullName.hashCode());
        String $i18nNameWithLocale = this.getI18nNameWithLocale();
        result = result * 59 + ($i18nNameWithLocale == null ? 43 : $i18nNameWithLocale.hashCode());
        String $dataI18nCategoryName = this.getDataI18nCategoryName();
        result = result * 59 + ($dataI18nCategoryName == null ? 43 : $dataI18nCategoryName.hashCode());
        String $preName = this.getPreName();
        result = result * 59 + ($preName == null ? 43 : $preName.hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonLevels(orgAccountId=" + this.getOrgAccountId() + ", id=" + this.getId() + ", name=" + this.getName() + ", code=" + this.getCode() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", sortId=" + this.getSortId() + ", isDeleted=" + this.getIsDeleted() + ", enabled=" + this.getEnabled() + ", externalType=" + this.getExternalType() + ", status=" + this.getStatus() + ", description=" + this.getDescription() + ", customerProperties=" + this.getCustomerProperties() + ", levelId=" + this.getLevelId() + ", valid=" + this.getValid() + ", entityType=" + this.getEntityType() + ", fullName=" + this.getFullName() + ", i18nNameWithLocale=" + this.getI18nNameWithLocale() + ", dataI18nCategoryName=" + this.getDataI18nCategoryName() + ", realSortId=" + this.getRealSortId() + ", preName=" + this.getPreName() + ")";
    }
}

