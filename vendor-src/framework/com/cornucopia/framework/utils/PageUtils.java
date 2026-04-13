/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.pagehelper.PageHelper
 *  com.github.pagehelper.PageInfo
 */
package com.cornucopia.framework.utils;

import com.cornucopia.framework.exception.PageResult;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import java.util.List;

public class PageUtils {
    private static int DEFAULT_SIZE = 10;
    private static int DEFAULT_NUM = 1;

    public static void startPage(Integer pageNum, Integer pageSize) {
        pageNum = PageUtils.checkPageNum(pageNum);
        pageSize = PageUtils.checkPageSize(pageSize);
        PageHelper.startPage((int)pageNum, (int)pageSize);
    }

    public static <T> PageResult<T> getPageResult(List<T> list) {
        PageInfo pageInfo = new PageInfo(list);
        PageResult<T> pageResult = new PageResult<T>();
        pageResult.setPageNum(pageInfo.getPageNum());
        pageResult.setPageSize(pageInfo.getPageSize());
        pageResult.setTotal(pageInfo.getTotal());
        pageResult.setList(list);
        return pageResult;
    }

    public static Integer checkPageSize(Integer pageSize) {
        if (pageSize == null || pageSize <= 0) {
            return DEFAULT_SIZE;
        }
        return pageSize;
    }

    public static Integer checkPageNum(Integer pageNum) {
        if (pageNum == null || pageNum <= 0) {
            return DEFAULT_NUM;
        }
        return pageNum;
    }
}

