package MetaData;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.jsp.connection.Resource;

public class DriverMetaData {
    public static void driverMeta() {
        try (Connection connection = Resource.connection()) {

            DatabaseMetaData metaData = connection.getMetaData();
           

            System.out.println("----------------------------------------------------------------");
            System.out.println("Database Metadata");
            System.out.println("----------------------------------------------------------------");
            System.out.println("Database Product  : " + metaData.getDatabaseProductName());
            System.out.println("Database Version  : " + metaData.getDatabaseProductVersion());
            System.out.println("Driver Name       : " + metaData.getDriverName());
            System.out.println("Driver Version    : " + metaData.getDriverVersion());
            System.out.println("JDBC URL          : " + metaData.getURL());
            System.out.println("Username          : " + metaData.getUserName());

            System.out.println("----------------------------------------------------------------");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
