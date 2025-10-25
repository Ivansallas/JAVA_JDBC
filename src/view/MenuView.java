package view;

import java.util.Scanner;

public class MenuView {

    public static int showMainMenuAndGetOption(Scanner scanner) {
        while (true) {
            System.out.println("Menu de acesso banco de dados!");
            System.out.println("1. Listar produtos");
            System.out.println("2. Inserir novo produto");
            System.out.println("3. Deletar produto");
            System.out.println("4. Atualizar produto");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                int opcao = scanner.nextInt();
                scanner.nextLine(); // consome quebra de linha
                if (opcao >= 1 && opcao <= 5) {
                    return opcao;
                }
                System.out.println("Opção inválida! Tente novamente.\n");
            } else {
                // Verifica se há entrada disponível antes de consumir
                if (scanner.hasNextLine()) {
                    scanner.nextLine(); // descarta entrada inválida
                }
                System.out.println("Por favor, digite um número válido.\n");
            }
        }
    }

    public static void showListHeader() {
        System.out.println("Listando produtos...");
    }

    public static void showInsertHeader() {
        System.out.println("Inserindo novo produto...");
    }

    public static void showDeleteHeader() {
        System.out.println("Deletando produto...");
    }

    public static void showExitMessage() {
        System.out.println("Encerrando o programa...");
    }

    public static void showUpdateHeader() {
        System.out.println("Atualizando produto...");
    }
}
