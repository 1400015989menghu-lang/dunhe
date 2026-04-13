/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.exception;

import com.cornucopia.framework.exception.ApiException;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.framework.exception.ResponseState;

public class ResponseResultUtils {
    public static boolean isSuccess(ResponseResult responseResult) {
        return responseResult != null && responseResult.getState() == ResponseState.Success.getState();
    }

    public static boolean isFail(ResponseResult responseResult) {
        return responseResult == null || responseResult.getState() != ResponseState.Success.getState();
    }

    public static String getResultDesc(ResponseResult responseResult, String defaultStr) {
        if (responseResult == null) {
            return defaultStr;
        }
        return responseResult.getDesc();
    }

    public static <T> T getValue(ResponseResult<T> responseResult, boolean allowResponseNull) {
        if (responseResult == null) {
            if (allowResponseNull) {
                return null;
            }
            throw new ApiException("\u8c03\u7528\u6ca1\u6709\u8fd4\u56de\u6570\u636e\uff0c\u8bf7\u7a0d\u540e\u91cd\u8bd5\u3002");
        }
        if (responseResult.getState() != ResponseState.Success.getState()) {
            throw new ApiException("\u63a5\u53e3\u8c03\u7528\u5931\u8d25\uff0c\u8bf7\u7a0d\u540e\u91cd\u8bd5\uff1a" + responseResult.getDesc());
        }
        return responseResult.getValue();
    }
}

