/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.poi.ss.usermodel.Cell
 *  org.apache.poi.ss.usermodel.CellStyle
 */
package com.cornucopia.framework.utils.excel;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;

public interface ExcelCallBack {
    public void execute(int var1, int var2, Cell var3, CellStyle var4, Object var5) throws Exception;
}

