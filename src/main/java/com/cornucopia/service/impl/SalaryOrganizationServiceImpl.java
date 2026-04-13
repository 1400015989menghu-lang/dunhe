/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONObject
 *  com.cornucopia.entity.salary.po.SalaryDepartment
 *  com.cornucopia.entity.salary.po.SalaryEmployee
 *  com.cornucopia.framework.exception.ApiException
 *  com.cornucopia.framework.exception.ResponseResult
 *  com.cornucopia.framework.utils.DateUtils
 *  com.cornucopia.framework.utils.RestTemplateUtils
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.http.HttpEntity
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.HttpMethod
 *  org.springframework.http.MediaType
 *  org.springframework.stereotype.Service
 *  org.springframework.util.MultiValueMap
 *  org.springframework.util.StringUtils
 *  org.springframework.web.util.UriComponentsBuilder
 */
package com.cornucopia.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.cornucopia.config.SalaryOpenAPIProperties;
import com.cornucopia.entity.salary.po.SalaryDepartment;
import com.cornucopia.entity.salary.po.SalaryEmployee;
import com.cornucopia.framework.exception.ApiException;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.framework.utils.DateUtils;
import com.cornucopia.framework.utils.RestTemplateUtils;
import com.cornucopia.service.SalaryOpenAPIService;
import com.cornucopia.service.SalaryOrganizationService;
import java.net.URI;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.util.StringUtils;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class SalaryOrganizationServiceImpl
implements SalaryOrganizationService {
    private static final Logger log = LoggerFactory.getLogger(SalaryOrganizationServiceImpl.class);
    @Autowired
    private SalaryOpenAPIService salaryOpenAPIService;
    @Autowired
    private SalaryOpenAPIProperties properties;

    public ResponseResult queryDepartments() {
        JSONObject params = new JSONObject();
        params.put("timestamp", (Object)System.currentTimeMillis());
        String encodeSign = this.salaryOpenAPIService.getSign(params.toJSONString());
        String url = this.properties.getDomainPath() + "/v5/department/list?sign=" + encodeSign;
        URI uri = UriComponentsBuilder.fromUriString((String)url).build(true).toUri();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("access_token", this.salaryOpenAPIService.getAccessToken());
        HttpEntity requestEntity = new HttpEntity((Object)params, (MultiValueMap)headers);
        log.info("\u85aa\u4eba\u85aa\u4e8b-\u67e5\u8be2\u90e8\u95e8\u5217\u8868\u8bf7\u6c42url\uff1a{}\uff0c\u53c2\u6570\uff1a{}", (Object)url, (Object)params.toJSONString());
        JSONObject responseResult = (JSONObject)RestTemplateUtils.exchange((URI)uri, (HttpMethod)HttpMethod.POST, (HttpEntity)requestEntity, JSONObject.class);
        log.info("\u85aa\u4eba\u85aa\u4e8b-\u67e5\u8be2\u90e8\u95e8\u5217\u8868\u8fd4\u56de\u7ed3\u679c\uff1a{}", (Object)responseResult.toJSONString());
        if (responseResult.getIntValue("errcode") == 0) {
            List<SalaryDepartment> list = JSONObject.parseArray((String)responseResult.getJSONArray("data").toJSONString(), SalaryDepartment.class);
            return ResponseResult.replySuccess(list);
        }
        if (responseResult.getIntValue("errcode") == 910004) {
            this.salaryOpenAPIService.removeAccessToken();
            return this.queryDepartments();
        }
        throw new ApiException(responseResult.toJSONString());
    }

    @Override
    public ResponseResult<List<SalaryEmployee>> queryMembers(int status) {
        int currPage = 0;
        int pageSize = 100;
        ArrayList<SalaryEmployee> totalList = new ArrayList<SalaryEmployee>();
        List<SalaryEmployee> tempList = new ArrayList<SalaryEmployee>();
        do {
            tempList = this.queryMemberList(currPage, pageSize, status);
            totalList.addAll(tempList);
            ++currPage;
        } while (tempList.size() >= pageSize);
        return ResponseResult.replySuccess(totalList);
    }

    private List<SalaryEmployee> queryMemberList(int pageNo, int pageSize, int status) {
        JSONObject params = new JSONObject();
        params.put("pageNo", (Object)pageNo);
        params.put("pageSize", (Object)pageSize);
        params.put("fetchChild", (Object)1);
        params.put("status", (Object)status);
        params.put("timestamp", (Object)System.currentTimeMillis());
        String encodeSign = this.salaryOpenAPIService.getSign(params.toJSONString());
        String url = this.properties.getDomainPath() + "/v5/employee/list?sign=" + encodeSign;
        URI uri = UriComponentsBuilder.fromUriString((String)url).build(true).toUri();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("access_token", this.salaryOpenAPIService.getAccessToken());
        HttpEntity requestEntity = new HttpEntity((Object)params, (MultiValueMap)headers);
        log.info("\u85aa\u4eba\u85aa\u4e8b-\u67e5\u8be2\u5458\u5de5\u5217\u8868\u8bf7\u6c42\u5730\u5740\uff1a{}\uff0c\u53c2\u6570\uff1a{}", (Object)url, (Object)params.toJSONString());
        JSONObject responseResult = (JSONObject)RestTemplateUtils.exchange((URI)uri, (HttpMethod)HttpMethod.POST, (HttpEntity)requestEntity, JSONObject.class);
        log.info("\u85aa\u4eba\u85aa\u4e8b-\u67e5\u8be2\u5458\u5de5\u5217\u8868\u8fd4\u56de\u7ed3\u679c\uff1a{}", (Object)responseResult.toJSONString());
        if (responseResult.getIntValue("errcode") == 0) {
            JSONObject pageObject = responseResult.getJSONObject("data");
            List<SalaryEmployee> list = JSONObject.parseArray((String)pageObject.getJSONArray("result").toJSONString(), SalaryEmployee.class);
            return list;
        }
        if (responseResult.getIntValue("errcode") == 910004) {
            this.salaryOpenAPIService.removeAccessToken();
            return this.queryMemberList(pageNo, pageSize, status);
        }
        throw new ApiException(responseResult.toJSONString());
    }

    @Override
    public ResponseResult<String> syncTravel(String employeeId, String startDate, String startPart, String endDate, String endPart) {
        String startDateFormat = DateUtils.date2String((Date)DateUtils.string2Date((String)startDate, (String)"yyyy-MM-dd HH:mm:ss"), (String)"yyyy-MM-dd");
        String endDateFormat = DateUtils.date2String((Date)DateUtils.string2Date((String)endDate, (String)"yyyy-MM-dd HH:mm:ss"), (String)"yyyy-MM-dd");
        if (!StringUtils.hasText((String)startPart)) {
            startPart = DateUtils.getAMorPM((Date)DateUtils.string2Date((String)startDate, (String)"yyyy-MM-dd HH:mm:ss"));
        }
        if (!StringUtils.hasText((String)endPart)) {
            endPart = DateUtils.getAMorPM((Date)DateUtils.string2Date((String)endDate, (String)"yyyy-MM-dd HH:mm:ss"));
        }
        return this.trySyncTravel(employeeId, startDateFormat, startPart, endDateFormat, endPart);
    }

    private ResponseResult trySyncTravel(String employeeId, String startDate, String startPart, String endDate, String endPart) {
        JSONObject params = new JSONObject();
        params.put("employeeId", (Object)employeeId);
        params.put("startDate", (Object)startDate);
        params.put("startTime", (Object)startPart);
        params.put("endDate", (Object)endDate);
        params.put("endTime", (Object)endPart);
        params.put("timestamp", (Object)System.currentTimeMillis());
        String encodeSign = this.salaryOpenAPIService.getSign(params.toJSONString());
        String url = this.properties.getDomainPath() + "/v5/attendance/travel?sign=" + encodeSign;
        URI uri = UriComponentsBuilder.fromUriString((String)url).build(true).toUri();
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("access_token", this.salaryOpenAPIService.getAccessToken());
        HttpEntity requestEntity = new HttpEntity((Object)params, (MultiValueMap)headers);
        log.info("\u85aa\u4eba\u85aa\u4e8b-\u540c\u6b65\u5dee\u65c5\u7533\u8bf7\u63a5\u53e3\u8bf7\u6c42\uff1a{}\uff0c\u53c2\u6570\uff1a{}", (Object)url, (Object)params.toJSONString());
        JSONObject responseResult = (JSONObject)RestTemplateUtils.exchange((URI)uri, (HttpMethod)HttpMethod.POST, (HttpEntity)requestEntity, JSONObject.class);
        log.info("\u85aa\u4eba\u85aa\u4e8b-\u540c\u6b65\u5dee\u65c5\u7533\u8bf7\u63a5\u53e3\u8fd4\u56de\uff1a{}", (Object)responseResult.toJSONString());
        if (responseResult.getIntValue("errcode") == 0) {
            return ResponseResult.replySuccess(responseResult.getString("data"));
        }
        if (responseResult.getIntValue("errcode") == 910004) {
            this.salaryOpenAPIService.removeAccessToken();
            return this.trySyncTravel(employeeId, startDate, startPart, endDate, endPart);
        }
        if (responseResult.getIntValue("errcode") != 10006) {
            return ResponseResult.replyFail((String)responseResult.getString("errmsg"));
        }
        return ResponseResult.replyFail();
    }
}

