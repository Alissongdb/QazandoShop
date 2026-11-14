package produto;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

public class ProdutoPage extends BasePage {

    private final By linkNovoProduto = By.name("lnkNovoProduto");
    private final By nomeProduto = By.name("inpNomeProduto");
    private final By skuProduto = By.name("inpSkuProduto");
    private final By categoriaProduto = By.name("selCategoriaProduto");
    private final By abaEstoquePreco = By.name("abaEstoquePrecoProduto");
    private final By precoProduto = By.name("inpPrecoProduto");
    private final By estoqueProduto = By.name("inpEstoqueProduto");
    private final By botaoSalvar = By.name("btnSalvarProduto");
    private final By nomeProdutoNaLista = By.name("tdProdutoNome_1");

    public void acessarFormularioDeNovoProduto() {
        clickElement(linkNovoProduto);
        expectVisible(nomeProduto);
    }

    public void informarDadosGerais(String nome, String sku, String categoria) {
        expectVisible(nomeProduto).sendKeys(nome);
        expectVisible(skuProduto).sendKeys(sku);
        new Select(expectVisible(categoriaProduto)).selectByVisibleText(categoria);
    }

    public void informarEstoqueEPreco(String preco, String estoque) {
        clickElement(abaEstoquePreco);
        expectVisible(precoProduto).sendKeys(preco);
        expectVisible(estoqueProduto).sendKeys(estoque);
    }

    public void salvar() {
        clickElement(botaoSalvar);
    }

    public boolean produtoCadastrado(String nome) {
        return expectVisible(nomeProdutoNaLista).getText().equals(nome);
    }
}
