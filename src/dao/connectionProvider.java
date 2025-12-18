/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class connectionProvider {

    public static Connection getCon() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); //هو المسؤول عن تحميل درايفر MySQL JDBC علشان Java تعرف إزاي تتعامل مع قاعدة البيانات MySQL
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/inventory?useSSL=false", "root", "12345");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println(e);
            return null;
        }
    }
}
