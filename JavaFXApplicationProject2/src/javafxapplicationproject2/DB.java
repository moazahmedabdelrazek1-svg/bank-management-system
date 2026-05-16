package javafxapplicationproject2;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {

    public static Connection DBConnection() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");

            Connection conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:xe",
                "joo",
                "joo"
            );

            System.out.println("Connected Successfully!");
            return conn;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}