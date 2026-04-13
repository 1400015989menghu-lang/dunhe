/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.annotations.ApiModel
 *  io.swagger.annotations.ApiModelProperty
 *  org.springframework.util.StringUtils
 */
package com.cornucopia.framework.exception;

import com.cornucopia.framework.exception.ResponseState;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import java.util.HashMap;
import java.util.Map;
import org.springframework.util.StringUtils;

@ApiModel(value="ResponseResult", description="\u7edf\u4e00\u8fd4\u56de\u5b9e\u4f53")
public class ResponseResult<T> {
    @ApiModelProperty(value="\u72b6\u6001\u7801")
    private int state;
    @ApiModelProperty(value="\u72b6\u6001\u63cf\u8ff0")
    private String desc;
    @ApiModelProperty(value="\u8fd4\u56de\u503c")
    private T value;

    public ResponseResult() {
        this.state = 0;
        this.desc = "success";
    }

    public ResponseResult(T value) {
        this();
        this.value = value;
    }

    public ResponseResult(ResponseState responseState) {
        this.state = responseState.getState();
        this.desc = responseState.getDesc();
    }

    public ResponseResult(int state, String desc) {
        this.state = state;
        this.desc = desc;
    }

    public ResponseResult(int state, String desc, T value) {
        this.state = state;
        this.desc = desc;
        this.value = value;
    }

    public static <T> ResponseResult<T> replySuccess() {
        return ResponseResult.replyState(ResponseState.Success);
    }

    public static <T> ResponseResult<T> replySuccess(T value) {
        return ResponseResult.replyState(ResponseState.Success, null, value);
    }

    public static <T> ResponseResult<T> replySuccess(String desc, T value) {
        return ResponseResult.replyState(ResponseState.Success, desc, value);
    }

    public static <T> ResponseResult<T> replyFail() {
        return ResponseResult.replyState(ResponseState.Failure);
    }

    public static <T> ResponseResult<T> replyFail(String desc) {
        return ResponseResult.replyState(ResponseState.Failure, desc, null);
    }

    public static <T> ResponseResult<T> replyFail(Integer state, String desc) {
        return ResponseResult.getInstance(state, desc, null);
    }

    public static <T> ResponseResult<T> replySuccessDesc(String desc) {
        return ResponseResult.replyState(ResponseState.Success, desc);
    }

    public static <T> ResponseResult<T> replyState(ResponseState responseState, String desc) {
        return ResponseResult.replyState(responseState, desc, null);
    }

    public static <T> ResponseResult<T> replyState(ResponseState responseState) {
        return ResponseResult.replyState(responseState, responseState.getDesc(), null);
    }

    public static <T> ResponseResult<T> replyState(ResponseState responseState, String desc, T value) {
        if (StringUtils.hasLength((String)desc)) {
            return ResponseResult.getInstance(responseState.getState(), desc, value);
        }
        return ResponseResult.getInstance(responseState.getState(), responseState.getDesc(), value);
    }

    public static <T> ResponseResult<T> getInstance(Integer state, String desc, T value) {
        ResponseResult<T> responseResult = new ResponseResult<T>();
        responseResult.setState(state);
        responseResult.setDesc(desc);
        responseResult.setValue(value);
        return responseResult;
    }

    public int getState() {
        return this.state;
    }

    public void setState(int state) {
        this.state = state;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public void setTotal(long total) {
        this.getMapValue().put("total", total);
    }

    public void setPageSize(int pageSize) {
        this.getMapValue().put("pageSize", pageSize);
    }

    public void setPageNum(int pageNum) {
        this.getMapValue().put("pageNum", pageNum);
    }

    public T getValue() {
        return this.value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public void setKeyValue(String key, Object value) {
        this.getMapValue().put(key, value);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Map<String, Object> getMapValue() {
        if (this.value == null) {
            ResponseResult responseResult = this;
            synchronized (responseResult) {
                if (this.value == null) {
                    this.value = (T)new HashMap<String, Object>();
                }
                return (Map)this.value;
            }
        }
        return (Map)this.value;
    }

    public String toString() {
        return "ResponseResult{state=" + this.state + ", desc='" + this.desc + '\'' + ", value=" + this.value + '}';
    }
}

