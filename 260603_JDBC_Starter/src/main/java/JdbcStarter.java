import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcStarter {
    public static void main(String[] args) {
        // what I need for a db connection
        // server ip
        // port
        // username
        // passwd
        // db - name
        String host = "jdbc:postgresql://localhost:5432/";
        String user = "postgres";
        String pass = "geheim123";
        String dbName = "demo_delete_latest_03_06_2026";

        try {
            Connection connection = DriverManager.getConnection(
                    host + dbName, // url
                    user,
                    pass
            );
        } catch (SQLException sqex) {
            sqex.printStackTrace();
        }
    }
}
