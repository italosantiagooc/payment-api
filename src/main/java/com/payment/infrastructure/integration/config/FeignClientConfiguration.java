package com.payment.infrastructure.integration.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients("com.payment.infrastructure.integration")
public class FeignClientConfiguration {

}