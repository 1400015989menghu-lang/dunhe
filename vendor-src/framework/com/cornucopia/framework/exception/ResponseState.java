/*
 * Decompiled with CFR 0.152.
 */
package com.cornucopia.framework.exception;

import java.util.HashMap;
import java.util.Map;

public enum ResponseState {
    Success(0, "\u6210\u529f"),
    Failure(1, "\u5931\u8d25"),
    TokenNotExist(2, "\u4f1a\u8bdd\u8fc7\u671f"),
    MissParameter(3, "\u7f3a\u5c11\u53c2\u6570"),
    ParamTypeError(4, "\u53c2\u6570\u7c7b\u578b\u9519\u8bef"),
    LoginOverTimes(5, "\u767b\u5f55\u6b21\u6570\u8d85\u8fc7\u9650\u5236"),
    ParamOutRange(6, "\u53c2\u6570\u8303\u56f4\u9519\u8bef"),
    AuthenticationFalse(7, "\u8ba4\u8bc1\u5931\u8d25"),
    ParamRegexValidateError(8, "\u6b63\u5219\u6821\u9a8c\u9519\u8bef"),
    AccountOrPasswordError(9, "\u8d26\u6237\u6216\u5bc6\u7801\u9519\u8bef"),
    DatabaseException(10, "\u6570\u636e\u5e93\u64cd\u4f5c\u5f02\u5e38"),
    ObjectNotExist(11, "\u5bf9\u8c61\u4e0d\u5b58\u5728"),
    AccountExist(12, "\u8d26\u6237\u5df2\u5b58\u5728"),
    AccountNotExist(13, "\u8d26\u6237\u4e0d\u5b58\u5728"),
    PasswordError(14, "\u5bc6\u7801\u4e0d\u6b63\u786e"),
    DatabaseNotAllowedDelete(15, "\u6570\u636e\u5df2\u4f7f\u7528\u4e0d\u80fd\u5220\u9664"),
    DatabaseDataUnique(16, "\u6570\u636e\u552f\u4e00\uff0c\u4e0d\u80fd\u518d\u6dfb\u52a0"),
    NameExist(17, "\u59d3\u540d\u91cd\u590d"),
    InfClosed(20, "\u63a5\u53e3\u5df2\u7ecf\u5173\u95ed"),
    FrameError(21, "\u62a5\u6587\u4f53\u683c\u5f0f\u6216\u53c2\u6570\u9519\u8bef"),
    FrameEmpty(22, "\u62a5\u6587\u4f53\u4e3a\u7a7a"),
    SignatureError(23, "\u7b7e\u540d\u9519\u8bef"),
    AccessKeyNOExist(24, "accessKey\u4e0d\u5b58\u5728"),
    AccountForbided(25, "\u7528\u6237\u5df2\u7ecf\u88ab\u7981\u6b62,\u8bf7\u8054\u7cfb\u7ba1\u7406\u5458"),
    SuccessFirst(26, "\u9996\u6b21\u767b\u5f55\u6210\u529f"),
    FailureSendMessage(27, "\u77ed\u4fe1\u53d1\u9001\u5931\u8d25"),
    ParamFormatError(28, "\u53c2\u6570\u683c\u5f0f\u9519\u8bef"),
    ServiceAccessException(30, "\u670d\u52a1\u8bbf\u95ee\u5f02\u5e38"),
    SyncFailure(31, "\u6570\u636e\u540c\u6b65\u5931\u8d25"),
    GraphValidateCodeError(32, "\u56fe\u5f62\u9a8c\u8bc1\u7801\u9519\u8bef"),
    LoginOverNum(33, "\u6ce8\u518c\u4eba\u6570\u8d85\u8fc7\u9650\u5236"),
    VerifyCodeNotExist(34, "\u83b7\u53d6\u56fe\u5f62\u9a8c\u8bc1\u7801\u5931\u8d25!"),
    SMSVerifyCodeError(35, "\u77ed\u4fe1\u9a8c\u8bc1\u7801\u9519\u8bef!"),
    PasswordTimeOut(36, "\u5bc6\u7801\u5931\u6548,\u8bf7\u8054\u7cfb\u7ba1\u7406\u5458"),
    PaymentRepeatedReportingError(61, "\u652f\u4ed8\u6d41\u6c34\u91cd\u590d\u4e0a\u62a5"),
    PaymentAmountWrongError(63, "\u652f\u4ed8\u6d41\u6c34\u4e0a\u62a5\u7684\u91d1\u989d\u4e0d\u6b63\u786e"),
    PaymentIdNotExistError(69, "\u652f\u4ed8\u6d41\u6c34ID\u4e0d\u5b58\u5728");

    private int state;
    private String desc;

    private ResponseState(int state, String desc) {
        this.state = state;
        this.desc = desc;
    }

    public int getState() {
        return this.state;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setState(int state) {
        this.state = state;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public static ResponseState getByState(int state) {
        ResponseState[] array = ResponseState.values();
        int start = 0;
        int end = array.length - 1;
        while (start <= end) {
            int midd = (start + end) / 2;
            int dt = array[midd].state;
            if (state > dt) {
                start = midd + 1;
                continue;
            }
            if (state < dt) {
                end = midd - 1;
                continue;
            }
            return array[midd];
        }
        return null;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("{\"state\":").append(this.state);
        builder.append(",\"desc\":\"").append(this.desc);
        builder.append("\"}");
        return builder.toString();
    }

    public Map<String, Object> toMap() {
        HashMap<String, Object> map = new HashMap<String, Object>();
        map.put("state", this.state);
        map.put("desc", this.desc);
        return map;
    }
}

