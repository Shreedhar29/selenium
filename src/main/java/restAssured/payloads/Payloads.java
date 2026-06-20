package restAssured.payloads;

import restAssured.pojo.User;

import java.util.Map;

public class Payloads {

    public static User usernamePassword(){
        return new User("admin","password123");
    }
}
