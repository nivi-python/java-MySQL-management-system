import java.sql.*;

public class DBConnection {
    // Un MySQL password ah inga maathidu ma
    static String URL = "jdbc:mysql://localhost:3306/company_db";
    static String USER = "root";
    static String PASS = "1234";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
