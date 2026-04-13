/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 */
package com.cornucopia.framework.exception;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ApiModel(value="PageResult", description="\u5206\u9875\u8fd4\u56de\u5b9e\u4f53")
public class PageResult<T>
implements Serializable {
    private static final long serialVersionUID = -7438599270466894003L;
    @ApiModelProperty(value="\u5206\u9875\u9875\u7801")
    private int pageNum;
    @ApiModelProperty(value="\u5206\u9875\u5927\u5c0f")
    private int pageSize;
    @ApiModelProperty(value="\u603b\u6761\u6570")
    private long total;
    @ApiModelProperty(value="\u8fd4\u56de\u5217\u8868")
    private List<T> list;

    public PageResult() {
    }

    public PageResult(int pageNum, int pageSize, long total, List<T> list) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.total = total;
        this.list = list;
    }

    public int getPageNum() {
        return this.pageNum;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public long getTotal() {
        return this.total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public List<T> getList() {
        if (this.list == null) {
            return new ArrayList();
        }
        return this.list;
    }

    public void setList(List<T> list) {
        this.list = list;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("{");
        builder.append("\"total\":").append(this.total).append(",");
        builder.append("\"list\":");
        builder.append("[");
        List<T> dataList = this.getList();
        Integer size = dataList.size();
        for (int i = 0; i < size; ++i) {
            if (i == size - 1) {
                builder.append(dataList.get(i));
                continue;
            }
            builder.append(dataList.get(i));
            builder.append(",");
        }
        builder.append("]");
        builder.append("}");
        return builder.toString();
    }
}

