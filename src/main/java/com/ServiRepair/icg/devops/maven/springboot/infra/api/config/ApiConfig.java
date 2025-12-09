package com.ServiRepair.icg.devops.maven.springboot.infra.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;
@Configuration
@ComponentScan("com.ServRepair.icg.devops.maven.springboot")
public class ApiConfig {
    @Bean
    public WebClient webClient(){
          return WebClient.builder().build();
    }
}
