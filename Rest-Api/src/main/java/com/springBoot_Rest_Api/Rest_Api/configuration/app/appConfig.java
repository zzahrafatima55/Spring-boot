package com.springBoot_Rest_Api.Rest_Api.configuration.app;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class appConfig {
    @Bean
    public ModelMapper getModelMapper(){
        return new ModelMapper();
    }
}
