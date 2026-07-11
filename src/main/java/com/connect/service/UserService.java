package com.connect.service;

import com.connect.dao.UserDAO;
import com.connect.model.User;
import com.connect.util.PasswordUtil;

public class UserService
    {

    private UserDAO userDAO;

    public UserService()
    {
        userDAO = new UserDAO();
    }


    public boolean register(User user)
    {

        if(user.getEmail() == null || user.getEmail().isEmpty())
        {
            return false;
        }


        if(userDAO.checkEmailExists(user.getEmail()))
        {

            System.out.println("Email already registered!");

            return false;
        }

        String hashedPassword = PasswordUtil.hashPassword(user.getPassword());
        user.setPassword(hashedPassword);
        return userDAO.registerUser(user);
    }
    public boolean login(String email, String password)
    {

        User user = userDAO.getUserByEmail(email);

        if(user == null)
        {

            System.out.println("User not found!");

            return false;
        }


        boolean passwordMatch = PasswordUtil.checkPassword(
                password,
                user.getPassword()
        );


        if(passwordMatch)
        {

            System.out.println("Login Successful!");

            return true;
        }
        else
        {

            System.out.println("Invalid Password!");

            return false;
        }
    }
}

