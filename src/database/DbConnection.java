package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
    static Connection con;
    public static Connection getConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/billing_software","root","rishabh@123");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return con;
    }
}
