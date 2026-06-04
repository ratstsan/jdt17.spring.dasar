package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;
import com.indivaragroup.jdt17.spring.dasar.exam.service.SalesCar;
import com.indivaragroup.jdt17.spring.dasar.exam.service.SalesMotorcycle;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class SalesConfiguration {
    @Bean
    @Qualifier("motorcycleOne")
    Sales motorcycleOne() {return new SalesMotorcycle("Andi","Zona A");}

    @Bean
    @Qualifier("motorcycleTwo")
    Sales motorcycleTwo() {return new SalesMotorcycle("Budi","Zona B");}

    @Bean
    @Qualifier("motorcycleThree")
    Sales motorcycleThree() {return new SalesMotorcycle("Cici","Zona C");}

    @Bean
    @Qualifier("carOne")
    Sales carOne() {return new SalesCar("Dedi","Zona D");}

    @Bean
    @Qualifier("carTwo")
    Sales carTwo() {return new SalesCar("Eka","Zona E");}
}
