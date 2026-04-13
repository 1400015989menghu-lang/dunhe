/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.cornucopia.framework.exception.ResponseResult
 */
package com.cornucopia.service;

import com.cornucopia.framework.exception.ResponseResult;

public interface SyncService {
    public ResponseResult syncDepartmentToDB();

    public ResponseResult syncEmployeeToDB();

    public ResponseResult syncDepartmentToHelios();

    public ResponseResult syncEmployeeToHelios();

    public ResponseResult syncCurrMonthTravelToSalary();

    public ResponseResult syncAllTravelToSalary();

    public ResponseResult syncTravelToSalaryV2(String var1, String var2);
}

