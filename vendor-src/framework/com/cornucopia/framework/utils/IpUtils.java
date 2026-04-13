/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.http.HttpServletRequest
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.http.server.ServerHttpRequest
 */
package com.cornucopia.framework.utils;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.server.ServerHttpRequest;

public class IpUtils {
    private static final Logger log = LoggerFactory.getLogger(IpUtils.class);
    private static final String UNKNOWN = "unknown";
    private static final String LOCAL = "0:0:0:0:0:0:0:1";
    private static final Integer IPV4_LENGTH = 15;

    public static String getIpAddr(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        log.debug("getIpAddress(HttpServletRequest) - X-Forwarded-For - String ip=" + ip);
        if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
            if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
                ip = request.getHeader("Proxy-Client-IP");
                log.debug("getIpAddress(HttpServletRequest) - Proxy-Client-IP - String ip=" + ip);
            }
            if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
                ip = request.getHeader("WL-Proxy-Client-IP");
                log.debug("getIpAddress(HttpServletRequest) - WL-Proxy-Client-IP - String ip=" + ip);
            }
            if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
                ip = request.getHeader("HTTP_CLIENT_IP");
                log.debug("getIpAddress(HttpServletRequest) - HTTP_CLIENT_IP - String ip=" + ip);
            }
            if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
                ip = request.getHeader("HTTP_X_FORWARDED_FOR");
                log.debug("getIpAddress(HttpServletRequest) - HTTP_X_FORWARDED_FOR - String ip=" + ip);
            }
            if (ip == null || ip.length() == 0 || UNKNOWN.equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
                log.debug("getIpAddress(HttpServletRequest) - getRemoteAddr - String ip=" + ip);
            }
        } else if (ip.length() > IPV4_LENGTH) {
            String[] ips = ip.split(",");
            for (int index = 0; index < ips.length; ++index) {
                String strIp = ips[index];
                if (UNKNOWN.equalsIgnoreCase(strIp)) continue;
                ip = strIp;
                break;
            }
            log.debug("String ip=" + ip);
        }
        if (LOCAL.equals(ip)) {
            ip = "127.0.0.1";
        }
        log.debug("ip=" + ip);
        return ip;
    }

    public static String getIpAddr(ServerHttpRequest request) {
        String unknown = UNKNOWN;
        List ipList = request.getHeaders().get((Object)"X-Forwarded-For");
        log.debug("getIpAddress(HttpServletRequest) - X-Forwarded-For - String ip={}", (Object)ipList);
        if (ipList == null || ipList.isEmpty() || UNKNOWN.equalsIgnoreCase((String)ipList.get(0))) {
            ipList = request.getHeaders().get((Object)"Proxy-Client-IP");
            log.debug("getIpAddress(HttpServletRequest) - Proxy-Client-IP - String ip={}", (Object)ipList);
        }
        if (ipList == null || ipList.isEmpty() || UNKNOWN.equalsIgnoreCase((String)ipList.get(0))) {
            ipList = request.getHeaders().get((Object)"WL-Proxy-Client-IP");
            log.debug("getIpAddress(HttpServletRequest) - WL-Proxy-Client-IP - String ip={}", (Object)ipList);
        }
        if (ipList == null || ipList.isEmpty() || UNKNOWN.equalsIgnoreCase((String)ipList.get(0))) {
            ipList = request.getHeaders().get((Object)"HTTP_CLIENT_IP");
            log.debug("getIpAddress(HttpServletRequest) - HTTP_CLIENT_IP - String ip={}", (Object)ipList);
        }
        if (ipList == null || ipList.isEmpty() || UNKNOWN.equalsIgnoreCase((String)ipList.get(0))) {
            ipList = request.getHeaders().get((Object)"HTTP_X_FORWARDED_FOR");
            log.debug("getIpAddress(HttpServletRequest) - HTTP_X_FORWARDED_FOR - String ip={}", (Object)ipList);
        }
        String ip = null;
        if (ipList == null || ipList.isEmpty() || UNKNOWN.equalsIgnoreCase((String)ipList.get(0))) {
            ip = request.getRemoteAddress().getAddress().getHostAddress();
            log.debug("getIpAddress(HttpServletRequest) - getRemoteAddr - String ip={}", (Object)ipList);
        } else {
            ip = (String)ipList.get(0);
        }
        if (ip.length() > IPV4_LENGTH) {
            String[] ips = ip.split(",");
            for (int index = 0; index < ips.length; ++index) {
                String strIp = ips[index];
                if (UNKNOWN.equalsIgnoreCase(strIp)) continue;
                ip = strIp;
                break;
            }
            log.debug("String ip={}", (Object)ip);
        }
        if (LOCAL.equals(ip)) {
            ip = "127.0.0.1";
        }
        log.debug("ip={}", (Object)ip);
        return ip;
    }
}

