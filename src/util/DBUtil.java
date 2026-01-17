package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    private static final String URl = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Admin@123";

    public static Connection getConnection() {
        try{
            return DriverManager.getConnection(URl,USER,PASSWORD);
        }
        catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }

}
