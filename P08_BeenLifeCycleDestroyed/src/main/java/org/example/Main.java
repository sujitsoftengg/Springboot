package org.example;


import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        ConfigurableApplicationContext closeContext = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderDetails orderDetail = context.getBean(OrderDetails.class);
        CartService cart = context.getBean(CartService.class);
        Users user = context.getBean(Users.class);

        // PostConstruct
        System.out.println(orderDetail.getDetails(2));
        System.out.println(cart.getDetails(3));
        System.out.println(user.getDetails(1));

        // Distruction Callback : - Disposable Been, Destroy Method, Pre Destroy

        closeContext.close();





    }

}
