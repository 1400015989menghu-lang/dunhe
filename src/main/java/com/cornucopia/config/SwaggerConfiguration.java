/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.models.auth.In
 *  io.swagger.v3.oas.annotations.Operation
 *  org.apache.commons.lang3.reflect.FieldUtils
 *  org.springframework.boot.SpringBootVersion
 *  org.springframework.context.annotation.Bean
 *  org.springframework.context.annotation.Configuration
 *  org.springframework.core.env.Environment
 *  org.springframework.core.env.Profiles
 *  org.springframework.util.ReflectionUtils
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistration
 *  org.springframework.web.servlet.config.annotation.InterceptorRegistry
 *  org.springframework.web.servlet.config.annotation.WebMvcConfigurer
 *  springfox.documentation.builders.ApiInfoBuilder
 *  springfox.documentation.builders.PathSelectors
 *  springfox.documentation.builders.RequestHandlerSelectors
 *  springfox.documentation.oas.annotations.EnableOpenApi
 *  springfox.documentation.service.ApiInfo
 *  springfox.documentation.service.ApiKey
 *  springfox.documentation.service.AuthorizationScope
 *  springfox.documentation.service.Contact
 *  springfox.documentation.service.SecurityReference
 *  springfox.documentation.service.SecurityScheme
 *  springfox.documentation.spi.DocumentationType
 *  springfox.documentation.spi.service.contexts.SecurityContext
 *  springfox.documentation.spring.web.plugins.Docket
 */
package com.cornucopia.config;

import com.cornucopia.config.SwaggerProperties;
import io.swagger.models.auth.In;
import io.swagger.v3.oas.annotations.Operation;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.reflect.FieldUtils;
import org.springframework.boot.SpringBootVersion;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.oas.annotations.EnableOpenApi;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.AuthorizationScope;
import springfox.documentation.service.Contact;
import springfox.documentation.service.SecurityReference;
import springfox.documentation.service.SecurityScheme;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spi.service.contexts.SecurityContext;
import springfox.documentation.spring.web.plugins.Docket;

@EnableOpenApi
@Configuration
public class SwaggerConfiguration
implements WebMvcConfigurer {
    private final SwaggerProperties swaggerProperties;

    public SwaggerConfiguration(SwaggerProperties swaggerProperties) {
        this.swaggerProperties = swaggerProperties;
    }

    @Bean
    public Docket createRestApiV100(Environment environment) {
        Profiles of = Profiles.of((String[])new String[]{"dev", "pre"});
        boolean flag = environment.acceptsProfiles(of);
        return new Docket(DocumentationType.OAS_30).pathMapping("/").enable(this.swaggerProperties.getEnable() != false && flag).apiInfo(this.apiInfo()).host(this.swaggerProperties.getTryHost()).select().apis(RequestHandlerSelectors.withMethodAnnotation(Operation.class)).paths(PathSelectors.any()).build().protocols(this.newHashSet("https", "http")).groupName("v1.0.0");
    }

    private ApiInfo apiInfo() {
        return new ApiInfoBuilder().title(this.swaggerProperties.getApplicationName() + " Api Doc").description(this.swaggerProperties.getApplicationDescription()).contact(new Contact("JY", null, "cloundg@gmail.com")).version("Application Version: " + this.swaggerProperties.getApplicationVersion() + ", Spring Boot Version: " + SpringBootVersion.getVersion()).build();
    }

    private List<SecurityScheme> securitySchemes() {
        ApiKey apiKey = new ApiKey("Session-Id", "token", In.HEADER.toValue());
        return Collections.singletonList(apiKey);
    }

    private List<SecurityContext> securityContexts() {
        return Collections.singletonList(SecurityContext.builder().securityReferences(Collections.singletonList(new SecurityReference("Session-Id", new AuthorizationScope[]{new AuthorizationScope("global", "")}))).build());
    }

    @SafeVarargs
    private final <T> Set<T> newHashSet(T ... ts) {
        if (ts.length > 0) {
            return new LinkedHashSet<T>(Arrays.asList(ts));
        }
        return null;
    }

    public void addInterceptors(InterceptorRegistry registry) {
        try {
            Field registrationsField = FieldUtils.getField(InterceptorRegistry.class, (String)"registrations", (boolean)true);
            List<InterceptorRegistration> registrations = (List<InterceptorRegistration>)ReflectionUtils.getField((Field)registrationsField, (Object)registry);
            if (registrations != null) {
                for (InterceptorRegistration interceptorRegistration : registrations) {
                    interceptorRegistration.excludePathPatterns(new String[]{"/swagger**/**"}).excludePathPatterns(new String[]{"/webjars/**"}).excludePathPatterns(new String[]{"/v3/**"}).excludePathPatterns(new String[]{"/doc.html"});
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

