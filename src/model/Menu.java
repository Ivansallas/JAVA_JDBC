package model;

import java.util.Scanner;

import controller.InserirProdutos;
import controller.ListarProdutos;
import controller.DeletarProdutos;
import controller.AtualizarProdutos;
import view.ProductView;
import view.MenuView;

public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            opcao = MenuView.showMainMenuAndGetOption(scanner);

            switch (opcao) {
                case 1:
                    MenuView.showListHeader();
                    var lista = ListarProdutos.listarProdutos();
                    ProductView.showProductList(lista);
                    break;
                case 2:
                    MenuView.showInsertHeader();
                    Produto novo = ProductView.promptProduto(scanner);
                    boolean inserido = InserirProdutos.inserirProduto(novo);
                    ProductView.showInsertResult(inserido, novo);
                    break;
                case 3:
                    MenuView.showDeleteHeader();
                    int id = ProductView.promptId(scanner);
                    boolean deletado = DeletarProdutos.deletarProduto(id);
                    ProductView.showDeleteResult(deletado, id);
                    break;
                case 4:
                    MenuView.showUpdateHeader();
                    int idAtualizar = ProductView.promptId(scanner);
                    ProdutoDetalhe produtoExistente = AtualizarProdutos.buscarProdutoPorId(idAtualizar);
                    if (produtoExistente != null) {
                        ProductView.showProdutoAtual(produtoExistente);
                        var atualizado = ProductView.promptProdutoAtualizacao(scanner, idAtualizar);
                        boolean ok = AtualizarProdutos.atualizarProduto(atualizado);
                        ProductView.showUpdateResult(ok, atualizado);
                    } else {
                        ProductView.showIdNaoEncontrado(idAtualizar);
                    }
                    break;
                case 5:
                    MenuView.showExitMessage();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
            System.out.println();
        } while (opcao != 5);

        scanner.close();
    }
}
