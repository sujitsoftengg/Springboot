package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class); // IOC Container Interect with Aplication Context


        OrderService order = context.getBean(OrderService.class); // I tell to spring that i want bean of OrderService
        order.placeOrder();

        // IOC also manage AppConfig File below are demo
        AppConfig appConfig = (AppConfig) context.getBean("appConfig");
        AppConfig config = context.getBean(AppConfig.class);

        appConfig.demo();
        config.demo();


    }
}
