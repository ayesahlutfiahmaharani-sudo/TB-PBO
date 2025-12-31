import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseHelper {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/maharani_fashion",
                "root", ""
            );
        } catch (SQLException e) {
            System.out.println("Koneksi database gagal: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}

