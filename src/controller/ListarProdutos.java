package controller;

import java.util.List;

import dao.ProdutoDAO;
import model.ProdutoDetalhe;

public class ListarProdutos {
    
    public static List<ProdutoDetalhe> listarProdutos() {
        ProdutoDAO dao = new ProdutoDAO();
        return dao.listarTodos();
    }
}
