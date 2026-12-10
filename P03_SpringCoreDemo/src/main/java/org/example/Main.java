package org.example;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    static void main(String[] args) {
        /*

        //In this process object create and handle by my self

        PaymentService paymentOnline = new PaymentService();
          // Constructor Injection
        OrderService order = new OrderService(paymentOnline);
        order.placeOrder();

        */

        // In this process Obj handle by spring that's call been
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
        order.placeOrder();

//        PaymentService payment = context.getBean(PaymentService.class);
//        payment.pay();

        Users user = context.getBean(Users.class);
        System.out.println(user.getAge());

    }

}
