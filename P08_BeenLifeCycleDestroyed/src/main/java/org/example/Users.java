package org.example;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class Users {

    Map<Integer, String> users;

    public Users() {
        System.out.println("Constructor Called : " + getClass());
    }

    @PostConstruct
    public void InitializationCallback(){
        users = new HashMap<>();
        users.put(1, "Sujit Tomar");
        users.put(2, "Amit Kumar");
        users.put(3, "Shivam Kumar");
    }

    public String getDetails(int key){
        return users.get(key);
    }

    @PreDestroy
    public void clean() {
        users.clear();
        System.out.println(getClass() + " Been is Destroy ");
    }


}
