/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.hose.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.List;

@ApiModel(value="StaffIdsReq", description="\u67e5\u8be2\u5458\u5de5VO")
public class StaffIdsReq {
    @ApiModelProperty(value="\u67e5\u8be2\u65b9\u5f0f(STAFFID:\u5458\u5de5ID\uff0cCODE:\u5de5\u53f7\uff0cMAIL:\u90ae\u7bb1\uff0cCELLPHONE:\u624b\u673a\u53f7\uff0cUSERID:\u7b2c\u4e09\u65b9ID)")
    private String type;
    @ApiModelProperty(value="\u8981\u67e5\u8be2\u6761\u4ef6\u503c")
    private List<String> conditionIds;

    public String getType() {
        return this.type;
    }

    public List<String> getConditionIds() {
        return this.conditionIds;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setConditionIds(List<String> conditionIds) {
        this.conditionIds = conditionIds;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StaffIdsReq)) {
            return false;
        }
        StaffIdsReq other = (StaffIdsReq)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$type = this.getType();
        String other$type = other.getType();
        if (this$type == null ? other$type != null : !this$type.equals(other$type)) {
            return false;
        }
        List<String> this$conditionIds = this.getConditionIds();
        List<String> other$conditionIds = other.getConditionIds();
        return !(this$conditionIds == null ? other$conditionIds != null : !((Object)this$conditionIds).equals(other$conditionIds));
    }

    protected boolean canEqual(Object other) {
        return other instanceof StaffIdsReq;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $type = this.getType();
        result = result * 59 + ($type == null ? 43 : $type.hashCode());
        List<String> $conditionIds = this.getConditionIds();
        result = result * 59 + ($conditionIds == null ? 43 : ((Object)$conditionIds).hashCode());
        return result;
    }

    public String toString() {
        return "StaffIdsReq(type=" + this.getType() + ", conditionIds=" + this.getConditionIds() + ")";
    }
}

