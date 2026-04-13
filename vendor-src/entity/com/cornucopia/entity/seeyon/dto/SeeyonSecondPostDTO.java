/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.seeyon.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(value="SeeyonSecondPostDTO", description="\u81f4\u8fdcOA\u526f\u5c97DTO")
public class SeeyonSecondPostDTO {
    @ApiModelProperty(value="\u6210\u5458id")
    private Long memberId;
    @ApiModelProperty(value="\u90e8\u95e8id")
    private Long depId;

    public Long getMemberId() {
        return this.memberId;
    }

    public Long getDepId() {
        return this.depId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public void setDepId(Long depId) {
        this.depId = depId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SeeyonSecondPostDTO)) {
            return false;
        }
        SeeyonSecondPostDTO other = (SeeyonSecondPostDTO)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$memberId = this.getMemberId();
        Long other$memberId = other.getMemberId();
        if (this$memberId == null ? other$memberId != null : !((Object)this$memberId).equals(other$memberId)) {
            return false;
        }
        Long this$depId = this.getDepId();
        Long other$depId = other.getDepId();
        return !(this$depId == null ? other$depId != null : !((Object)this$depId).equals(other$depId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SeeyonSecondPostDTO;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $memberId = this.getMemberId();
        result = result * 59 + ($memberId == null ? 43 : ((Object)$memberId).hashCode());
        Long $depId = this.getDepId();
        result = result * 59 + ($depId == null ? 43 : ((Object)$depId).hashCode());
        return result;
    }

    public String toString() {
        return "SeeyonSecondPostDTO(memberId=" + this.getMemberId() + ", depId=" + this.getDepId() + ")";
    }
}

