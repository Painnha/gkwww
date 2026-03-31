package com.example.demo.utils;
import java.sql.Connection;
import javax.naming.InitialContext;
import javax.sql.DataSource;

public class DBConnection {
    public static Connection getConnection() {
        try {
            InitialContext ctx = new InitialContext();
            // Tra cứu Resource đã khai báo trong context.xml
            DataSource ds = (DataSource) ctx.lookup("java:comp/env/jdbc/qlchungcu");
            return ds.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}