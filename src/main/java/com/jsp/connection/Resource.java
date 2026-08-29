package com.jsp.connection;

import java.sql.Connection;
import java.sql.SQLException;

public class Resource {

    public static Connection connection() throws SQLException {
        return Resources.getDatasource().getConnection();
    }
}