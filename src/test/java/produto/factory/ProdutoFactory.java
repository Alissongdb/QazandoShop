package produto.factory;

import org.junit.Assert;
import produto.ProdutoPage;

public class ProdutoFactory {

    public String criarProdutoParaMovimentacao() {
        String nome = "Produto para movimentacao";
        String sku = "MOV-001";
        criarProduto(nome, sku, "Livros", "19,90", "25");
        return nome;
    }

    public void criarProduto(String nome, String sku, String categoria, String preco, String estoque) {
        ProdutoPage produtoPage = new ProdutoPage();
        produtoPage.acessarFormularioDeNovoProduto();
        produtoPage.informarDadosGerais(nome, sku, categoria);
        produtoPage.informarEstoqueEPreco(preco, estoque);
        produtoPage.salvar();

        Assert.assertTrue(
                "O produto " + nome + " não foi cadastrado.",
                produtoPage.produtoCadastrado(nome)
        );
    }
}
