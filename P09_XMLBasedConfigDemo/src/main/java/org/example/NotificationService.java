package org.example;


public class NotificationService {

    private PaymentService paymentService;
    private OrderService orderService;

    // in this constructor we know how to injection dependencies in xml based
    public NotificationService(PaymentService paymentService, OrderService orderService) {
        this.paymentService = paymentService;
        this.orderService = orderService;
        System.out.println("Notification Service Created");
    }

    public void sendNotificationAfterPayment(){
        if (paymentService != null){
            System.out.println("Payment Notification Sent");

        }
    }


    public void sendNotificationAfterOrder(){
        if (orderService != null){
            System.out.println("Order Notification Sent");
        }
    }

    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }
}
