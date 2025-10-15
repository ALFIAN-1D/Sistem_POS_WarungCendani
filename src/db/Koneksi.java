package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/db_kasir"; // ganti nama DB lo
    private static final String USER = "root"; // ganti sesuai user mysql
    private static final String PASS = "";     // ganti sesuai password mysql

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
