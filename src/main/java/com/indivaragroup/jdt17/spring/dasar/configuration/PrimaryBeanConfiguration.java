package com.indivaragroup.jdt17.spring.dasar.configuration;

import com.indivaragroup.jdt17.spring.dasar.db.WorldDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class PrimaryBeanConfiguration {

    @Primary // <-- Ini menjadikannya pilihan utama
    @Bean
    public WorldDTO world1(){
        WorldDTO w = new WorldDTO();
        w.setName("Ini Dunia Utama (Primary)");
        return w;
    }

    @Bean
    public WorldDTO world2(){
        WorldDTO w = new WorldDTO();
        w.setName("Ini Dunia Kedua");
        return w;
    }
}