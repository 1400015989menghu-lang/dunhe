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
package com.cornucopia.entity.hose.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="HoseStaffs", description="\u6613\u5feb\u62a5\u5458\u5de5\u5b9e\u4f53")
@TableName(value="t_hose_staffs")
public class HoseStaffs
implements Serializable {
    @TableId(value="id", type=IdType.INPUT)
    @ApiModelProperty(value="\u5458\u5de5id")
    private String id;
    @TableField(value="name")
    @ApiModelProperty(value="\u59d3\u540d")
    private String name;
    @TableField(value="code")
    @ApiModelProperty(value="\u5de5\u53f7")
    private String code;
    @TableField(value="cellphone")
    @ApiModelProperty(value="\u624b\u673a\u53f7")
    private String cellphone;
    @TableField(value="email")
    @ApiModelProperty(value="\u7535\u5b50\u90ae\u7bb1")
    private String email;
    @TableField(value="note")
    @ApiModelProperty(value="\u5907\u6ce8")
    private String note;
    @TableField(value="departments")
    @ApiModelProperty(value="\u6240\u5728\u90e8\u95e8")
    private String departments;
    @TableField(value="active")
    @ApiModelProperty(value="\u662f\u5426\u542f\u7528")
    private Boolean active;
    @TableField(value="userid")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u5e73\u53f0\u7684id")
    private String userid;
    @TableField(value="`channel`")
    @ApiModelProperty(value="\u6e20\u9053")
    private String channel;
    @TableField(value="thirdId")
    @ApiModelProperty(value="")
    private String thirdId;
    @TableField(value="thirdDepartmentId")
    @ApiModelProperty(value="")
    private String thirdDepartmentId;
    @TableField(value="createTime")
    @ApiModelProperty(value="\u521b\u5efa\u65f6\u95f4")
    private Date createTime;
    @TableField(value="updateTime")
    @ApiModelProperty(value="\u66f4\u65b0\u65f6\u95f4")
    private Date updateTime;
    @TableField(value="d")
    @ApiModelProperty(value="\u5220\u9664\u6807\u8bb0")
    private Integer d;
    private static final long serialVersionUID = 1L;

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getCode() {
        return this.code;
    }

    public String getCellphone() {
        return this.cellphone;
    }

    public String getEmail() {
        return this.email;
    }

    public String getNote() {
        return this.note;
    }

    public String getDepartments() {
        return this.departments;
    }

    public Boolean getActive() {
        return this.active;
    }

    public String getUserid() {
        return this.userid;
    }

    public String getChannel() {
        return this.channel;
    }

    public String getThirdId() {
        return this.thirdId;
    }

    public String getThirdDepartmentId() {
        return this.thirdDepartmentId;
    }

    public Date getCreateTime() {
        return this.createTime;
    }

    public Date getUpdateTime() {
        return this.updateTime;
    }

    public Integer getD() {
        return this.d;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setCellphone(String cellphone) {
        this.cellphone = cellphone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setDepartments(String departments) {
        this.departments = departments;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public void setUserid(String userid) {
        this.userid = userid;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public void setThirdId(String thirdId) {
        this.thirdId = thirdId;
    }

    public void setThirdDepartmentId(String thirdDepartmentId) {
        this.thirdDepartmentId = thirdDepartmentId;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    public void setD(Integer d) {
        this.d = d;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HoseStaffs)) {
            return false;
        }
        HoseStaffs other = (HoseStaffs)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$active = this.getActive();
        Boolean other$active = other.getActive();
        if (this$active == null ? other$active != null : !((Object)this$active).equals(other$active)) {
            return false;
        }
        Integer this$d = this.getD();
        Integer other$d = other.getD();
        if (this$d == null ? other$d != null : !((Object)this$d).equals(other$d)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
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
        String this$cellphone = this.getCellphone();
        String other$cellphone = other.getCellphone();
        if (this$cellphone == null ? other$cellphone != null : !this$cellphone.equals(other$cellphone)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$note = this.getNote();
        String other$note = other.getNote();
        if (this$note == null ? other$note != null : !this$note.equals(other$note)) {
            return false;
        }
        String this$departments = this.getDepartments();
        String other$departments = other.getDepartments();
        if (this$departments == null ? other$departments != null : !this$departments.equals(other$departments)) {
            return false;
        }
        String this$userid = this.getUserid();
        String other$userid = other.getUserid();
        if (this$userid == null ? other$userid != null : !this$userid.equals(other$userid)) {
            return false;
        }
        String this$channel = this.getChannel();
        String other$channel = other.getChannel();
        if (this$channel == null ? other$channel != null : !this$channel.equals(other$channel)) {
            return false;
        }
        String this$thirdId = this.getThirdId();
        String other$thirdId = other.getThirdId();
        if (this$thirdId == null ? other$thirdId != null : !this$thirdId.equals(other$thirdId)) {
            return false;
        }
        String this$thirdDepartmentId = this.getThirdDepartmentId();
        String other$thirdDepartmentId = other.getThirdDepartmentId();
        if (this$thirdDepartmentId == null ? other$thirdDepartmentId != null : !this$thirdDepartmentId.equals(other$thirdDepartmentId)) {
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
        return other instanceof HoseStaffs;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $active = this.getActive();
        result = result * 59 + ($active == null ? 43 : ((Object)$active).hashCode());
        Integer $d = this.getD();
        result = result * 59 + ($d == null ? 43 : ((Object)$d).hashCode());
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $cellphone = this.getCellphone();
        result = result * 59 + ($cellphone == null ? 43 : $cellphone.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $note = this.getNote();
        result = result * 59 + ($note == null ? 43 : $note.hashCode());
        String $departments = this.getDepartments();
        result = result * 59 + ($departments == null ? 43 : $departments.hashCode());
        String $userid = this.getUserid();
        result = result * 59 + ($userid == null ? 43 : $userid.hashCode());
        String $channel = this.getChannel();
        result = result * 59 + ($channel == null ? 43 : $channel.hashCode());
        String $thirdId = this.getThirdId();
        result = result * 59 + ($thirdId == null ? 43 : $thirdId.hashCode());
        String $thirdDepartmentId = this.getThirdDepartmentId();
        result = result * 59 + ($thirdDepartmentId == null ? 43 : $thirdDepartmentId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "HoseStaffs(id=" + this.getId() + ", name=" + this.getName() + ", code=" + this.getCode() + ", cellphone=" + this.getCellphone() + ", email=" + this.getEmail() + ", note=" + this.getNote() + ", departments=" + this.getDepartments() + ", active=" + this.getActive() + ", userid=" + this.getUserid() + ", channel=" + this.getChannel() + ", thirdId=" + this.getThirdId() + ", thirdDepartmentId=" + this.getThirdDepartmentId() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", d=" + this.getD() + ")";
    }
}

