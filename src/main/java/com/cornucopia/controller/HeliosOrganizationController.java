/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONArray
 *  com.cornucopia.framework.annotation.RequestLog
 *  com.cornucopia.framework.exception.ResponseResult
 *  io.swagger.annotations.Api
 *  io.swagger.v3.oas.annotations.Operation
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.cornucopia.controller;

import com.alibaba.fastjson.JSONArray;
import com.cornucopia.framework.annotation.RequestLog;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.service.HeliosOrganizationService;
import io.swagger.annotations.Api;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags={"\u6c47\u8054\u6613\u7ec4\u7ec7\u67b6\u6784\u76f8\u5173\u63a5\u53e3"})
@RequestMapping(value={"/v1/helios/org"})
@RestController
public class HeliosOrganizationController {
    @Autowired
    private HeliosOrganizationService heliosOrganizationService;

    @RequestLog
    @Operation(summary="\u83b7\u53d6\u6307\u5b9a\u5355\u4f4d\u7684\u6240\u6709\u516c\u53f8", description="")
    @GetMapping(value={"companys"})
    public ResponseResult<JSONArray> getCompany() {
        return this.heliosOrganizationService.getCompany();
    }

    @RequestLog
    @Operation(summary="\u83b7\u53d6\u6307\u5b9a\u5355\u4f4d\u7684\u6240\u6709\u90e8\u95e8", description="")
    @GetMapping(value={"departments"})
    public ResponseResult queryDepartments() {
        return this.heliosOrganizationService.getDepartment();
    }

    @RequestLog
    @Operation(summary="\u53d6\u5f97\u6307\u5b9a\u5355\u4f4d\u7684\u6240\u6709\u4eba\u5458", description="")
    @GetMapping(value={"members"})
    public ResponseResult queryMembers() {
        return this.heliosOrganizationService.getEmployee();
    }

    @RequestLog
    @Operation(summary="\u67e5\u8be2\u5dee\u65c5\u7533\u8bf7\u5217\u8868", description="")
    @GetMapping(value={"travel"})
    public ResponseResult queryTravelApplication(String startDate, String endDate) {
        return ResponseResult.replySuccess(this.heliosOrganizationService.travelApplication(startDate, endDate));
    }

    @RequestLog
    @Operation(summary="\u67e5\u8be2\u5dee\u65c5\u7533\u8bf7\u8be6\u60c5", description="")
    @GetMapping(value={"travel/detail"})
    public ResponseResult queryTravelApplicationDetail(String businessCode) {
        return ResponseResult.replySuccess((Object)this.heliosOrganizationService.travelApplicationDetail(businessCode));
    }
}

