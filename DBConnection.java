import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static String url = "jdbc:mysql://localhost:3306/employee_db";
    static String username = "root";
    static String password = "lahari@2005";

    public static Connection getConnection() {

        try {

            Connection con = DriverManager.getConnection(
                    url,
                    username,
                    password
            );

            return con;

        } catch (Exception e) {

            System.out.println("Database Connection Failed!");

            return null;
        }
    }
}
