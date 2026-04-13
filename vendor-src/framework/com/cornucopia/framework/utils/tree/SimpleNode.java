/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils.tree;

import com.cornucopia.framework.utils.tree.InheritedNode;
import java.util.ArrayList;
import java.util.List;

public class SimpleNode
implements InheritedNode<SimpleNode> {
    private String id;
    private String fid;
    private List<SimpleNode> subSimpleNodeList;

    public SimpleNode(String id, String fid) {
        this.id = id;
        this.fid = fid;
    }

    public void addSubSimpleNode(SimpleNode subSimpleNode) {
    }

    public String toString() {
        return this.id;
    }

    @Override
    public void addChildNode(SimpleNode node) {
        if (this.subSimpleNodeList == null) {
            this.subSimpleNodeList = new ArrayList<SimpleNode>();
        }
        this.subSimpleNodeList.add(node);
    }

    @Override
    public List<SimpleNode> getChildren() {
        return this.subSimpleNodeList;
    }

    @Override
    public boolean isBrother(SimpleNode node) {
        return this.fid.equals(node.getFid());
    }

    @Override
    public boolean isChildFrom(SimpleNode node) {
        return this.fid.equals(node.getId());
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFid() {
        return this.fid;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }
}

