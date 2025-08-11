package com.rafaelcorp.clientservice.config;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@EnableFeignClients(basePackages = "com.rafaelcorp.clientservice.*")
@Configuration
public class FeignConfig {

}
