/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package com.cornucopia.framework.utils.excel;

import com.cornucopia.framework.utils.excel.ExcelCallBack;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

public class ExcelModel {
    private String sheetName;
    private List<String> headerList;
    private List<String> bodys;
    private List<?> datas;
    private Class<?> dataCls;
    private ExcelCallBack callBack;
    private Map<String, BodyDataFormatter> formatterInfo;

    public String getSheetName() {
        return this.sheetName;
    }

    public void setSheetName(String sheetName) {
        this.sheetName = sheetName;
    }

    public void setHeaders(String ... headers) {
        String hh = StringUtils.join((Object[])headers, (String)",");
        ArrayList<String> headerList = new ArrayList<String>();
        headerList.add(hh);
        this.headerList = headerList;
    }

    public List<String> getBodys() {
        return this.bodys;
    }

    public void setBodys(List<String> bodys) {
        this.bodys = bodys;
    }

    public void setBodys(String ... bodys) {
        this.bodys = Arrays.asList(bodys);
    }

    public List<?> getDatas() {
        return this.datas;
    }

    public void setDatas(List<?> datas) {
        this.datas = datas;
    }

    public Class<?> getDataCls() {
        return this.dataCls;
    }

    public void setDataCls(Class<?> dataCls) {
        this.dataCls = dataCls;
    }

    public ExcelCallBack getCallBack() {
        return this.callBack;
    }

    public void setCallBack(ExcelCallBack callBack) {
        this.callBack = callBack;
    }

    public List<String> getHeaderList() {
        return this.headerList;
    }

    public void setHeaderList(List<String> headerList) {
        this.headerList = headerList;
    }

    public void setHeaderList(String ... headers) {
        this.headerList = Arrays.asList(headers);
    }

    public Map<String, BodyDataFormatter> getFormatterInfo() {
        return this.formatterInfo;
    }

    public void addBodyDataFormatter(String key, BodyDataFormatter bodyDataFormatter) {
        if (this.formatterInfo == null) {
            this.formatterInfo = new HashMap<String, BodyDataFormatter>();
        }
        this.formatterInfo.put(key, bodyDataFormatter);
    }

    public void addBodyDataFormatter(String[] keys, BodyDataFormatter bodyDataFormatter) {
        for (String key : keys) {
            this.addBodyDataFormatter(key, bodyDataFormatter);
        }
    }

    public static interface BodyDataFormatter {
        public Object format(String var1, Object var2);
    }
}

