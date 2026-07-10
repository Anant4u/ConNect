package com.connect.service;

import com.connect.dao.UserDAO;
import com.connect.model.User;

public class UserService {

    private UserDAO userDAO;

    public UserService() {
        userDAO = new UserDAO();
    }


    public boolean register(User user) {

        if(user.getEmail() == null || user.getEmail().isEmpty()) {
            return false;
        }


        if(userDAO.checkEmailExists(user.getEmail())) {

            System.out.println("Email already registered!");

            return false;
        }


        return userDAO.registerUser(user);
    }
}