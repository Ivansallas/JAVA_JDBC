package controller;
import java.sql.*;

import dao.ConnectionFactory;

public class ListarProdutos {
    
    public static void listarProdutos() {

        try (Connection conn = ConnectionFactory.getConnection()) {
            System.out.println("Conectado ao banco de dados!");

            // Exemplo: listar todos os produtos com seus IDs
            String sql = "SELECT id, nome, descricao, preco, estoque FROM Produtos";
            try (Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id") +
                            ", Produto: " + rs.getString("nome") +
                            ", Descrição: " + rs.getString("descricao") +
                            ", Preço: " + rs.getDouble("preco") +
                            ", Estoque: " + rs.getInt("estoque"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
