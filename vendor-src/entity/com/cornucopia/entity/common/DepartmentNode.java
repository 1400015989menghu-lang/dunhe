/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.cornucopia.framework.utils.tree.InheritedNode
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.common;

import com.cornucopia.framework.utils.tree.InheritedNode;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.List;

@ApiModel(value="DepartmentNode", description="\u90e8\u95e8\u8282\u70b9\u5b9e\u4f53")
public class DepartmentNode
implements InheritedNode<DepartmentNode> {
    @ApiModelProperty(value="\u90e8\u95e8ID")
    private Long departmentId;
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String departmentName;
    @ApiModelProperty(value="\u7236\u7ea7\u90e8\u95e8ID")
    private Long parentId;
    @ApiModelProperty(value="\u5f53\u524d\u90e8\u95e8\u5c42\u7ea7")
    private Integer level;
    @ApiModelProperty(value="\u8fd0\u8425\u5546ID")
    private Long operationId;
    @ApiModelProperty(value="\u5b50\u8282\u70b9")
    private List<DepartmentNode> childNodes;

    public DepartmentNode(Long departmentId, String departmentName, Long parentId, Integer level, Long operationId) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.parentId = parentId;
        this.level = level;
        this.operationId = operationId;
    }

    public boolean isChildFrom(DepartmentNode node) {
        return this.parentId.longValue() == node.getDepartmentId().longValue();
    }

    public boolean isBrother(DepartmentNode node) {
        return this.parentId.longValue() == node.getParentId().longValue();
    }

    public void addChildNode(DepartmentNode node) {
        if (this.childNodes == null) {
            this.childNodes = new ArrayList<DepartmentNode>();
        }
        this.childNodes.add(node);
    }

    public List<DepartmentNode> getChildren() {
        return this.childNodes;
    }

    public DepartmentNode() {
    }

    public Long getDepartmentId() {
        return this.departmentId;
    }

    public String getDepartmentName() {
        return this.departmentName;
    }

    public Long getParentId() {
        return this.parentId;
    }

    public Integer getLevel() {
        return this.level;
    }

    public Long getOperationId() {
        return this.operationId;
    }

    public List<DepartmentNode> getChildNodes() {
        return this.childNodes;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public void setOperationId(Long operationId) {
        this.operationId = operationId;
    }

    public void setChildNodes(List<DepartmentNode> childNodes) {
        this.childNodes = childNodes;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DepartmentNode)) {
            return false;
        }
        DepartmentNode other = (DepartmentNode)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$departmentId = this.getDepartmentId();
        Long other$departmentId = other.getDepartmentId();
        if (this$departmentId == null ? other$departmentId != null : !((Object)this$departmentId).equals(other$departmentId)) {
            return false;
        }
        Long this$parentId = this.getParentId();
        Long other$parentId = other.getParentId();
        if (this$parentId == null ? other$parentId != null : !((Object)this$parentId).equals(other$parentId)) {
            return false;
        }
        Integer this$level = this.getLevel();
        Integer other$level = other.getLevel();
        if (this$level == null ? other$level != null : !((Object)this$level).equals(other$level)) {
            return false;
        }
        Long this$operationId = this.getOperationId();
        Long other$operationId = other.getOperationId();
        if (this$operationId == null ? other$operationId != null : !((Object)this$operationId).equals(other$operationId)) {
            return false;
        }
        String this$departmentName = this.getDepartmentName();
        String other$departmentName = other.getDepartmentName();
        if (this$departmentName == null ? other$departmentName != null : !this$departmentName.equals(other$departmentName)) {
            return false;
        }
        List<DepartmentNode> this$childNodes = this.getChildNodes();
        List<DepartmentNode> other$childNodes = other.getChildNodes();
        return !(this$childNodes == null ? other$childNodes != null : !((Object)this$childNodes).equals(other$childNodes));
    }

    protected boolean canEqual(Object other) {
        return other instanceof DepartmentNode;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $departmentId = this.getDepartmentId();
        result = result * 59 + ($departmentId == null ? 43 : ((Object)$departmentId).hashCode());
        Long $parentId = this.getParentId();
        result = result * 59 + ($parentId == null ? 43 : ((Object)$parentId).hashCode());
        Integer $level = this.getLevel();
        result = result * 59 + ($level == null ? 43 : ((Object)$level).hashCode());
        Long $operationId = this.getOperationId();
        result = result * 59 + ($operationId == null ? 43 : ((Object)$operationId).hashCode());
        String $departmentName = this.getDepartmentName();
        result = result * 59 + ($departmentName == null ? 43 : $departmentName.hashCode());
        List<DepartmentNode> $childNodes = this.getChildNodes();
        result = result * 59 + ($childNodes == null ? 43 : ((Object)$childNodes).hashCode());
        return result;
    }

    public String toString() {
        return "DepartmentNode(departmentId=" + this.getDepartmentId() + ", departmentName=" + this.getDepartmentName() + ", parentId=" + this.getParentId() + ", level=" + this.getLevel() + ", operationId=" + this.getOperationId() + ", childNodes=" + this.getChildNodes() + ")";
    }
}

