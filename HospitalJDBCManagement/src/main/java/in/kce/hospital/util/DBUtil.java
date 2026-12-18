
package in.kce.hospital.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {

    public static Connection getConnection() throws Exception {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/hospital";
        String username = "root";
        String password = "Rihana/123";

        return DriverManager.getConnection(
            url, username, password
        );
    }
}
