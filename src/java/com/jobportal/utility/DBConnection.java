package com.jobportal.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/jobportal",
                "root",
                "Ayush@813104"
            );

            System.out.println("DB Connected Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }
//    public static void main(String args[]){
//       Connection abc= getConnection();
//        System.out.println(abc);
//    }
}