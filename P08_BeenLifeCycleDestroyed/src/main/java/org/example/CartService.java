package org.example;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

// @Component
// this is handle from AppConfig
public class CartService {

    Map<Integer, String> cart;

    public CartService() {
        System.out.println("Constructor Called : " + getClass());
    }

//    @PostConstruct
//    public void InitializationCallback(){
//        cart = new HashMap<>();
//        cart.put(1, "Mango");
//        cart.put(2, "Apple");
//        cart.put(3, "Banana");
//    }

    // this is handle from AppConfig
    public void start(){
        cart = new HashMap<>();
        cart.put(1, "Mango");
        cart.put(2, "Apple");
        cart.put(3, "Banana");
    }

    public String getDetails(int key){
        return cart.get(key);
    }

    public void stop()  {
        cart.clear();
        System.out.println(getClass() + " Been is Destroy ");
    }


}
