package com.indivaragroup.jdt17.spring.dasar.exam.configuration;


import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class WarehouseConfiguration {

    @Bean
    Warehouse MainWarehouse() {
        return new Warehouse("Main Warehouse", 1000);
    }
}
