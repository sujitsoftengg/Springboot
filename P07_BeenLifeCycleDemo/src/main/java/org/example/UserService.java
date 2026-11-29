package org.example;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

//@Component
public class UserService {

    Map <String, Integer> users ;

    public UserService(){
        System.out.println("User Service Constructor");
    }

    public void start(){
        users = new HashMap<>();
        users.put("Rohit", 26);
        users.put("Shivam", 66);
    }

    public Integer getValue(String key) {
        return users.get(key);
    }


}
