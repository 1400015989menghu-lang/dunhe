/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONArray
 *  com.alibaba.fastjson.JSONObject
 *  com.cornucopia.entity.helios.po.HeliosDepartment
 *  com.cornucopia.entity.helios.po.HeliosTravel
 *  com.cornucopia.entity.helios.vo.HeliosEmployeeVO
 *  com.cornucopia.framework.exception.ApiException
 *  com.cornucopia.framework.exception.ResponseResult
 *  com.cornucopia.framework.utils.DateUtils
 *  com.cornucopia.framework.utils.RestTemplateUtils
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.http.MediaType
 *  org.springframework.http.RequestEntity
 *  org.springframework.http.RequestEntity$BodyBuilder
 *  org.springframework.stereotype.Service
 *  org.springframework.web.util.UriComponentsBuilder
 */
package com.cornucopia.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cornucopia.config.HeliosOpenAPIProperties;
import com.cornucopia.entity.helios.po.HeliosDepartment;
import com.cornucopia.entity.helios.po.HeliosTravel;
import com.cornucopia.entity.helios.vo.HeliosEmployeeVO;
import com.cornucopia.framework.exception.ApiException;
import com.cornucopia.framework.exception.ResponseResult;
import com.cornucopia.framework.utils.DateUtils;
import com.cornucopia.framework.utils.RestTemplateUtils;
import com.cornucopia.service.HeliosOpenAPIService;
import com.cornucopia.service.HeliosOrganizationService;
import com.sun.jndi.toolkit.url.UrlUtil;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class HeliosOrganizationServiceImpl
implements HeliosOrganizationService {
    private static final Logger log = LoggerFactory.getLogger(HeliosOrganizationServiceImpl.class);
    @Autowired
    private HeliosOpenAPIService heliosOpenAPIService;
    @Autowired
    private HeliosOpenAPIProperties properties;

    @Override
    public ResponseResult<JSONArray> getCompany() {
        int currPage = 1;
        int pageSize = 100;
        JSONArray totalList = new JSONArray();
        JSONArray tempList = new JSONArray();
        do {
            String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/company/tenant/all")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).queryParam("page", new Object[]{currPage}).queryParam("size", new Object[]{pageSize}).toUriString();
            RequestEntity requestEntity = RequestEntity.get((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL}).acceptCharset(new Charset[]{StandardCharsets.UTF_8}).build();
            log.info("\u67e5\u8be2\u6c47\u8054\u6613\u516c\u53f8\u63a5\u53e3\u8bf7\u6c42\u53c2\u6570 url\uff1a{}", (Object)url);
            String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
            log.info("\u67e5\u8be2\u6c47\u8054\u6613\u516c\u53f8\u63a5\u53e3\u8fd4\u56de\u7ed3\u679c\uff1a{}", (Object)result);
            JSONObject resultObj = JSONObject.parseObject((String)result);
            if (resultObj.getString("errorCode").equals("0000")) {
                tempList = resultObj.getJSONArray("data");
                if (tempList.size() <= 0) continue;
                totalList.addAll((Collection)tempList);
                ++currPage;
                continue;
            }
            throw new ApiException(result);
        } while (tempList.size() >= pageSize);
        return ResponseResult.replySuccess(totalList);
    }

    @Override
    public ResponseResult<List<HeliosDepartment>> getDepartment() {
        int currPage = 1;
        int pageSize = 100;
        List<HeliosDepartment> totalList = new ArrayList<HeliosDepartment>();
        List<HeliosDepartment> tempList = new ArrayList<HeliosDepartment>();
        do {
            String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/department")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).queryParam("startDate", new Object[]{"2017-04-14 16:11:52"}).queryParam("endDate", new Object[]{DateUtils.formatDate((Date)new Date(), (String)"yyyy-MM-dd HH:mm:ss")}).queryParam("page", new Object[]{currPage}).queryParam("size", new Object[]{pageSize}).toUriString();
            RequestEntity requestEntity = RequestEntity.get((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL}).acceptCharset(new Charset[]{StandardCharsets.UTF_8}).build();
            log.info("\u67e5\u8be2\u6c47\u8054\u6613\u90e8\u95e8\u63a5\u53e3\u8bf7\u6c42\u53c2\u6570 url\uff1a{}", (Object)url);
            String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
            log.info("\u67e5\u8be2\u6c47\u8054\u6613\u90e8\u95e8\u63a5\u53e3\u8fd4\u56de\u7ed3\u679c\uff1a{}", (Object)result);
            tempList = JSONObject.parseArray((String)result, HeliosDepartment.class);
            if (tempList.size() <= 0) continue;
            totalList.addAll(tempList);
            ++currPage;
        } while (tempList.size() >= pageSize);
        return ResponseResult.replySuccess(totalList);
    }

    @Override
    public ResponseResult<String> addDepartment(JSONObject params) {
        String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/department/v2")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).toUriString();
        RequestEntity requestEntity = ((RequestEntity.BodyBuilder)((RequestEntity.BodyBuilder)RequestEntity.post((String)url, (Object[])new Object[0]).contentType(MediaType.APPLICATION_JSON).accept(new MediaType[]{MediaType.ALL})).acceptCharset(new Charset[]{StandardCharsets.UTF_8})).body((Object)params);
        log.info("\u6c47\u8054\u6613\u65b0\u589e\u90e8\u95e8\u8bf7\u6c42 url:{}, bodyParams:{}", (Object)url, (Object)params.toJSONString());
        String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
        log.info("\u6c47\u8054\u6613\u65b0\u589e\u90e8\u95e8\u8fd4\u56de\uff1a{}", (Object)result);
        JSONObject resultObject = JSONObject.parseObject((String)result);
        if ("0000".equals(resultObject.getString("errorCode"))) {
            String oid = resultObject.getString("oid");
            return ResponseResult.replySuccess(oid);
        }
        return ResponseResult.replyFail((String)result);
    }

    @Override
    public ResponseResult updateDepartment(JSONObject params) {
        String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/department/v2")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).toUriString();
        RequestEntity requestEntity = ((RequestEntity.BodyBuilder)((RequestEntity.BodyBuilder)RequestEntity.put((String)url, (Object[])new Object[0]).contentType(MediaType.APPLICATION_JSON).accept(new MediaType[]{MediaType.ALL})).acceptCharset(new Charset[]{StandardCharsets.UTF_8})).body((Object)params);
        log.info("\u6c47\u8054\u6613\u66f4\u65b0\u90e8\u95e8\u8bf7\u6c42 url:{}, bodyParams:{}", (Object)url, (Object)params.toJSONString());
        String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
        log.info("\u6c47\u8054\u6613\u66f4\u65b0\u90e8\u95e8\u8fd4\u56de\uff1a{}", (Object)result);
        JSONObject resultObject = JSONObject.parseObject((String)result);
        if ("0000".equals(resultObject.getString("errorCode"))) {
            String oid = resultObject.getString("oid");
            return ResponseResult.replySuccess(oid);
        }
        return ResponseResult.replyFail((String)result);
    }

    @Override
    public ResponseResult deleteDepartment(String custDeptNumber) {
        String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/department/delete/v2")).path("/" + custDeptNumber).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).toUriString();
        RequestEntity requestEntity = RequestEntity.delete((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL}).acceptCharset(new Charset[]{StandardCharsets.UTF_8}).build();
        log.info("\u6c47\u8054\u6613\u5931\u6548\u90e8\u95e8\u8bf7\u6c42 url:{}", (Object)url);
        String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
        log.info("\u6c47\u8054\u6613\u5931\u6548\u90e8\u95e8\u8fd4\u56de:{}", (Object)result);
        JSONObject resultObject = JSONObject.parseObject((String)result);
        if ("0000".equals(resultObject.getString("errorCode"))) {
            return ResponseResult.replySuccess();
        }
        return ResponseResult.replyFail((String)result);
    }

    @Override
    public ResponseResult<List<HeliosEmployeeVO>> getEmployee() {
        int currPage = 1;
        int pageSize = 100;
        List<HeliosEmployeeVO> totalList = new ArrayList<HeliosEmployeeVO>();
        List<HeliosEmployeeVO> tempList = new ArrayList<HeliosEmployeeVO>();
        do {
            String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/user")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).queryParam("startDate", new Object[]{"2017-04-14 16:11:52"}).queryParam("endDate", new Object[]{DateUtils.formatDate((Date)new Date(), (String)"yyyy-MM-dd HH:mm:ss")}).queryParam("page", new Object[]{currPage}).queryParam("size", new Object[]{pageSize}).queryParam("showBankInfo", new Object[]{true}).queryParam("showCardInfo", new Object[]{true}).queryParam("containLeavedUser", new Object[]{true}).toUriString();
            RequestEntity requestEntity = RequestEntity.get((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL}).acceptCharset(new Charset[]{StandardCharsets.UTF_8}).build();
            log.info("\u67e5\u8be2\u6c47\u8054\u6613\u5458\u5de5\u63a5\u53e3\u8bf7\u6c42\u53c2\u6570 url\uff1a{}", (Object)url);
            String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
            log.info("\u67e5\u8be2\u6c47\u8054\u6613\u5458\u5de5\u63a5\u53e3\u8fd4\u56de\u7ed3\u679c\uff1a{}", (Object)result);
            tempList = JSONObject.parseArray((String)result, HeliosEmployeeVO.class);
            if (tempList.size() <= 0) continue;
            totalList.addAll(tempList);
            ++currPage;
        } while (tempList.size() >= pageSize);
        return ResponseResult.replySuccess(totalList);
    }

    public ResponseResult addEmployee(HeliosEmployeeVO vo) {
        String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/user/create/v2")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).toUriString();
        RequestEntity requestEntity = ((RequestEntity.BodyBuilder)((RequestEntity.BodyBuilder)RequestEntity.post((String)url, (Object[])new Object[0]).contentType(MediaType.APPLICATION_JSON).accept(new MediaType[]{MediaType.ALL})).acceptCharset(new Charset[]{StandardCharsets.UTF_8})).body((Object)JSONObject.parseObject((String)JSONObject.toJSONString((Object)vo)));
        log.info("\u6c47\u8054\u6613\u65b0\u589e\u5458\u5de5\u8bf7\u6c42 url:{}, bodyParams:{}", (Object)url, (Object)JSONObject.toJSONString((Object)vo));
        String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
        log.info("\u6c47\u8054\u6613\u65b0\u589e\u5458\u5de5\u8fd4\u56de:{}", (Object)result);
        JSONObject resultObject = JSONObject.parseObject((String)result);
        if ("0000".equals(resultObject.getString("errorCode"))) {
            String oid = resultObject.getString("oid");
            return ResponseResult.replySuccess(oid);
        }
        return ResponseResult.replyFail((String)result);
    }

    @Override
    public ResponseResult updateEmployee(HeliosEmployeeVO vo) {
        String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/user/v2")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).toUriString();
        RequestEntity requestEntity = ((RequestEntity.BodyBuilder)((RequestEntity.BodyBuilder)RequestEntity.put((String)url, (Object[])new Object[0]).contentType(MediaType.APPLICATION_JSON).accept(new MediaType[]{MediaType.ALL})).acceptCharset(new Charset[]{StandardCharsets.UTF_8})).body((Object)JSONObject.parseObject((String)JSONObject.toJSONString((Object)vo)));
        log.info("\u6c47\u8054\u6613\u66f4\u65b0\u5458\u5de5\u8bf7\u6c42 url:{}, bodyParams:{}", (Object)url, (Object)JSONObject.toJSONString((Object)vo));
        String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
        log.info("\u6c47\u8054\u6613\u66f4\u65b0\u5458\u5de5\u8fd4\u56de:{}", (Object)result);
        JSONObject resultObject = JSONObject.parseObject((String)result);
        if ("0000".equals(resultObject.getString("errorCode"))) {
            return ResponseResult.replySuccess();
        }
        return ResponseResult.replyFail((String)result);
    }

    @Override
    public ResponseResult deleteEmployee(String employeeId) {
        String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/user/delete/v2")).path("/" + employeeId).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).toUriString();
        RequestEntity requestEntity = RequestEntity.delete((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL}).acceptCharset(new Charset[]{StandardCharsets.UTF_8}).build();
        log.info("\u6c47\u8054\u6613\u79bb\u804c\u5458\u5de5\u8bf7\u6c42 url:{}", (Object)url);
        String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
        log.info("\u6c47\u8054\u6613\u79bb\u804c\u5458\u5de5\u8fd4\u56de:{}", (Object)result);
        JSONObject resultObject = JSONObject.parseObject((String)result);
        if ("0000".equals(resultObject.getString("errorCode"))) {
            return ResponseResult.replySuccess();
        }
        return ResponseResult.replyFail((String)result);
    }

    @Override
    public ResponseResult rehireEmployee(String employeeId) {
        String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/api/open/user/rehire")).path("/" + employeeId).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).toUriString();
        RequestEntity requestEntity = ((RequestEntity.BodyBuilder)((RequestEntity.BodyBuilder)RequestEntity.post((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL})).acceptCharset(new Charset[]{StandardCharsets.UTF_8})).build();
        log.info("\u6c47\u8054\u6613\u79bb\u804c\u5458\u5de5\u6062\u590d\u8bf7\u6c42 url:{}", (Object)url);
        String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
        log.info("\u6c47\u8054\u6613\u79bb\u804c\u5458\u5de5\u6062\u590d\u8fd4\u56de:{}", (Object)result);
        JSONObject resultObject = JSONObject.parseObject((String)result);
        if ("0000".equals(resultObject.getString("errorCode"))) {
            return ResponseResult.replySuccess();
        }
        return ResponseResult.replyFail((String)result);
    }

    @Override
    public ResponseResult<List<HeliosTravel>> exportTravel(String startDate, String endDate) {
        int currPage = 0;
        int pageSize = 100;
        List<HeliosTravel> totalList = new ArrayList<HeliosTravel>();
        List<HeliosTravel> tempList = new ArrayList<HeliosTravel>();
        do {
            String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/report/api/open/report/searchTrvappReport")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).toUriString();
            JSONObject params = new JSONObject();
            params.put("startDate", (Object)startDate);
            params.put("endDate", (Object)endDate);
            params.put("page", (Object)currPage);
            params.put("size", (Object)pageSize);
            params.put("status", (Object)1003);
            RequestEntity requestEntity = ((RequestEntity.BodyBuilder)((RequestEntity.BodyBuilder)RequestEntity.post((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL})).acceptCharset(new Charset[]{StandardCharsets.UTF_8})).body((Object)params);
            log.info("\u6c47\u8054\u6613\u5bfc\u51fa\u5dee\u65c5\u7533\u8bf7\u8bf7\u6c42 url:{}, bodyParams:{}", (Object)url, (Object)params.toJSONString());
            String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
            log.info("\u6c47\u8054\u6613\u5bfc\u51fa\u5dee\u65c5\u7533\u8bf7\u8fd4\u56de:{}", (Object)result);
            JSONObject resultObject = JSONObject.parseObject((String)result);
            if ("0000".equals(resultObject.getString("errorCode"))) {
                tempList = JSONObject.parseArray((String)resultObject.getJSONArray("data").toJSONString(), HeliosTravel.class);
                totalList.addAll(tempList);
                ++currPage;
                continue;
            }
            throw new ApiException("\u6c47\u8054\u6613\u5bfc\u51fa\u5dee\u65c5\u7533\u8bf7\u53d1\u9001\u9519\u8bef\uff01");
        } while (tempList.size() >= pageSize);
        return ResponseResult.replySuccess(totalList);
    }

    @Override
    public List<String> travelApplication(String startDate, String endDate) {
        int currPage = 1;
        int pageSize = 100;
        List<String> totalList = new ArrayList<String>();
        List<String> tempList = new ArrayList<String>();
        do {
            tempList.clear();
            String url = UriComponentsBuilder.fromHttpUrl((String)this.properties.getDomainPath().concat("/api/open/travelApplication")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).queryParam("startDate", new Object[]{startDate}).queryParam("endDate", new Object[]{endDate}).queryParam("page", new Object[]{currPage}).queryParam("size", new Object[]{pageSize}).queryParam("status", new Object[]{1003}).build(true).toUriString();
            RequestEntity requestEntity = RequestEntity.get((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL}).acceptCharset(new Charset[]{StandardCharsets.UTF_8}).build();
            log.info("\u6c47\u8054\u6613\u589e\u91cf\u67e5\u8be2\u5dee\u65c5\u7533\u8bf7\u5355\u8bf7\u6c42 url:{}", (Object)url);
            String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
            log.info("\u6c47\u8054\u6613\u589e\u91cf\u67e5\u8be2\u5dee\u65c5\u7533\u8bf7\u5355\u8fd4\u56de:{}", (Object)result);
            List<JSONObject> objList = JSONObject.parseArray((String)result).toJavaList(JSONObject.class);
            objList.forEach(obj -> tempList.add(obj.getString("businessCode")));
            totalList.addAll(tempList);
            ++currPage;
            log.info("\u6c47\u8054\u6613\u589e\u91cf\u67e5\u8be2\u5dee\u65c5\u7533\u8bf7\u5355\u8fd4\u56de:{}", (Object)JSONObject.toJSONString(tempList));
        } while (tempList.size() >= pageSize);
        return totalList;
    }

    @Override
    public JSONObject travelApplicationDetail(String businessCode) {
        String url = UriComponentsBuilder.fromHttpUrl((String)this.properties.getDomainPath().concat("/api/open/travelApplication/detail")).queryParam("access_token", new Object[]{this.heliosOpenAPIService.getAccessToken()}).queryParam("businessCode", new Object[]{businessCode}).queryParam("withCustomFormShowValue", new Object[]{true}).queryParam("withApprovalHistory", new Object[]{false}).toUriString();
        RequestEntity requestEntity = RequestEntity.get((String)url, (Object[])new Object[0]).accept(new MediaType[]{MediaType.ALL}).acceptCharset(new Charset[]{StandardCharsets.UTF_8}).build();
        log.info("\u6c47\u8054\u6613\u67e5\u8be2\u5355\u4e2a\u5dee\u65c5\u7533\u8bf7\u5355\u8be6\u60c5(\u5355\u53f7)url:{}", (Object)url);
        String result = (String)RestTemplateUtils.exchange((RequestEntity)requestEntity, String.class);
        log.info("\u6c47\u8054\u6613\u67e5\u8be2\u5355\u4e2a\u5dee\u65c5\u7533\u8bf7\u5355\u8be6\u60c5(\u5355\u53f7)\u8fd4\u56de:{}", (Object)result);
        return JSONObject.parseObject((String)result);
    }
}

