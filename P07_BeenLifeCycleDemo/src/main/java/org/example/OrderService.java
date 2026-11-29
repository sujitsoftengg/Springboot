package org.example;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class OrderService {

    Map<String, Boolean> Order;

    public OrderService(){
        Order = new HashMap<>();
        System.out.println("Order Service Constructor");
    }

    @PostConstruct
    public void orderPlace (){
        Order.put("Grocery", true);
        Order.put("Furniture", true);
        Order.put("Medicine", false);
    }

    public boolean getOrderConfirmation(String item){
        return Order.get(item);
    }




}
