package com.lj.phoneNumber.config;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        // 允许前端域名（开发环境为8080，生产环境替换为实际域名）
        config.addAllowedOrigin("");
        config.setAllowedOrigins(Arrays.asList(
                "http://localhost:8080",
                "http://101.43.2.56:7001",
                "http://www.ljzzw.com.cn:7001"
            ));
        // 允许携带cookie（对应前端withCredentials: true）
        config.setAllowCredentials(true);
        // 允许所有请求方法（GET/POST/PUT/DELETE等）
        config.addAllowedMethod("*");
        // 允许所有请求头（包括自定义的token头）
        config.addAllowedHeader("*");
        // 预检请求的缓存时间（秒），减少OPTIONS请求次数
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // 对所有接口生效
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}