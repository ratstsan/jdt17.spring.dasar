package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.db.HelloDTO;
import com.indivaragroup.jdt17.spring.dasar.db.WorldDTO;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;


@Configuration
public class BeanConfiguration {
    @Bean
    HelloDTO hello(){
        return new HelloDTO();
    }
    @Bean
    public WorldDTO world(){
        return new WorldDTO();
    }

}
