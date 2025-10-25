package model;

import java.util.Scanner;

import controller.InserirProdutos;
import controller.ListarProdutos;
import controller.DeletarProdutos;

public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("Menu de acesso banco de dados!");
            System.out.println("1. Listar produtos");
            System.out.println("2. Inserir novo produto");
            System.out.println("3. Deletar produto");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            // Verifica se a entrada é um inteiro
            while (!scanner.hasNextInt()) {
                System.out.print("Por favor, digite um número válido: ");
                scanner.next();
            }
            opcao = scanner.nextInt();
            // Consome a quebra de linha pendente para evitar problemas com nextLine() em leituras subsequentes
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Listando produtos...");
                    ListarProdutos.listarProdutos();
                    break;
                case 2:
                    System.out.println("Inserindo novo produto...");
                    InserirProdutos.inserirProdutos();
                    break;
                case 3:
                    System.out.println("Deletando produto...");
                    DeletarProdutos.deletarProdutos();
                    break;
                case 4:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            System.out.println();
        } while (opcao != 4);

        scanner.close();
    }
}
