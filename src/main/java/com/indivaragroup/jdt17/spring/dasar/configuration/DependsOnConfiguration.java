package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.db.HelloDTO; // Import DTO kamu
import com.indivaragroup.jdt17.spring.dasar.db.WorldDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

@Configuration
public class DependsOnConfiguration {

    @Bean
    @DependsOn(value = "bar") // foo baru dibuat SETELAH bar selesai
    public HelloDTO foo() {
        System.out.println("Membuat Bean: foo");
        return new HelloDTO();
    }

    @Bean
    public WorldDTO bar() {
        System.out.println("Membuat Bean: bar");
        return new WorldDTO();
    }
}