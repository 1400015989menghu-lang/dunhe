/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.alibaba.fastjson.JSONObject
 *  com.cornucopia.framework.exception.MicroException
 *  com.cornucopia.framework.exception.ResponseState
 *  com.cornucopia.framework.utils.RestTemplateUtils
 *  org.apache.commons.codec.binary.Base64
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.cache.annotation.Cacheable
 *  org.springframework.http.HttpEntity
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.HttpMethod
 *  org.springframework.http.MediaType
 *  org.springframework.http.ResponseEntity
 *  org.springframework.stereotype.Service
 *  org.springframework.util.LinkedMultiValueMap
 *  org.springframework.util.MultiValueMap
 *  org.springframework.web.client.RestTemplate
 *  org.springframework.web.util.UriComponentsBuilder
 */
package com.cornucopia.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.cornucopia.config.HeliosOpenAPIProperties;
import com.cornucopia.framework.exception.MicroException;
import com.cornucopia.framework.exception.ResponseState;
import com.cornucopia.framework.utils.RestTemplateUtils;
import com.cornucopia.service.HeliosOpenAPIService;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class HeliosOpenAPIServiceImpl
implements HeliosOpenAPIService {
    private static final Logger log = LoggerFactory.getLogger(HeliosOpenAPIServiceImpl.class);
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private HeliosOpenAPIProperties properties;

    @Override
    @Cacheable(value={"KEY_HELIOS_ACCESS_TOKEN"})
    public String getAccessToken() {
        String basicAuthStr = this.properties.getAppId() + ":" + this.properties.getAppSecret();
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Basic " + Base64.encodeBase64String((byte[])basicAuthStr.getBytes()));
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);
        LinkedMultiValueMap params = new LinkedMultiValueMap();
        params.add((Object)"grant_type", (Object)"client_credentials");
        params.add((Object)"scope", (Object)"write");
        HttpEntity requestEntity = new HttpEntity((Object)params, (MultiValueMap)headers);
        String url = UriComponentsBuilder.fromHttpUrl((String)(this.properties.getDomainPath() + "/oauth/token")).toUriString();
        ResponseEntity responseEntity = this.restTemplate.exchange(url, HttpMethod.POST, requestEntity, JSONObject.class, new Object[0]);
        if (RestTemplateUtils.checkEntityStatus((ResponseEntity)responseEntity)) {
            JSONObject result = (JSONObject)responseEntity.getBody();
            log.info("\u83b7\u53d6\u6c47\u8054\u6613AccessToken\u8fd4\u56de\u7ed3\u679c\uff1a{}", (Object)result.toJSONString());
            if (result.containsKey((Object)"access_token")) {
                return result.getString("access_token");
            }
            throw new MicroException(ResponseState.Failure, result.toJSONString());
        }
        throw new MicroException(ResponseState.Failure, "\u9519\u8bef\u7801\uff1a" + responseEntity.getStatusCodeValue());
    }
}

