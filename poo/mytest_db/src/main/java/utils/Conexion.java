package utils;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;

public class Conexion {
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
                    + "database=dbtest;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true;";
    private static final String USER = "SA";
    private static final String PASSWORD = "Password-123";

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static String getUrl() {
        return URL;
    }

    public static String getUser() {
        return USER;
    }

    public static String getPassword() {
        return PASSWORD;
    }
}
