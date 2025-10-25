package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Produto;
import model.ProdutoDetalhe;

public class ProdutoDAO {

    public boolean inserir(Produto produto) {
        String sql = "INSERT INTO Produtos (nome, descricao, preco, estoque) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, produto.nome());
            pstmt.setString(2, produto.descricao());
            pstmt.setDouble(3, produto.preco());
            pstmt.setInt(4, produto.estoque());
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean deletar(int id) {
        String sql = "DELETE FROM Produtos WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public List<ProdutoDetalhe> listarTodos() {
        String sql = "SELECT id, nome, descricao, preco, estoque FROM Produtos";
        List<ProdutoDetalhe> lista = new ArrayList<>();
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                ProdutoDetalhe p = new ProdutoDetalhe(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("descricao"),
                    rs.getDouble("preco"),
                    rs.getInt("estoque")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            // retorna lista vazia em caso de erro
        }
        return lista;
    }

    public ProdutoDetalhe buscarPorId(int id) {
        String sql = "SELECT id, nome, descricao, preco, estoque FROM Produtos WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new ProdutoDetalhe(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("descricao"),
                        rs.getDouble("preco"),
                        rs.getInt("estoque")
                    );
                }
            }
        } catch (SQLException e) {
            // retorna null em caso de erro
        }
        return null;
    }

    public boolean atualizar(ProdutoDetalhe produto) {
        String sql = "UPDATE Produtos SET nome = ?, descricao = ?, preco = ?, estoque = ? WHERE id = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, produto.nome());
            pstmt.setString(2, produto.descricao());
            pstmt.setDouble(3, produto.preco());
            pstmt.setInt(4, produto.estoque());
            pstmt.setInt(5, produto.id());
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}
