import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class database {

    private static final String URL =
            "jdbc:mysql://localhost:3306/projet_java?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println(" Database connected");
            return conn;
        } catch (SQLException e) {
            System.out.println(" Database connection failed");
            e.printStackTrace();
            return null;
        }}


    }
