/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils.excel;

public class ListBoxVO {
    private String[] textList;
    private int startRow;
    private int endRow;
    private int startCol;
    private int endCol;

    public String[] getTextList() {
        return this.textList;
    }

    public void setTextList(String[] textList) {
        this.textList = textList;
    }

    public int getStartRow() {
        return this.startRow;
    }

    public void setStartRow(int startRow) {
        this.startRow = startRow;
    }

    public int getEndRow() {
        return this.endRow;
    }

    public void setEndRow(int endRow) {
        this.endRow = endRow;
    }

    public int getStartCol() {
        return this.startCol;
    }

    public void setStartCol(int startCol) {
        this.startCol = startCol;
    }

    public int getEndCol() {
        return this.endCol;
    }

    public void setEndCol(int endCol) {
        this.endCol = endCol;
    }
}

