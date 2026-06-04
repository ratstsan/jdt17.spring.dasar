package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.db.HelloDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DuplicateBeanConfiguration {

    @Bean
    public HelloDTO foo1() {
        HelloDTO dto = new HelloDTO();
        dto.setMessage("Ini Bean Foo Pertama");
        return dto;
    }

    @Bean
    public HelloDTO foo2() {
        HelloDTO dto = new HelloDTO();
        dto.setMessage("Ini Bean Foo Kedua");
        return dto;
    }
}