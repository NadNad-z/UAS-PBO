package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            String url = "jdbc:mysql://localhost:3306/yuspetshop"; 
            String user = "root"; // sesuaikan dengan user MySQL kamu
            String pass = "";     // sesuaikan dengan password MySQL kamu
            conn = DriverManager.getConnection(url, user, pass);
        }
        return conn;
    }
}

