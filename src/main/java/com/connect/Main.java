package com.connect;

import com.connect.service.UserService;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        boolean result = userService.login(
                "test@gmail.com",
                "wrong123"
        );


        if(result) {
            System.out.println("Access Granted");
        }
        else {
            System.out.println("Access Denied");
        }
    }
}