package controller;

import dao.ProdutoDAO;
import model.ProdutoDetalhe;

public class AtualizarProdutos {

    public static boolean atualizarProduto(ProdutoDetalhe produto) {
        ProdutoDAO dao = new ProdutoDAO();
        return dao.atualizar(produto);
    }

    public static ProdutoDetalhe buscarProdutoPorId(int id) {
        ProdutoDAO dao = new ProdutoDAO();
        return dao.buscarPorId(id);
    }
}
