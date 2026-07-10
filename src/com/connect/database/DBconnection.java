package com.connect.database;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBconnection {

    public static Connection getConnection() {

        Connection connection = null;

        try {

            Properties properties = new Properties();

            FileInputStream file = new FileInputStream("config.properties");

            properties.load(file);


            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.user");
            String password = properties.getProperty("db.password");


            connection = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

        } catch(Exception e) {

            e.printStackTrace();

        }

        return connection;
    }
}