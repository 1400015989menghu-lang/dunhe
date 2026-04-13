/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.baomidou.mybatisplus.annotation.TableField
 *  com.baomidou.mybatisplus.annotation.TableName
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.beisen.po;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.Date;

@ApiModel(value="com-cornucopia-entity-beisen-po-BeisenEmpsubset")
@TableName(value="t_beisen_empsubset")
public class BeisenEmpsubset
implements Serializable {
    @TableField(value="userId")
    @ApiModelProperty(value="\u7528\u6237id")
    private String userId;
    @TableField(value="year")
    @ApiModelProperty(value="\u5e74")
    private String year;
    @TableField(value="period")
    @ApiModelProperty(value="\u5468\u671f")
    private String period;
    @TableField(value="activityName")
    @ApiModelProperty(value="\u6d3b\u52a8\u540d\u79f0")
    private String activityName;
    @TableField(value="score")
    @ApiModelProperty(value="\u6700\u7ec8\u5f97\u5206")
    private String score;
    @TableField(value="scoreGrade")
    @ApiModelProperty(value="\u603b\u7b49\u7ea7")
    private String scoreGrade;
    @TableField(value="thirdUserId")
    @ApiModelProperty(value="\u7b2c\u4e09\u65b9\u7528\u6237id")
    private String thirdUserId;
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

    public String getUserId() {
        return this.userId;
    }

    public String getYear() {
        return this.year;
    }

    public String getPeriod() {
        return this.period;
    }

    public String getActivityName() {
        return this.activityName;
    }

    public String getScore() {
        return this.score;
    }

    public String getScoreGrade() {
        return this.scoreGrade;
    }

    public String getThirdUserId() {
        return this.thirdUserId;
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

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setPeriod(String period) {
        this.period = period;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public void setScoreGrade(String scoreGrade) {
        this.scoreGrade = scoreGrade;
    }

    public void setThirdUserId(String thirdUserId) {
        this.thirdUserId = thirdUserId;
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
        if (!(o instanceof BeisenEmpsubset)) {
            return false;
        }
        BeisenEmpsubset other = (BeisenEmpsubset)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Boolean this$isDelete = this.getIsDelete();
        Boolean other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !((Object)this$isDelete).equals(other$isDelete)) {
            return false;
        }
        String this$userId = this.getUserId();
        String other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) {
            return false;
        }
        String this$year = this.getYear();
        String other$year = other.getYear();
        if (this$year == null ? other$year != null : !this$year.equals(other$year)) {
            return false;
        }
        String this$period = this.getPeriod();
        String other$period = other.getPeriod();
        if (this$period == null ? other$period != null : !this$period.equals(other$period)) {
            return false;
        }
        String this$activityName = this.getActivityName();
        String other$activityName = other.getActivityName();
        if (this$activityName == null ? other$activityName != null : !this$activityName.equals(other$activityName)) {
            return false;
        }
        String this$score = this.getScore();
        String other$score = other.getScore();
        if (this$score == null ? other$score != null : !this$score.equals(other$score)) {
            return false;
        }
        String this$scoreGrade = this.getScoreGrade();
        String other$scoreGrade = other.getScoreGrade();
        if (this$scoreGrade == null ? other$scoreGrade != null : !this$scoreGrade.equals(other$scoreGrade)) {
            return false;
        }
        String this$thirdUserId = this.getThirdUserId();
        String other$thirdUserId = other.getThirdUserId();
        if (this$thirdUserId == null ? other$thirdUserId != null : !this$thirdUserId.equals(other$thirdUserId)) {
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
        return other instanceof BeisenEmpsubset;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Boolean $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : ((Object)$isDelete).hashCode());
        String $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : $userId.hashCode());
        String $year = this.getYear();
        result = result * 59 + ($year == null ? 43 : $year.hashCode());
        String $period = this.getPeriod();
        result = result * 59 + ($period == null ? 43 : $period.hashCode());
        String $activityName = this.getActivityName();
        result = result * 59 + ($activityName == null ? 43 : $activityName.hashCode());
        String $score = this.getScore();
        result = result * 59 + ($score == null ? 43 : $score.hashCode());
        String $scoreGrade = this.getScoreGrade();
        result = result * 59 + ($scoreGrade == null ? 43 : $scoreGrade.hashCode());
        String $thirdUserId = this.getThirdUserId();
        result = result * 59 + ($thirdUserId == null ? 43 : $thirdUserId.hashCode());
        Date $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : ((Object)$createTime).hashCode());
        Date $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : ((Object)$updateTime).hashCode());
        return result;
    }

    public String toString() {
        return "BeisenEmpsubset(userId=" + this.getUserId() + ", year=" + this.getYear() + ", period=" + this.getPeriod() + ", activityName=" + this.getActivityName() + ", score=" + this.getScore() + ", scoreGrade=" + this.getScoreGrade() + ", thirdUserId=" + this.getThirdUserId() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", isDelete=" + this.getIsDelete() + ")";
    }
}

