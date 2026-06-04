package com.indivaragroup.jdt17.spring.dasar.configuration;

// Tambahkan kedua import ini
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // <-- 1. Kasih tahu Spring kalau ini class konfigurasi
public class JDTConfiguration {

    @Bean // <-- 2. Kasih tahu Spring untuk mendaftarkan method ini sebagai Bean
    public String getInitialConfiguration(){
        return " JDT17 config";
    }
}