package org.example;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

// InitializingBean Method

@Component
public class CartService implements InitializingBean {

    Map<Integer, String> mp;

    public CartService(){
        mp = new HashMap<>();
        System.out.println("Cart Service constructor called");
    }

    public void AddtoCart(){
        System.out.println("Item Added in Cart");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("initialization callback");
        mp.put(1, "Sujit");
        mp.put(2, "Amit");
    }

    public String getValue(int key) {
        return mp.get(key);
    }

}
