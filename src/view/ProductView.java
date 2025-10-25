package view;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

import java.util.List;

import model.Produto;
import model.ProdutoDetalhe;

public class ProductView {

    // Coleta dados do produto do usuário e retorna um Produto
    public static Produto promptProduto(Scanner scanner) {
        String nome;
        while (true) {
            System.out.print("Digite o nome do produto: ");
            nome = scanner.nextLine().trim();
            if (!nome.isEmpty()) break;
            System.out.println("O nome não pode ser vazio. Tente novamente.");
        }

        System.out.print("Digite a descrição do produto: ");
        String descricao = scanner.nextLine();

        double preco = 0.0;
        while (true) {
            System.out.print("Digite o preço do produto (ex.: 10.50): ");
            try {
                // Opcionalmente padroniza para ponto como separador decimal
                scanner.useLocale(Locale.US);
                preco = scanner.nextDouble();
                scanner.nextLine(); // consome quebra de linha
                if (preco < 0) {
                    System.out.println("O preço não pode ser negativo.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Valor inválido. Tente novamente.");
                scanner.nextLine(); // limpa entrada
            }
        }

        int estoque = 0;
        while (true) {
            System.out.print("Digite a quantidade em estoque: ");
            try {
                estoque = scanner.nextInt();
                scanner.nextLine(); // consome quebra de linha
                if (estoque < 0) {
                    System.out.println("O estoque não pode ser negativo.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Valor inválido. Tente novamente.");
                scanner.nextLine();
            }
        }

        return new Produto(nome, descricao, preco, estoque);
    }

    // Coleta um ID inteiro para operações como deletar
    public static int promptId(Scanner scanner) {
        while (true) {
            System.out.print("Digite o ID: ");
            try {
                int id = scanner.nextInt();
                scanner.nextLine();
                if (id <= 0) {
                    System.out.println("ID deve ser um número positivo. Tente novamente.");
                    continue;
                }
                return id;
            } catch (InputMismatchException e) {
                System.out.println("ID inválido. Digite um número inteiro.");
                scanner.nextLine();
            }
        }
    }

    public static void showInsertResult(boolean ok, Produto produto) {
        if (ok) {
            System.out.println("Produto inserido com sucesso: " + produto.nome());
        } else {
            System.out.println("Erro ao inserir produto.");
        }
    }

    public static void showDeleteResult(boolean ok, int id) {
        if (ok) {
            System.out.println("Produto deletado com sucesso!");
        } else {
            System.out.println("Nenhum produto encontrado com o ID: " + id);
        }
    }

    public static void showProductList(List<ProdutoDetalhe> produtos) {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto encontrado.");
            return;
        }
        for (ProdutoDetalhe p : produtos) {
            System.out.println("ID: " + p.id() +
                ", Produto: " + p.nome() +
                ", Descrição: " + p.descricao() +
                ", Preço: " + p.preco() +
                ", Estoque: " + p.estoque());
        }
    }

    public static ProdutoDetalhe promptProdutoAtualizacao(Scanner scanner, int id) {
        String nome;
        while (true) {
            System.out.print("Digite o novo nome do produto: ");
            nome = scanner.nextLine().trim();
            if (!nome.isEmpty()) break;
            System.out.println("O nome não pode ser vazio. Tente novamente.");
        }

        System.out.print("Digite a nova descrição do produto: ");
        String descricao = scanner.nextLine();

        double preco = 0.0;
        while (true) {
            System.out.print("Digite o novo preço do produto (ex.: 10.50): ");
            try {
                scanner.useLocale(Locale.US);
                preco = scanner.nextDouble();
                scanner.nextLine();
                if (preco < 0) {
                    System.out.println("O preço não pode ser negativo.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Valor inválido. Tente novamente.");
                scanner.nextLine();
            }
        }

        int estoque = 0;
        while (true) {
            System.out.print("Digite o novo estoque: ");
            try {
                estoque = scanner.nextInt();
                scanner.nextLine();
                if (estoque < 0) {
                    System.out.println("O estoque não pode ser negativo.");
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Valor inválido. Tente novamente.");
                scanner.nextLine();
            }
        }

        return new ProdutoDetalhe(id, nome, descricao, preco, estoque);
    }

    public static void showUpdateResult(boolean ok, ProdutoDetalhe produto) {
        if (ok) {
            System.out.println("✓ Produto atualizado com sucesso!");
        } else {
            System.out.println("✗ Erro ao atualizar. Nenhum produto encontrado com o ID: " + produto.id());
        }
    }

    public static void showProdutoAtual(ProdutoDetalhe produto) {
        System.out.println("\n--- Produto Atual ---");
        System.out.println("ID: " + produto.id());
        System.out.println("Nome: " + produto.nome());
        System.out.println("Descrição: " + produto.descricao());
        System.out.println("Preço: " + produto.preco());
        System.out.println("Estoque: " + produto.estoque());
        System.out.println("--------------------\n");
    }

    public static void showIdNaoEncontrado(int id) {
        System.out.println("✗ Nenhum produto encontrado com o ID: " + id);
        System.out.println("Use a opção 'Listar produtos' para ver os IDs disponíveis.\n");
    }
}
