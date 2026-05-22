package com.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionSV {
    // Đường dẫn kết nối đến MySQL database 'quanly_sinhvien' vừa tạo
    private static final String URL = "jdbc:mysql://localhost:3306/quanly_sinhvien?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&characterEncoding=UTF-8";
    private static final String USERNAME = "root";
    private static final String PASSWORD = ""; // Nếu XAMPP của bạn có đặt mật khẩu mysql thì điền vào đây, mặc định là để trống

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Tải Driver JDBC mã nguồn MySQL mới
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Kết nối Database quanly_sinhvien thất bại: " + e.getMessage());
        }
        return conn;
    }
}