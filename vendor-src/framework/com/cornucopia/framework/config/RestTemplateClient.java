/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.http.client.HttpClient
 *  org.apache.http.conn.socket.LayeredConnectionSocketFactory
 *  org.apache.http.conn.ssl.NoopHostnameVerifier
 *  org.apache.http.conn.ssl.SSLConnectionSocketFactory
 *  org.apache.http.impl.client.CloseableHttpClient
 *  org.apache.http.impl.client.HttpClientBuilder
 *  org.apache.http.impl.client.HttpClients
 *  org.apache.http.ssl.SSLContexts
 *  org.apache.http.ssl.TrustStrategy
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.context.annotation.Lazy
 *  org.springframework.http.client.ClientHttpRequestFactory
 *  org.springframework.http.client.ClientHttpResponse
 *  org.springframework.http.client.HttpComponentsClientHttpRequestFactory
 *  org.springframework.http.client.SimpleClientHttpRequestFactory
 *  org.springframework.http.converter.StringHttpMessageConverter
 *  org.springframework.stereotype.Component
 *  org.springframework.web.client.ResponseErrorHandler
 *  org.springframework.web.client.RestTemplate
 */
package com.cornucopia.framework.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import org.apache.http.client.HttpClient;
import org.apache.http.conn.socket.LayeredConnectionSocketFactory;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContexts;
import org.apache.http.ssl.TrustStrategy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResponseErrorHandler;
import org.springframework.web.client.RestTemplate;

@Component
@Lazy(value=false)
public class RestTemplateClient {
    private static final Logger log = LoggerFactory.getLogger(RestTemplateClient.class);
    private static RestTemplate restTemplate;
    private static RestTemplate trustSSLRestTemplate;

    private RestTemplateClient() {
    }

    public static RestTemplate getClient() {
        if (restTemplate == null) {
            restTemplate = new RestTemplate();
            SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
            factory.setOutputStreaming(false);
            factory.setReadTimeout(25000);
            factory.setConnectTimeout(25000);
            restTemplate.getMessageConverters().set(1, new StringHttpMessageConverter(StandardCharsets.UTF_8));
            restTemplate.setRequestFactory((ClientHttpRequestFactory)factory);
            ResponseErrorHandler responseErrorHandler = new ResponseErrorHandler(){

                public boolean hasError(ClientHttpResponse clientHttpResponse) throws IOException {
                    return true;
                }

                public void handleError(ClientHttpResponse clientHttpResponse) throws IOException {
                }
            };
            restTemplate.setErrorHandler(responseErrorHandler);
        }
        return restTemplate;
    }

    public static RestTemplate getSSLClient() {
        if (trustSSLRestTemplate == null) {
            trustSSLRestTemplate = new RestTemplate();
            TrustStrategy acceptingTrustStrategy = (x509Certificates, authType) -> true;
            SSLContext sslContext;
            try {
                sslContext = SSLContexts.custom().loadTrustMaterial(null, acceptingTrustStrategy).build();
            }
            catch (Exception exception) {
                throw new IllegalStateException("failed to create SSL context", exception);
            }
            SSLConnectionSocketFactory connectionSocketFactory = new SSLConnectionSocketFactory(sslContext, (HostnameVerifier)new NoopHostnameVerifier());
            HttpClientBuilder httpClientBuilder = HttpClients.custom();
            httpClientBuilder.setSSLSocketFactory((LayeredConnectionSocketFactory)connectionSocketFactory);
            CloseableHttpClient httpClient = httpClientBuilder.build();
            HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
            factory.setHttpClient((HttpClient)httpClient);
            factory.setReadTimeout(15000);
            factory.setConnectTimeout(15000);
            trustSSLRestTemplate.getMessageConverters().set(1, new StringHttpMessageConverter(StandardCharsets.UTF_8));
            trustSSLRestTemplate.setRequestFactory((ClientHttpRequestFactory)factory);
            ResponseErrorHandler responseErrorHandler = new ResponseErrorHandler(){

                public boolean hasError(ClientHttpResponse clientHttpResponse) throws IOException {
                    return true;
                }

                public void handleError(ClientHttpResponse clientHttpResponse) throws IOException {
                }
            };
            trustSSLRestTemplate.setErrorHandler(responseErrorHandler);
        }
        return trustSSLRestTemplate;
    }
}

