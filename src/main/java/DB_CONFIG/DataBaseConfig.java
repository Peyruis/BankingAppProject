package DB_CONFIG;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Optional;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DataBaseConfig {

    private static final String URL = "jdbc:mysql://localhost:3306/banking_app";
    private static final String USER = "root";
    private static final String PASSWORD = "7Nd3X-&-z9&xR|advg/r";

    private static Properties propsDb() {
        var props = new Properties();
        props.setProperty("user", USER);
        props.setProperty("password", PASSWORD);
        return props;
    }


    public static Connection getConnectionDb() throws SQLException {
        return DriverManager.getConnection(DataBaseConfig.URL,DataBaseConfig.propsDb());
    }





}
