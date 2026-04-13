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
 *  org.springframework.web.bind.annotation.RestController
 */
package com.cornucopia.controller;

import com.cornucopia.framework.annotation.RequestLog;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.service.SyncService;
import io.swagger.annotations.Api;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags={"\u85aa\u4eba\u85aa\u4e8b\u7ec4\u7ec7\u67b6\u6784\u540c\u6b65\u5230\u6c47\u8054\u6613\u76f8\u5173\u63a5\u53e3"})
@RequestMapping(value={"/v1/sync"})
@RestController
public class SyncController {
    @Autowired
    private SyncService syncService;

    @RequestLog
    @Operation(summary="\u90e8\u95e8\u540c\u6b65\u5230DB", description="")
    @GetMapping(value={"syncDepartmentToDB"})
    public ResponseResult syncDepartmentToDB() {
        return this.syncService.syncDepartmentToDB();
    }

    @RequestLog
    @Operation(summary="\u4eba\u5458\u540c\u6b65\u5230DB", description="")
    @GetMapping(value={"syncEmployeeToDB"})
    public ResponseResult syncEmployeeToDB() {
        return this.syncService.syncEmployeeToDB();
    }

    @RequestLog
    @Operation(summary="\u90e8\u95e8\u540c\u6b65\u5230\u6c47\u8054\u6613", description="")
    @GetMapping(value={"syncDepartmentToHelios"})
    public ResponseResult syncDepartmentToHelios() {
        return this.syncService.syncDepartmentToHelios();
    }

    @RequestLog
    @Operation(summary="\u4eba\u5458\u540c\u6b65\u5230\u6c47\u8054\u6613", description="")
    @GetMapping(value={"syncEmployeeToHelios"})
    public ResponseResult syncEmployeeToHelios() {
        return this.syncService.syncEmployeeToHelios();
    }

    @RequestLog
    @Operation(summary="\u5dee\u65c5\u7533\u8bf7\u540c\u6b65\u5230\u85aa\u4eba\u85aa\u4e8b-\u672c\u6708", description="")
    @GetMapping(value={"syncCurrMonthTravelToSalary"})
    public ResponseResult syncCurrMonthTravelToSalary() {
        return this.syncService.syncCurrMonthTravelToSalary();
    }

    @RequestLog
    @Operation(summary="\u5dee\u65c5\u7533\u8bf7\u540c\u6b65\u5230\u85aa\u4eba\u85aa\u4e8b-\u6307\u5b9a\u65e5\u671f", description="")
    @GetMapping(value={"syncTravelToSalary"})
    public ResponseResult syncTravelToSalary(String startDate, String endDate) {
        return this.syncService.syncTravelToSalaryV2(startDate, endDate);
    }

    @RequestLog
    @Operation(summary="\u5dee\u65c5\u7533\u8bf7\u540c\u6b65\u5230\u85aa\u4eba\u85aa\u4e8b-\u5168\u90e8", description="")
    @GetMapping(value={"syncAllTravelToSalary"})
    public ResponseResult syncAllTravelToSalary() {
        return this.syncService.syncAllTravelToSalary();
    }
}

