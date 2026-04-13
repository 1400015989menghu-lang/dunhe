/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.salary.po;

public class SalaryRank {
    private String rankId;
    private String levelId;
    private String levelCode;
    private String parentLevelId;
    private String categoryId;
    private String name;
    private String title;

    public String getRankId() {
        return this.rankId;
    }

    public String getLevelId() {
        return this.levelId;
    }

    public String getLevelCode() {
        return this.levelCode;
    }

    public String getParentLevelId() {
        return this.parentLevelId;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getName() {
        return this.name;
    }

    public String getTitle() {
        return this.title;
    }

    public void setRankId(String rankId) {
        this.rankId = rankId;
    }

    public void setLevelId(String levelId) {
        this.levelId = levelId;
    }

    public void setLevelCode(String levelCode) {
        this.levelCode = levelCode;
    }

    public void setParentLevelId(String parentLevelId) {
        this.parentLevelId = parentLevelId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SalaryRank)) {
            return false;
        }
        SalaryRank other = (SalaryRank)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$rankId = this.getRankId();
        String other$rankId = other.getRankId();
        if (this$rankId == null ? other$rankId != null : !this$rankId.equals(other$rankId)) {
            return false;
        }
        String this$levelId = this.getLevelId();
        String other$levelId = other.getLevelId();
        if (this$levelId == null ? other$levelId != null : !this$levelId.equals(other$levelId)) {
            return false;
        }
        String this$levelCode = this.getLevelCode();
        String other$levelCode = other.getLevelCode();
        if (this$levelCode == null ? other$levelCode != null : !this$levelCode.equals(other$levelCode)) {
            return false;
        }
        String this$parentLevelId = this.getParentLevelId();
        String other$parentLevelId = other.getParentLevelId();
        if (this$parentLevelId == null ? other$parentLevelId != null : !this$parentLevelId.equals(other$parentLevelId)) {
            return false;
        }
        String this$categoryId = this.getCategoryId();
        String other$categoryId = other.getCategoryId();
        if (this$categoryId == null ? other$categoryId != null : !this$categoryId.equals(other$categoryId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$title = this.getTitle();
        String other$title = other.getTitle();
        return !(this$title == null ? other$title != null : !this$title.equals(other$title));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SalaryRank;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $rankId = this.getRankId();
        result = result * 59 + ($rankId == null ? 43 : $rankId.hashCode());
        String $levelId = this.getLevelId();
        result = result * 59 + ($levelId == null ? 43 : $levelId.hashCode());
        String $levelCode = this.getLevelCode();
        result = result * 59 + ($levelCode == null ? 43 : $levelCode.hashCode());
        String $parentLevelId = this.getParentLevelId();
        result = result * 59 + ($parentLevelId == null ? 43 : $parentLevelId.hashCode());
        String $categoryId = this.getCategoryId();
        result = result * 59 + ($categoryId == null ? 43 : $categoryId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $title = this.getTitle();
        result = result * 59 + ($title == null ? 43 : $title.hashCode());
        return result;
    }

    public String toString() {
        return "SalaryRank(rankId=" + this.getRankId() + ", levelId=" + this.getLevelId() + ", levelCode=" + this.getLevelCode() + ", parentLevelId=" + this.getParentLevelId() + ", categoryId=" + this.getCategoryId() + ", name=" + this.getName() + ", title=" + this.getTitle() + ")";
    }
}

