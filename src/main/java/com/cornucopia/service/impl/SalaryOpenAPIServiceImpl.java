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
 *  org.springframework.cache.annotation.CacheEvict
 *  org.springframework.cache.annotation.Cacheable
 *  org.springframework.http.HttpMethod
 *  org.springframework.stereotype.Service
 *  org.springframework.web.client.RestTemplate
 *  org.springframework.web.util.UriComponentsBuilder
 */
package com.cornucopia.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.cornucopia.config.SalaryOpenAPIProperties;
import com.cornucopia.framework.exception.MicroException;
import com.cornucopia.framework.exception.ResponseState;
import com.cornucopia.framework.utils.RestTemplateUtils;
import com.cornucopia.service.SalaryOpenAPIService;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class SalaryOpenAPIServiceImpl
implements SalaryOpenAPIService {
    private static final Logger log = LoggerFactory.getLogger(SalaryOpenAPIServiceImpl.class);
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private SalaryOpenAPIProperties properties;

    @Override
    @Cacheable(value={"KEY_SALARY_ACCESS_TOKEN"})
    public String getAccessToken() {
        String client_id = this.properties.getAppKey();
        String client_secret = this.properties.getAppSecret();
        String url = this.properties.getDomainPath() + "/authorize/oauth/token?grant_type=client_credentials&client_id=" + client_id + "&client_secret=" + client_secret;
        URI uri = UriComponentsBuilder.fromUriString((String)url).build(true).toUri();
        log.info("\u85aa\u4eba\u85aa\u4e8b-\u83b7\u53d6AccessToken\u8bf7\u6c42url:{}\uff0c\u53c2\u6570\uff1a{}", (Object)url, null);
        JSONObject responseResult = (JSONObject)RestTemplateUtils.exchange((URI)uri, (HttpMethod)HttpMethod.POST, null, JSONObject.class);
        log.info("\u83b7\u53d6\u85aa\u4eba\u85aa\u4e8bAccessToken\u8fd4\u56de\u7ed3\u679c\uff1a{}", (Object)responseResult.toJSONString());
        if (responseResult.containsKey((Object)"access_token")) {
            return responseResult.getString("access_token");
        }
        throw new MicroException(ResponseState.Failure, responseResult.toJSONString());
    }

    @Override
    @CacheEvict(value={"KEY_SALARY_ACCESS_TOKEN"})
    public void removeAccessToken() {
        log.info("\u6e05\u7406Token\u7f13\u5b58\uff01");
    }

    @Override
    public String getSign(String content) {
        try {
            SecretKeySpec localSecretKeySpec = new SecretKeySpec(this.properties.getAppSecret().getBytes(StandardCharsets.UTF_8), "HmacSHA1");
            Mac localMac = Mac.getInstance("HmacSHA1");
            localMac.init(localSecretKeySpec);
            byte[] contentBytes = content.getBytes(StandardCharsets.UTF_8);
            localMac.update(contentBytes);
            String sign = Base64.encodeBase64String((byte[])localMac.doFinal());
            return sign;
        }
        catch (Exception e) {
            throw new MicroException(ResponseState.Failure, "\u7b7e\u540d\u5f02\u5e38");
        }
    }
}

