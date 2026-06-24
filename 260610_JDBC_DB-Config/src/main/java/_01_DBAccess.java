import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

@Slf4j
public class _01_DBAccess {
    // your tur: make this class to a singleton
    private String url;
    private String user;
    private String password;
    private String driver;

    private Connection connection;

    public static _01_DBAccess instance = null;

    public static _01_DBAccess getInstance() {
        if (instance == null) {
            instance = new _01_DBAccess();
        }
        return instance;
    }

    private _01_DBAccess() {
        try {
            // load properties
            loadProperties("db.properties");
            // establish connection to db
            connect("_3apos_student");
            log.info("Connected to database successfully");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void connect(String dbName) throws SQLException {
        connection = DriverManager.getConnection(
                this.url + dbName,
                user,
                password
        );
    }

    private void loadProperties(String filename) {
        Path path = Paths.get(
                System.getProperty("user.dir"),
                "src","main","resources",filename
        );

        try{
            InputStream inputStream = Files.newInputStream(path);
            Properties properties = new Properties();
            properties.load(inputStream);

            this.url = properties.getProperty("url");
            this.user = properties.getProperty("user");
            this.password = properties.getProperty("password");
            this.driver = properties.getProperty("driver");
        } catch (IOException ioex) {
            log.info("Failed to laod the properties...");
            ioex.printStackTrace();
        }
    }

    public Statement getStatement() throws SQLException{
        return connection.createStatement();
    }
}
