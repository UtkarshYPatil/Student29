package com.jdbc;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionTest {

    public static void main(String[] args) {
        System.out.println("Connecting to " + DBConfig.URL + " ...");

        // try-with-resources closes the connection, statement and result set automatically
        try (Connection con = DriverManager.getConnection(DBConfig.URL, DBConfig.USERNAME, DBConfig.PASSWORD);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT 1")) {

            System.out.println("Connection successful!");

            DatabaseMetaData meta = con.getMetaData();
            System.out.println("Database : " + meta.getDatabaseProductName() + " " + meta.getDatabaseProductVersion());
            System.out.println("Driver   : " + meta.getDriverName() + " " + meta.getDriverVersion());

            if (rs.next() && rs.getInt(1) == 1) {
                System.out.println("Verification query SELECT 1 returned 1. Database is working.");
            }
        } catch (SQLException e) {
            // the program does not crash, it only prints the reason
            System.out.println("Connection failed!");
            System.out.println("Reason     : " + e.getMessage());
            System.out.println("SQL State  : " + e.getSQLState());
            System.out.println("Check that MySQL is running and the URL, username and password in DBConfig are correct.");
        }

        System.out.println("Program finished.");
    }
}
