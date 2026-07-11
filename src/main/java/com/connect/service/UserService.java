package com.connect.service;

import com.connect.dao.UserDAO;
import com.connect.model.User;
import com.connect.util.PasswordUtil;
import com.connect.dao.StudentDAO;
import com.connect.model.Student;

public class UserService
    {

        private UserDAO userDAO;
        private StudentDAO studentDAO;

        public UserService()
        {
            userDAO = new UserDAO();
            studentDAO = new StudentDAO();
        }


        public boolean register(User user, Student student)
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
        int userId = userDAO.registerUser(user);

        if(userId == -1)
        {
            return false;
        }


        student.setUserId(userId);

        return studentDAO.registerStudent(student);
    }


        public User login(String email, String password)
        {

            User user = userDAO.getUserByEmail(email);

            if(user == null)
            {
                System.out.println("User not found!");
                return null;
            }


            boolean passwordMatch = PasswordUtil.checkPassword(
                    password,
                    user.getPassword()
            );


            if(passwordMatch)
            {
                System.out.println("Login Successful!");
                return user;
            }
            else
            {
                System.out.println("Invalid Password!");
                return null;
            }
        }
}


