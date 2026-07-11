package com.connect.dao;

import com.connect.database.DBconnection;
import com.connect.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class UserDAO {

    public int registerUser(User user) {

        int userId = -1;

        String query = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

        try {

            Connection connection = DBconnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(
                    query,
                    Statement.RETURN_GENERATED_KEYS
            );


            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());


            int result = ps.executeUpdate();


            if(result > 0) {

                var generatedKeys = ps.getGeneratedKeys();

                if(generatedKeys.next()) {

                    userId = generatedKeys.getInt(1);

                }
            }


            ps.close();
            connection.close();


        } catch(Exception e) {

            e.printStackTrace();

        }


        return userId;
    }
    public boolean checkEmailExists(String email)
    {

        boolean exists = false;

        String query = "SELECT email FROM users WHERE email=?";

        try {

            Connection connection = DBconnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, email);

            var resultSet = ps.executeQuery();

            if(resultSet.next()) {
                exists = true;
            }

            ps.close();
            connection.close();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return exists;
    }
    public User getUserByEmail(String email) {

        User user = null;

        String query = "SELECT * FROM users WHERE email=?";

        try {

            Connection connection = DBconnection.getConnection();

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, email);

            var resultSet = ps.executeQuery();

            if(resultSet.next()) {

                user = new User();

                user.setUserId(resultSet.getInt("user_id"));
                user.setName(resultSet.getString("name"));
                user.setEmail(resultSet.getString("email"));
                user.setPassword(resultSet.getString("password"));

            }

            ps.close();
            connection.close();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return user;
    }
}

