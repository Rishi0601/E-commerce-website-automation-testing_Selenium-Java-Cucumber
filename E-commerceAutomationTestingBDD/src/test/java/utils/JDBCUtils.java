package utils;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class JDBCUtils {
    
    public static Connection con;
    static PropertiesReader properties=new PropertiesReader();
    static Properties prop=properties.loadProperties();

    public static Connection getConnection(){
        try {
            con=DriverManager.getConnection(prop.getProperty("jdbcUrl"),prop.getProperty("username"),prop.getProperty("password"));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return con;
    }

    public boolean tableExists(Connection connection, String tableName) throws SQLException {
        DatabaseMetaData meta = connection.getMetaData();
        ResultSet resultSet = meta.getTables(null, null, tableName, new String[] {"TABLE"});
        return resultSet.next();
    }
}
