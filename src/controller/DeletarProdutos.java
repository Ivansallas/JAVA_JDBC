package controller;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import dao.ConnectionFactory;

public class DeletarProdutos {
    
    @SuppressWarnings("resource")
    public static void deletarProdutos() {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o ID do produto a deletar: ");
        int idProduto = scanner.nextInt();

        try (Connection conn = ConnectionFactory.getConnection()) {
            System.out.println("Conectado ao banco de dados!");

            String sql = "DELETE FROM Produtos WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, idProduto);

                int linhasAfetadas = pstmt.executeUpdate();
                if (linhasAfetadas > 0) {
                    System.out.println("Produto deletado com sucesso!");
                } else {
                    System.out.println("Nenhum produto encontrado com o ID: " + idProduto);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
