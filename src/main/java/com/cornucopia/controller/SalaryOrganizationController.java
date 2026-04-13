/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.cornucopia.framework.annotation.RequestLog
 *  com.cornucopia.framework.exception.ResponseResult
 *  io.swagger.annotations.Api
 *  io.swagger.v3.oas.annotations.Operation
 *  io.swagger.v3.oas.annotations.Parameter
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package com.cornucopia.controller;

import com.cornucopia.framework.annotation.RequestLog;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.service.SalaryOrganizationService;
import io.swagger.annotations.Api;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Api(tags={"\u85aa\u4eba\u85aa\u4e8b\u7ec4\u7ec7\u67b6\u6784\u76f8\u5173\u63a5\u53e3"})
@RequestMapping(value={"/v1/salary/org"})
@RestController
public class SalaryOrganizationController {
    @Autowired
    private SalaryOrganizationService salaryOrganizationService;

    @RequestLog
    @Operation(summary="\u83b7\u53d6\u6307\u5b9a\u5355\u4f4d\u7684\u6240\u6709\u90e8\u95e8", description="")
    @GetMapping(value={"departments"})
    public ResponseResult queryDepartments() {
        return this.salaryOrganizationService.queryDepartments();
    }

    @RequestLog
    @Operation(summary="\u53d6\u5f97\u6307\u5b9a\u5355\u4f4d\u7684\u6240\u6709\u4eba\u5458", description="")
    @GetMapping(value={"members"})
    public ResponseResult queryMembers(@Parameter(description="\u5458\u5de5\u72b6\u6001\uff0c\u9ed8\u8ba4\u4e3a0\u30020:\u5728\u804c\u5458\u5de5\u30011:\u79bb\u804c\u5458\u5de5\u30012:\u5f85\u5165\u804c\u30018:\u5220\u9664") @RequestParam(value="status") int status) {
        return this.salaryOrganizationService.queryMembers(status);
    }
}

