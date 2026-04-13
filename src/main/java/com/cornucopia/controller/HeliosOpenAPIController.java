/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.cornucopia.framework.annotation.RequestLog
 *  com.cornucopia.framework.exception.ResponseResult
 *  io.swagger.annotations.Api
 *  io.swagger.v3.oas.annotations.Operation
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.ResponseBody
 *  org.springframework.web.bind.annotation.RestController
 */
package com.cornucopia.controller;

import com.cornucopia.framework.annotation.RequestLog;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.service.HeliosOpenAPIService;
import io.swagger.annotations.Api;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Api(tags={"\u6c47\u8054\u6613\u6388\u6743\u83b7\u53d6\u76f8\u5173\u63a5\u53e3"})
@RequestMapping(value={"/v1/helios/auth"})
@RestController
public class HeliosOpenAPIController {
    @Autowired
    private HeliosOpenAPIService heliosOpenAPIService;

    @RequestLog
    @Operation(summary="\u83b7\u53d6\u6388\u6743", description="")
    @GetMapping(value={"accessToken"})
    @ResponseBody
    public ResponseResult<String> getAccessToken() {
        return ResponseResult.replySuccess(this.heliosOpenAPIService.getAccessToken());
    }
}

