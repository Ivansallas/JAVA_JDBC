package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/ecommercejdbc";
        String user = "root";
        String password = "1234";

        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException erro) {
            System.err.println("Erro ao conectar ao banco de dados.");
            erro.printStackTrace();
            throw erro;
        }
    }

}
