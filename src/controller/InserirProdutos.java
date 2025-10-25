package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

import dao.ConnectionFactory;

public class InserirProdutos {

    @SuppressWarnings("resource")
    public static void inserirProdutos() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do produto: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a descrição do produto: ");
        String descricao = scanner.nextLine();
        
        System.out.print("Digite o preço do produto: ");
        double preco = scanner.nextDouble();

        System.out.print("Digite a quantidade em estoque: ");
        int estoque = scanner.nextInt();

        try (Connection conn = ConnectionFactory.getConnection()) {
            System.out.println("Conectado ao banco de dados!");

            String sql = "INSERT INTO Produtos (nome, descricao, preco, estoque) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                // ✅ Agora usa as variáveis digitadas pelo usuário
                pstmt.setString(1, nome);
                pstmt.setString(2, descricao);
                pstmt.setDouble(3, preco);
                pstmt.setInt(4, estoque);

                pstmt.executeUpdate();
                System.out.println("Produto inserido com sucesso: " + nome);
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao inserir produto: " + erro.getMessage());
        } 
    }
}
