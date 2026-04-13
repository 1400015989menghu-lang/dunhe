/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils.tree;

import com.cornucopia.framework.utils.tree.InheritedNode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class TreeUtils {
    public static <T extends InheritedNode> T getTree(T root, LinkedList<T> list) {
        LinkedList<InheritedNode> traversalList = new LinkedList<InheritedNode>();
        traversalList.push(root);
        while (list.size() != 0) {
            Iterator iterAll = list.iterator();
            while (iterAll.hasNext()) {
                InheritedNode ndInAll = (InheritedNode)iterAll.next();
                Iterator iterTrav = traversalList.iterator();
                int indInTrav = 0;
                boolean mate = false;
                while (iterTrav.hasNext()) {
                    InheritedNode ndInTrav = (InheritedNode)iterTrav.next();
                    if (!mate) {
                        if (ndInAll.isChildFrom(ndInTrav)) {
                            ndInTrav.addChildNode(ndInAll);
                            mate = true;
                        }
                    } else if (ndInAll.isBrother(ndInTrav)) break;
                    ++indInTrav;
                }
                if (!mate) continue;
                traversalList.add(indInTrav, ndInAll);
                iterAll.remove();
            }
        }
        InheritedNode root2 = (InheritedNode)traversalList.getFirst();
        return (T)root2;
    }

    public static <T extends InheritedNode> List<T> createDepthFirstTraversalList(T root) {
        ArrayList<InheritedNode> depthFirstTraversalList = new ArrayList<InheritedNode>();
        ArrayDeque<InheritedNode> stack = new ArrayDeque<InheritedNode>();
        stack.addFirst(root);
        InheritedNode node = null;
        while ((node = (InheritedNode)stack.pollFirst()) != null) {
            List<InheritedNode> sub = node.getChildren();
            if (sub != null && !sub.isEmpty()) {
                for (int i = 0; i < sub.size(); ++i) {
                    stack.addFirst(sub.get(i));
                }
            }
            depthFirstTraversalList.add(node);
        }
        return (List<T>)(List<?>)depthFirstTraversalList;
    }

    public static <T extends InheritedNode> List<T> findDepthFirstTraversalNode(T root, T target) {
        ArrayList<InheritedNode> depthFirstTraversalList = new ArrayList<InheritedNode>();
        ArrayDeque<InheritedNode> stack = new ArrayDeque<InheritedNode>();
        stack.addFirst(root);
        InheritedNode node = null;
        while ((node = (InheritedNode)stack.pollFirst()) != null) {
            List<InheritedNode> sub = node.getChildren();
            if (sub != null && !sub.isEmpty()) {
                for (int i = 0; i < sub.size(); ++i) {
                    stack.addFirst(sub.get(i));
                }
            }
            depthFirstTraversalList.add(node);
        }
        return (List<T>)(List<?>)depthFirstTraversalList;
    }

    public static <T extends InheritedNode> List<T> createBreadthFirstTraversalList(T root) {
        ArrayList<InheritedNode> depthFirstTraversalList = new ArrayList<InheritedNode>();
        ArrayDeque<InheritedNode> stack = new ArrayDeque<InheritedNode>();
        stack.addLast(root);
        InheritedNode node = null;
        while ((node = (InheritedNode)stack.pollFirst()) != null) {
            List<InheritedNode> sub = node.getChildren();
            if (sub != null && !sub.isEmpty()) {
                for (int i = 0; i < sub.size(); ++i) {
                    stack.addLast(sub.get(i));
                }
            }
            depthFirstTraversalList.add(node);
        }
        return (List<T>)(List<?>)depthFirstTraversalList;
    }

    public static <T extends InheritedNode> void printTreeByDepthFirstTraversal(T root) {
        List<T> depthFirstTraversalList = TreeUtils.createDepthFirstTraversalList(root);
        int[] deepList = new int[depthFirstTraversalList.size()];
        System.out.printf("%-5s", root);
        int deep = 1;
        deepList[0] = 1;
        block0: for (int i = 1; i < depthFirstTraversalList.size(); ++i) {
            if (depthFirstTraversalList.get(i).isChildFrom(depthFirstTraversalList.get(i - 1))) {
                deepList[i] = ++deep;
                System.out.printf("%-5s", depthFirstTraversalList.get(i));
                continue;
            }
            System.out.println();
            for (int j = i - 2; j >= 0; --j) {
                if (!depthFirstTraversalList.get(i).isChildFrom(depthFirstTraversalList.get(j))) continue;
                deepList[i] = deep = deepList[j] + 1;
                for (int k = 0; k < deep - 1; ++k) {
                    System.out.printf("%-5s", "");
                }
                System.out.printf("%-5s", depthFirstTraversalList.get(i));
                continue block0;
            }
        }
        System.out.println();
    }
}

