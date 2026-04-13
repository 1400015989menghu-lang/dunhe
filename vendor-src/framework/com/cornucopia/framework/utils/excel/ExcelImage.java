/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.utils.excel;

public class ExcelImage {
    Integer width = 12;
    Integer height = 10;
    String base64Img;
    Integer row = 0;
    Integer cell = 0;

    public Integer getWidth() {
        return this.width;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }

    public Integer getHeight() {
        return this.height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public String getBase64Img() {
        return this.base64Img;
    }

    public void setBase64Img(String base64Img) {
        this.base64Img = base64Img;
    }

    public Integer getRow() {
        return this.row;
    }

    public void setRow(Integer row) {
        this.row = row;
    }

    public Integer getCell() {
        return this.cell;
    }

    public void setCell(Integer cell) {
        this.cell = cell;
    }
}

