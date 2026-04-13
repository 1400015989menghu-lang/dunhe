/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.boot.SpringApplication
 *  org.springframework.boot.autoconfigure.SpringBootApplication
 *  org.springframework.context.ConfigurableApplicationContext
 *  org.springframework.core.env.ConfigurableEnvironment
 *  org.springframework.scheduling.annotation.EnableScheduling
 */
package com.cornucopia;

import java.net.InetAddress;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class DunHeApplication {
    private static final Logger log = LoggerFactory.getLogger(DunHeApplication.class);

    public static void main(String[] args) {
        ConfigurableApplicationContext application = SpringApplication.run(DunHeApplication.class, (String[])args);
        ConfigurableEnvironment env = application.getEnvironment();
        String hostAddress = "127.0.0.1";
        try {
            hostAddress = InetAddress.getLocalHost().getHostAddress();
        }
        catch (Exception exception) {
            log.debug("failed to resolve local host", (Throwable)exception);
        }
        log.info("\n----------------------------------------------------------\n\t\u5e94\u7528 '{}' \u542f\u52a8\u6210\u529f! \u8bbf\u95ee\u8fde\u63a5:\n\tSwagger\u6587\u6863: \t\thttp://{}:{}{}/doc.html\n----------------------------------------------------------", new Object[]{env.getProperty("spring.application.name"), hostAddress, env.getProperty("server.port", "8080"), env.getProperty("server.servlet.context-path")});
    }
}

