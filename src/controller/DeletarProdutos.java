package controller;

import dao.ProdutoDAO;

public class DeletarProdutos {
    
    public static boolean deletarProduto(int idProduto) {
        ProdutoDAO dao = new ProdutoDAO();
        return dao.deletar(idProduto);
    }
}
