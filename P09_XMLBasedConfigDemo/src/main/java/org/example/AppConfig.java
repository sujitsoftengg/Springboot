package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// this file not for xml. It is only for compare that how to work in Annotation base and xml base difference.

@Configuration
public class AppConfig {

    @Bean
    public OrderService getOrderService(){
        return new OrderService();
    }

    @Bean
    public OrderService getOrderService2(){
        return new OrderService();
    }



}
