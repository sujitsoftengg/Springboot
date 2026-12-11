package org.example;


import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("bean_main.xml");
        ClassPathXmlApplicationContext applicationContext = new ClassPathXmlApplicationContext("bean_main.xml");
        // get been by type
//        OrderService myOrderService = context.getBean(OrderService.class);

        // get been by id/name
//        OrderService orderService = (OrderService) context.getBean("orderService");

        OrderService orderService = (OrderService) context.getBean("orderService", OrderService.class);
        PaymentService paymentService = (PaymentService) context.getBean("paymentService", PaymentService.class);
        NotificationService notificationService = (NotificationService) context.getBean("notificationService", NotificationService.class);
        UserService userService = (UserService) context.getBean("userService", UserService.class);

        orderService.placeOrder();
        paymentService.pay();
        notificationService.sendNotificationAfterPayment();
        notificationService.sendNotificationAfterOrder();
        System.out.println(userService.getAnyValue()); // Sujit
        System.out.println(userService.getUserIds());  // [Amit, Sumi, Sujit]

        applicationContext.close(); // this call for pre destroy method



    }
}
