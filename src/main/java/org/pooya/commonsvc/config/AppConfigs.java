package org.pooya.commonsvc.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

@Configuration
public class AppConfigs {
    public static String AppName;
    public static String LOG_START;
    public static String LOG_FAIL;
    static String sKey;

    public AppConfigs() {
    }

    @Value("${spring.application.name}")
    public void setAppName(String appName) {
        AppName = appName;
    }

    @LoadBalanced
    @Bean
    RestTemplate restTemplate(RestTemplateBuilder restTemplateBuilder) {
        return restTemplateBuilder.setConnectTimeout(Duration.ofSeconds(5L)).setReadTimeout(Duration.ofSeconds(30L)).build();
    }

    public static boolean checkSecretKey(String key) {
        return key.equals(sKey);
    }

    static {
        LOG_START = AppName + " - start service %S";
        LOG_FAIL = AppName + " - %S service was fail.";
        sKey = "403a054a-f141-4412-ad7f-c077422bc01a";
    }
}
