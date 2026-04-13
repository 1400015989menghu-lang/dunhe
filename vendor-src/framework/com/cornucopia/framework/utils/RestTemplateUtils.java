/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.HttpEntity
 *  org.springframework.http.HttpMethod
 *  org.springframework.http.RequestEntity
 *  org.springframework.http.ResponseEntity
 */
package com.cornucopia.framework.utils;

import com.cornucopia.framework.config.RestTemplateClient;
import java.net.URI;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;

public class RestTemplateUtils {
    private static final Logger log = LoggerFactory.getLogger(RestTemplateUtils.class);

    public static <T> T exchange(String url, HttpMethod method, HttpEntity httpEntity, Class<T> responseType) {
        ResponseEntity responseEntity = RestTemplateClient.getClient().exchange(url, method, httpEntity, responseType, new Object[0]);
        return (T)responseEntity.getBody();
    }

    public static <T> T exchange(URI url, HttpMethod method, HttpEntity httpEntity, Class<T> responseType) {
        ResponseEntity responseEntity = RestTemplateClient.getClient().exchange(url, method, httpEntity, responseType);
        return (T)responseEntity.getBody();
    }

    public static <T> T exchange(RequestEntity requestEntity, Class<T> responseType) {
        ResponseEntity responseEntity = RestTemplateClient.getClient().exchange(requestEntity, responseType);
        return (T)responseEntity.getBody();
    }

    public static <T> T exchangeFormSSL(URI url, HttpMethod method, HttpEntity httpEntity, Class<T> responseType) {
        ResponseEntity responseEntity = RestTemplateClient.getSSLClient().exchange(url, method, httpEntity, responseType);
        return (T)responseEntity.getBody();
    }

    public static <T> T exchangeFormSSL(String url, HttpMethod method, HttpEntity httpEntity, Class<T> responseType) {
        ResponseEntity responseEntity = RestTemplateClient.getSSLClient().exchange(url, method, httpEntity, responseType, new Object[0]);
        return (T)responseEntity.getBody();
    }

    public static <T> T exchangeFormSSL(RequestEntity requestEntity, Class<T> responseType) {
        ResponseEntity responseEntity = RestTemplateClient.getSSLClient().exchange(requestEntity, responseType);
        return (T)responseEntity.getBody();
    }

    public static boolean checkEntityStatus(ResponseEntity entity) {
        return entity.getStatusCodeValue() >= 200 && entity.getStatusCodeValue() < 400;
    }
}

