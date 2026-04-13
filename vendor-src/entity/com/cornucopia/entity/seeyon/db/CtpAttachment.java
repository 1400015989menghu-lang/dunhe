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
package com.cornucopia.entity.seeyon.db;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-seeyon-db-CtpAttachment")
@TableName(value="CTP_ATTACHMENT")
public class CtpAttachment
implements Serializable {
    @TableId(value="ID", type=IdType.INPUT)
    @ApiModelProperty(value="")
    private Long id;
    @TableField(value="REFERENCE")
    @ApiModelProperty(value="")
    private Long reference;
    @TableField(value="SUB_REFERENCE")
    @ApiModelProperty(value="")
    private Long subReference;
    @TableField(value="CATEGORY")
    @ApiModelProperty(value="")
    private Integer category;
    @TableField(value="TYPE")
    @ApiModelProperty(value="")
    private Integer type;
    @TableField(value="FILENAME")
    @ApiModelProperty(value="")
    private String filename;
    @TableField(value="FILE_URL")
    @ApiModelProperty(value="")
    private Long fileUrl;
    @TableField(value="MIME_TYPE")
    @ApiModelProperty(value="")
    private String mimeType;
    @TableField(value="CREATEDATE")
    @ApiModelProperty(value="")
    private Date createdate;
    @TableField(value="ATTACHMENT_SIZE")
    @ApiModelProperty(value="")
    private Long attachmentSize;
    @TableField(value="DESCRIPTION")
    @ApiModelProperty(value="")
    private String description;
    @TableField(value="GENESIS_ID")
    @ApiModelProperty(value="")
    private Long genesisId;
    @TableField(value="SORT")
    @ApiModelProperty(value="")
    private Integer sort;
    private static final long serialVersionUID = 1L;

    public Long getId() {
        return this.id;
    }

    public Long getReference() {
        return this.reference;
    }

    public Long getSubReference() {
        return this.subReference;
    }

    public Integer getCategory() {
        return this.category;
    }

    public Integer getType() {
        return this.type;
    }

    public String getFilename() {
        return this.filename;
    }

    public Long getFileUrl() {
        return this.fileUrl;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public Date getCreatedate() {
        return this.createdate;
    }

    public Long getAttachmentSize() {
        return this.attachmentSize;
    }

    public String getDescription() {
        return this.description;
    }

    public Long getGenesisId() {
        return this.genesisId;
    }

    public Integer getSort() {
        return this.sort;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setReference(Long reference) {
        this.reference = reference;
    }

    public void setSubReference(Long subReference) {
        this.subReference = subReference;
    }

    public void setCategory(Integer category) {
        this.category = category;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public void setFileUrl(Long fileUrl) {
        this.fileUrl = fileUrl;
    }

    public void setMimeType(String mimeType) {
        this.mimeType = mimeType;
    }

    public void setCreatedate(Date createdate) {
        this.createdate = createdate;
    }

    public void setAttachmentSize(Long attachmentSize) {
        this.attachmentSize = attachmentSize;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setGenesisId(Long genesisId) {
        this.genesisId = genesisId;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CtpAttachment)) {
            return false;
        }
        CtpAttachment other = (CtpAttachment)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Long this$reference = this.getReference();
        Long other$reference = other.getReference();
        if (this$reference == null ? other$reference != null : !((Object)this$reference).equals(other$reference)) {
            return false;
        }
        Long this$subReference = this.getSubReference();
        Long other$subReference = other.getSubReference();
        if (this$subReference == null ? other$subReference != null : !((Object)this$subReference).equals(other$subReference)) {
            return false;
        }
        Integer this$category = this.getCategory();
        Integer other$category = other.getCategory();
        if (this$category == null ? other$category != null : !((Object)this$category).equals(other$category)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)this$type).equals(other$type)) {
            return false;
        }
        Long this$fileUrl = this.getFileUrl();
        Long other$fileUrl = other.getFileUrl();
        if (this$fileUrl == null ? other$fileUrl != null : !((Object)this$fileUrl).equals(other$fileUrl)) {
            return false;
        }
        Long this$attachmentSize = this.getAttachmentSize();
        Long other$attachmentSize = other.getAttachmentSize();
        if (this$attachmentSize == null ? other$attachmentSize != null : !((Object)this$attachmentSize).equals(other$attachmentSize)) {
            return false;
        }
        Long this$genesisId = this.getGenesisId();
        Long other$genesisId = other.getGenesisId();
        if (this$genesisId == null ? other$genesisId != null : !((Object)this$genesisId).equals(other$genesisId)) {
            return false;
        }
        Integer this$sort = this.getSort();
        Integer other$sort = other.getSort();
        if (this$sort == null ? other$sort != null : !((Object)this$sort).equals(other$sort)) {
            return false;
        }
        String this$filename = this.getFilename();
        String other$filename = other.getFilename();
        if (this$filename == null ? other$filename != null : !this$filename.equals(other$filename)) {
            return false;
        }
        String this$mimeType = this.getMimeType();
        String other$mimeType = other.getMimeType();
        if (this$mimeType == null ? other$mimeType != null : !this$mimeType.equals(other$mimeType)) {
            return false;
        }
        Date this$createdate = this.getCreatedate();
        Date other$createdate = other.getCreatedate();
        if (this$createdate == null ? other$createdate != null : !((Object)this$createdate).equals(other$createdate)) {
            return false;
        }
        String this$description = this.getDescription();
        String other$description = other.getDescription();
        return !(this$description == null ? other$description != null : !this$description.equals(other$description));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CtpAttachment;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Long $reference = this.getReference();
        result = result * 59 + ($reference == null ? 43 : ((Object)$reference).hashCode());
        Long $subReference = this.getSubReference();
        result = result * 59 + ($subReference == null ? 43 : ((Object)$subReference).hashCode());
        Integer $category = this.getCategory();
        result = result * 59 + ($category == null ? 43 : ((Object)$category).hashCode());
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        Long $fileUrl = this.getFileUrl();
        result = result * 59 + ($fileUrl == null ? 43 : ((Object)$fileUrl).hashCode());
        Long $attachmentSize = this.getAttachmentSize();
        result = result * 59 + ($attachmentSize == null ? 43 : ((Object)$attachmentSize).hashCode());
        Long $genesisId = this.getGenesisId();
        result = result * 59 + ($genesisId == null ? 43 : ((Object)$genesisId).hashCode());
        Integer $sort = this.getSort();
        result = result * 59 + ($sort == null ? 43 : ((Object)$sort).hashCode());
        String $filename = this.getFilename();
        result = result * 59 + ($filename == null ? 43 : $filename.hashCode());
        String $mimeType = this.getMimeType();
        result = result * 59 + ($mimeType == null ? 43 : $mimeType.hashCode());
        Date $createdate = this.getCreatedate();
        result = result * 59 + ($createdate == null ? 43 : ((Object)$createdate).hashCode());
        String $description = this.getDescription();
        result = result * 59 + ($description == null ? 43 : $description.hashCode());
        return result;
    }

    public String toString() {
        return "CtpAttachment(id=" + this.getId() + ", reference=" + this.getReference() + ", subReference=" + this.getSubReference() + ", category=" + this.getCategory() + ", type=" + this.getType() + ", filename=" + this.getFilename() + ", fileUrl=" + this.getFileUrl() + ", mimeType=" + this.getMimeType() + ", createdate=" + this.getCreatedate() + ", attachmentSize=" + this.getAttachmentSize() + ", description=" + this.getDescription() + ", genesisId=" + this.getGenesisId() + ", sort=" + this.getSort() + ")";
    }
}

