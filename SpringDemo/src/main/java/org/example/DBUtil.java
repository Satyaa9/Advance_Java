package org.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    private static final String url = "jdbc:mysql://localhost:3306/student?useSSL=false&serverTimezone=UTC";
    private static final String user = "root";
    private static final String password = "root";

    static {
        try {
            // Register MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();  // This will show if the driver is missing
        }
    }

    public static Connection getConnection(){
        try {
            Connection con = DriverManager.getConnection(url,user,password);
            return con;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
