package com.indivaragroup.jdt17.spring.dasar.exam.configuration;

import com.indivaragroup.jdt17.spring.dasar.exam.DistributionService;
import com.indivaragroup.jdt17.spring.dasar.exam.model.Warehouse;
import com.indivaragroup.jdt17.spring.dasar.exam.service.Sales;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@Import({WarehouseConfiguration.class, SalesConfiguration.class})
public class DistributionConfiguration {

    @Bean
    public DistributionService distributionService(
            Warehouse warehouse,
            @Qualifier("motorcycleOne") Sales salesOne,
            @Qualifier("motorcycleTwo") Sales salesTwo,
            @Qualifier("motorcycleThree") Sales salesThree,
            @Qualifier("carOne") Sales salesFour,
            @Qualifier("carTwo") Sales salesFive
    ){
        return new DistributionService(warehouse, salesOne,salesTwo,salesThree,salesFour,salesFive);
    }
}
