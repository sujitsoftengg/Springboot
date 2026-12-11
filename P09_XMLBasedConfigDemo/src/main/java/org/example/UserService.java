package org.example;
import java.util.List;

public class UserService {
    private List<String> userIds;
    private String anyValue;


    public UserService(List<String> userIds) {
        this.userIds = userIds;
        System.out.println("UserService constructor");
    }

    public List<String> getUserIds() {
        return userIds;
    }

    public String getAnyValue() {
        return anyValue;
    }

    public void setAnyValue(String anyValue) {
        this.anyValue = anyValue;
    }


}
