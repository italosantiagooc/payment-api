package com.payment.application.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MvcConfiguration implements WebMvcConfigurer {

  @Override
  public void addCorsMappings(final CorsRegistry registry) {
    registry.addMapping("/transfer/**")
        .allowedOrigins(
            "http://localhost:3000"
        )
        .allowedMethods("POST", "OPTIONS")
        .allowedHeaders("Content-Type", "Accept")
        .allowCredentials(true)
        .maxAge(3600);
  }
}