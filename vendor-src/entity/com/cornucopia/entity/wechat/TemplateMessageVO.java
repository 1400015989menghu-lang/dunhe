/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.wechat;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

@ApiModel(value="\u5fae\u4fe1\u6d88\u606f\u6a21\u677fVO\u5b9e\u4f53")
public class TemplateMessageVO {
    @ApiModelProperty(value="\u63a5\u6536\u4ebaopenId")
    private String openId;
    @ApiModelProperty(value="\u6d88\u606f\u6a21\u677fid")
    private String templateId;
    @ApiModelProperty(value="\u6d88\u606f\u6807\u9898")
    private String title;
    @ApiModelProperty(value="\u6d88\u606f\u5185\u5bb9")
    private List<String> contentList;
    @ApiModelProperty(value="\u5907\u6ce8")
    private String remark;

    public String getOpenId() {
        return this.openId;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public String getTitle() {
        return this.title;
    }

    public List<String> getContentList() {
        return this.contentList;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContentList(List<String> contentList) {
        this.contentList = contentList;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TemplateMessageVO)) {
            return false;
        }
        TemplateMessageVO other = (TemplateMessageVO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$openId = this.getOpenId();
        String other$openId = other.getOpenId();
        if (this$openId == null ? other$openId != null : !this$openId.equals(other$openId)) {
            return false;
        }
        String this$templateId = this.getTemplateId();
        String other$templateId = other.getTemplateId();
        if (this$templateId == null ? other$templateId != null : !this$templateId.equals(other$templateId)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        if (this$title == null ? other$title != null : !this$title.equals(other$title)) {
            return false;
        }
        List<String> this$contentList = this.getContentList();
        List<String> other$contentList = other.getContentList();
        if (this$contentList == null ? other$contentList != null : !((Object)this$contentList).equals(other$contentList)) {
            return false;
        }
        String this$remark = this.getRemark();
        String other$remark = other.getRemark();
        return !(this$remark == null ? other$remark != null : !this$remark.equals(other$remark));
    }

    protected boolean canEqual(Object other) {
        return other instanceof TemplateMessageVO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $openId = this.getOpenId();
        result = result * 59 + ($openId == null ? 43 : $openId.hashCode());
        String $templateId = this.getTemplateId();
        result = result * 59 + ($templateId == null ? 43 : $templateId.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        List<String> $contentList = this.getContentList();
        result = result * 59 + ($contentList == null ? 43 : ((Object)$contentList).hashCode());
        String $remark = this.getRemark();
        result = result * 59 + ($remark == null ? 43 : $remark.hashCode());
        return result;
    }

    public String toString() {
        return "TemplateMessageVO(openId=" + this.getOpenId() + ", templateId=" + this.getTemplateId() + ", title=" + this.getTitle() + ", contentList=" + this.getContentList() + ", remark=" + this.getRemark() + ")";
    }
}

