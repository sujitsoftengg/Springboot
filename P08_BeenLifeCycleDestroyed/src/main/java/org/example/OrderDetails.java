package org.example;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

// Disposable Been

@Component
public class OrderDetails implements DisposableBean {

    Map<Integer, String> order;

    public OrderDetails() {
        System.out.println("Constructor Called : " + getClass());

    }

    @PostConstruct
    public void InitializationCallback(){
        order = new HashMap<>();

        order.put(1, "Fruits");
        order.put(2, "Grocery");
        order.put(3, "Vegetable");
    }

    public String getDetails(int key){
        return order.get(key);
    }


    @Override
    public void destroy() throws Exception {
        order.clear();
        System.out.println(getClass() + " Been is Destroy ");
    }
}
