package org.example;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

        /*
        In This module we learn how to before load or inject data of Auto method calling by spring. It is Initialization stage, before been creat.
        1. Initializing Been
        2. Init Method
        3. Post Construct
         */
public class Main {
    static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // Initializing Been
        CartService cartService = context.getBean(CartService.class);
        System.out.println(cartService.getValue(1));

        // Init Method
        UserService user = context.getBean(UserService.class);
        System.out.println(user.getValue("Rohit"));

        //Post Construct
        OrderService myOrder = context.getBean(OrderService.class);
        System.out.println(myOrder.getOrderConfirmation("Grocery"));




    }
}
