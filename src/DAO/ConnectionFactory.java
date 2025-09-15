package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public static Connection recuperarConexao() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/biblioteca?useTimezone=true&serverTimezone=UTC";
        String user = "root";
        String password = "";


        return DriverManager.getConnection(url, user, password);
    }
}
