package ro.emanuel.shoeshop.helpers;

import java.sql.*;
import java.util.Properties;

public class DBHelper {

    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            Properties connectionProps = new Properties();
            connectionProps.put("user", "root");
            connectionProps.put("password", "root");

            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/shoeShop", connectionProps);
            System.out.println("Conexiunea la baza de date shoeShop a fost realizată cu succes!");
        }
        return conn;
    }

    public static void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
