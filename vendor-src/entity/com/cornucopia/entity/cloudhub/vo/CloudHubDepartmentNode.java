/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.cornucopia.framework.utils.tree.InheritedNode
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.entity.cloudhub.vo;

import com.cornucopia.framework.utils.tree.InheritedNode;
import io.swagger.annotations.ApiModelProperty;
import java.util.ArrayList;
import java.util.List;

public class CloudHubDepartmentNode
implements InheritedNode<CloudHubDepartmentNode> {
    @ApiModelProperty(value="")
    private String orgId;
    @ApiModelProperty(value="\u90e8\u95e8\u540d\u79f0")
    private String name;
    @ApiModelProperty(value="\u90e8\u95e8\u8def\u5f84")
    private String department;
    @ApiModelProperty(value="\u7236\u90e8\u95e8id")
    private String parentId;
    @ApiModelProperty(value="\u5f53\u524d\u90e8\u95e8\u5c42\u7ea7")
    private Integer level;
    @ApiModelProperty(value="\u5b50\u8282\u70b9")
    private List<CloudHubDepartmentNode> childNodes;

    public CloudHubDepartmentNode(String orgId, String name, String department, String parentId, Integer level) {
        this.orgId = orgId;
        this.name = name;
        this.department = department;
        this.parentId = parentId;
        this.level = level;
    }

    public boolean isChildFrom(CloudHubDepartmentNode node) {
        return this.parentId.equals(node.getOrgId());
    }

    public boolean isBrother(CloudHubDepartmentNode node) {
        return this.parentId.equals(node.getParentId());
    }

    public void addChildNode(CloudHubDepartmentNode node) {
        if (this.childNodes == null) {
            this.childNodes = new ArrayList<CloudHubDepartmentNode>();
        }
        this.childNodes.add(node);
    }

    public List<CloudHubDepartmentNode> getChildren() {
        return this.childNodes;
    }

    public CloudHubDepartmentNode() {
    }

    public String getOrgId() {
        return this.orgId;
    }

    public String getName() {
        return this.name;
    }

    public String getDepartment() {
        return this.department;
    }

    public String getParentId() {
        return this.parentId;
    }

    public Integer getLevel() {
        return this.level;
    }

    public List<CloudHubDepartmentNode> getChildNodes() {
        return this.childNodes;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public void setChildNodes(List<CloudHubDepartmentNode> childNodes) {
        this.childNodes = childNodes;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CloudHubDepartmentNode)) {
            return false;
        }
        CloudHubDepartmentNode other = (CloudHubDepartmentNode)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$level = this.getLevel();
        Integer other$level = other.getLevel();
        if (this$level == null ? other$level != null : !((Object)this$level).equals(other$level)) {
            return false;
        }
        String this$orgId = this.getOrgId();
        String other$orgId = other.getOrgId();
        if (this$orgId == null ? other$orgId != null : !this$orgId.equals(other$orgId)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$department = this.getDepartment();
        String other$department = other.getDepartment();
        if (this$department == null ? other$department != null : !this$department.equals(other$department)) {
            return false;
        }
        String this$parentId = this.getParentId();
        String other$parentId = other.getParentId();
        if (this$parentId == null ? other$parentId != null : !this$parentId.equals(other$parentId)) {
            return false;
        }
        List<CloudHubDepartmentNode> this$childNodes = this.getChildNodes();
        List<CloudHubDepartmentNode> other$childNodes = other.getChildNodes();
        return !(this$childNodes == null ? other$childNodes != null : !((Object)this$childNodes).equals(other$childNodes));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CloudHubDepartmentNode;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $level = this.getLevel();
        result = result * 59 + ($level == null ? 43 : ((Object)$level).hashCode());
        String $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : $orgId.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $department = this.getDepartment();
        result = result * 59 + ($department == null ? 43 : $department.hashCode());
        String $parentId = this.getParentId();
        result = result * 59 + ($parentId == null ? 43 : $parentId.hashCode());
        List<CloudHubDepartmentNode> $childNodes = this.getChildNodes();
        result = result * 59 + ($childNodes == null ? 43 : ((Object)$childNodes).hashCode());
        return result;
    }

    public String toString() {
        return "CloudHubDepartmentNode(orgId=" + this.getOrgId() + ", name=" + this.getName() + ", department=" + this.getDepartment() + ", parentId=" + this.getParentId() + ", level=" + this.getLevel() + ", childNodes=" + this.getChildNodes() + ")";
    }
}

