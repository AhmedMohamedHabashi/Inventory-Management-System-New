package inventory_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Inventory_Management_System {

    public static void main(String[] args) {
        // معلومات الاتصال بقاعدة البيانات
        String url = "jdbc:mysql://localhost:3306/inventory_db"; 
        String user = "YOUR_DB_USER"; 
        String password = "YOUR_DB_PASSWORD"; // ← غيّرها للباسورد بتاع MySQL عندك

        try {
            // إنشاء الاتصال
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Done Connection");

            // أغلق الاتصال بعد التأكد
            conn.close();
        } catch (SQLException e) {
            System.out.println("❌No connection");
            e.printStackTrace();
        }
    }
}

