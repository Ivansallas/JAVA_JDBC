import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InserirProdutos {
    public static void main(String[] args) {

        try (Connection conn = ConnectionFactory.getConnection()) {
            System.out.println("Conectado ao banco de dados!");

            // Exemplo: inserir um novo produto
            String sql = "INSERT INTO Produtos (nome, preco, estoque) VALUES (?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                // Definindo os valores dos parâmetros
                pstmt.setString(1, "Mouse Gamer");
                pstmt.setDouble(2, 99.99);
                pstmt.setInt(3, 10);
                pstmt.executeUpdate();
                System.out.println("Produto inserido com sucesso: Mouse Gamer");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
