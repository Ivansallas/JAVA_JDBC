package controller;

import dao.ProdutoDAO;
import model.Produto;

public class InserirProdutos {

    public static boolean inserirProduto(Produto produto) {
        ProdutoDAO dao = new ProdutoDAO();
        return dao.inserir(produto);
    }
}
