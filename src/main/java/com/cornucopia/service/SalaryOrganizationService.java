/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.cornucopia.entity.salary.po.SalaryDepartment
 *  com.cornucopia.entity.salary.po.SalaryEmployee
 *  com.cornucopia.framework.exception.ResponseResult
 */
package com.cornucopia.service;

import com.cornucopia.entity.salary.po.SalaryDepartment;
import com.cornucopia.entity.salary.po.SalaryEmployee;
import com.cornucopia.framework.exception.ResponseResult;
import java.util.List;

public interface SalaryOrganizationService {
    public ResponseResult<List<SalaryDepartment>> queryDepartments();

    public ResponseResult<List<SalaryEmployee>> queryMembers(int var1);

    public ResponseResult<String> syncTravel(String var1, String var2, String var3, String var4, String var5);
}

