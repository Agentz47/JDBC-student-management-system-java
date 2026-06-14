package database;

import java.sql.Connection;
import java.sql.DriverManager;


public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/student_management";

    private static final String USERNAME =
            "root";

    private static final String PASSWORD =
            "";

    public static Connection getConnection()
        throws Exception {

        return DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
    }
}
