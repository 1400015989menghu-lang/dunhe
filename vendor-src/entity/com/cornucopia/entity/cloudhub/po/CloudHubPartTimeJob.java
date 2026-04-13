/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.entity.cloudhub.po;

public class CloudHubPartTimeJob {
    private String openId;
    private String jobTitle;
    private String weights;
    private String orgId;

    public String getOpenId() {
        return this.openId;
    }

    public String getJobTitle() {
        return this.jobTitle;
    }

    public String getWeights() {
        return this.weights;
    }

    public String getOrgId() {
        return this.orgId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public void setWeights(String weights) {
        this.weights = weights;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CloudHubPartTimeJob)) {
            return false;
        }
        CloudHubPartTimeJob other = (CloudHubPartTimeJob)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$openId = this.getOpenId();
        String other$openId = other.getOpenId();
        if (this$openId == null ? other$openId != null : !this$openId.equals(other$openId)) {
            return false;
        }
        String this$jobTitle = this.getJobTitle();
        String other$jobTitle = other.getJobTitle();
        if (this$jobTitle == null ? other$jobTitle != null : !this$jobTitle.equals(other$jobTitle)) {
            return false;
        }
        String this$weights = this.getWeights();
        String other$weights = other.getWeights();
        if (this$weights == null ? other$weights != null : !this$weights.equals(other$weights)) {
            return false;
        }
        String this$orgId = this.getOrgId();
        String other$orgId = other.getOrgId();
        return !(this$orgId == null ? other$orgId != null : !this$orgId.equals(other$orgId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CloudHubPartTimeJob;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $openId = this.getOpenId();
        result = result * 59 + ($openId == null ? 43 : $openId.hashCode());
        String $jobTitle = this.getJobTitle();
        result = result * 59 + ($jobTitle == null ? 43 : $jobTitle.hashCode());
        String $weights = this.getWeights();
        result = result * 59 + ($weights == null ? 43 : $weights.hashCode());
        String $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : $orgId.hashCode());
        return result;
    }

    public String toString() {
        return "CloudHubPartTimeJob(openId=" + this.getOpenId() + ", jobTitle=" + this.getJobTitle() + ", weights=" + this.getWeights() + ", orgId=" + this.getOrgId() + ")";
    }
}

