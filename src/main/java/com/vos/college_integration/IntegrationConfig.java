package com.vos.college_integration;

import org.springframework.context.annotation.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestClient;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springdoc.core.models.GroupedOpenApi;

@Configuration
public class IntegrationConfig {

    @Bean
    RestClient govClient(RestClient.Builder b, @Value("${integration.gov.base-url}") String url) {
        var f = new SimpleClientHttpRequestFactory();
        f.setConnectTimeout(100);
        f.setReadTimeout(150);
        return b.baseUrl(url).requestFactory(f).build();
    }

    @Bean
    GroupedOpenApi v1() {
        return GroupedOpenApi.builder().group("v1").pathsToMatch("/api/v1/**").build();
    }

    @Bean
    GroupedOpenApi v2() {
        return GroupedOpenApi.builder().group("v2").pathsToMatch("/api/v2/**").build();
    }
}
