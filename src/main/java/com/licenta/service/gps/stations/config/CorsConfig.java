package com.licenta.service.gps.stations.config;

import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

public class CorsConfig {
//    GET, POST, DELETE, PUT, OPTIONS, HEAD, CONNECT, OPTIONS, TRACE, PATCH"  --htcacces
//    "GET", "POST", "PUT", "DELETE"  --era inainte aici, in backend
    @Bean
    public WebMvcConfigurer corsConfigurer(){
return new WebMvcConfigurer() {

    @Override
    public void addCorsMappings(CorsRegistry registry){
        registry.addMapping("/**")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD", "CONNECT", "OPTIONS", "TRACE", "PATCH")
                .allowedHeaders("*")
               // .allowedOrigins("http://localhost:9000");
                .allowedOrigins("http://10.21.28.32");
    }
};

    }
}
