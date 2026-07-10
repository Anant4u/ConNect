package com.connect;

import com.connect.database.DBconnection;

import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Connection connection = DBconnection.getConnection();

        if(connection != null){
            System.out.println("Database Connected Successfully!");
        } else {
            System.out.println("Database Connection Failed!");
        }
    }
}