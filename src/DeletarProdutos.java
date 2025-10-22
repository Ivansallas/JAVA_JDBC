import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeletarProdutos {
    public static void main(String[] args) {

        int idProduto = 7; // ID do produto que você quer deletar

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
