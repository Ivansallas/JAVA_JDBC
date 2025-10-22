import java.sql.*;

public class ListarProdutos {
    public static void main(String[] args) {

        try (Connection conn = ConnectionFactory.getConnection()) {
            System.out.println("Conectado ao banco de dados!");

            // Exemplo: listar todos os produtos com seus IDs
            String sql = "SELECT id, nome, preco, estoque FROM Produtos";
            try (Statement stmt = conn.createStatement();
                    ResultSet rs = stmt.executeQuery(sql)) {

                while (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id") +
                            ", Produto: " + rs.getString("nome") +
                            ", Preço: " + rs.getDouble("preco") +
                            ", Estoque: " + rs.getInt("estoque"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
