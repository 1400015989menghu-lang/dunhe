/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils.tree;

import java.util.List;

public interface InheritedNode<T> {
    public boolean isChildFrom(T var1);

    public boolean isBrother(T var1);

    public void addChildNode(T var1);

    public List<T> getChildren();
}

