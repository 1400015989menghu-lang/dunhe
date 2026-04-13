/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONArray
 *  com.alibaba.fastjson.JSONObject
 *  com.cornucopia.entity.helios.po.HeliosDepartment
 *  com.cornucopia.entity.helios.po.HeliosTravel
 *  com.cornucopia.entity.helios.vo.HeliosEmployeeVO
 *  com.cornucopia.framework.exception.ResponseResult
 */
package com.cornucopia.service;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cornucopia.entity.helios.po.HeliosDepartment;
import com.cornucopia.entity.helios.po.HeliosTravel;
import com.cornucopia.entity.helios.vo.HeliosEmployeeVO;
import com.cornucopia.framework.exception.ResponseResult;
import java.util.List;

public interface HeliosOrganizationService {
    public ResponseResult<JSONArray> getCompany();

    public ResponseResult<List<HeliosDepartment>> getDepartment();

    public ResponseResult<String> addDepartment(JSONObject var1);

    public ResponseResult updateDepartment(JSONObject var1);

    public ResponseResult deleteDepartment(String var1);

    public ResponseResult<List<HeliosEmployeeVO>> getEmployee();

    public ResponseResult<String> addEmployee(HeliosEmployeeVO var1);

    public ResponseResult updateEmployee(HeliosEmployeeVO var1);

    public ResponseResult deleteEmployee(String var1);

    public ResponseResult rehireEmployee(String var1);

    public ResponseResult<List<HeliosTravel>> exportTravel(String var1, String var2);

    public List<String> travelApplication(String var1, String var2);

    public JSONObject travelApplicationDetail(String var1);
}

