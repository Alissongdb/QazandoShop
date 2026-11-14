package movimentacoes;

import base.BasePage;
import org.openqa.selenium.By;

public class Movimentacoes extends BasePage {

    private final By lnkMovimentacoes = By.name("lnkMovimentacoes");
    private final By titleMovimentacoes = By.name("tituloMovimentacoes");
    private final By selProdutoMovimentacao = By.name("selProdutoMovimentacao");
    private final By rdoMovimentacaoEntrada = By.id("rdoMovimentacaoEntrada");
    private final By rdoMovimentacaoSaida = By.id("rdoMovimentacaoSaida");
    private final By inpQuantidadeMovimentacao = By.name("inpQuantidadeMovimentacao");
    private final By selMotivoMovimentacao = By.name("selMotivoMovimentacao");
    private final By btnRegistrarMovimentacao = By.name("btnRegistrarMovimentacao");
    private final By cardTabelaMovimentacoes = By.name("cardTabelaMovimentacoes");

    public void acessarTelaMovimentacoes() {
        clickElement(lnkMovimentacoes);
        expectVisible(titleMovimentacoes);
    }

    public void selecionarProduto(String produto) {
        selectInComboBox(selProdutoMovimentacao, produto);
    }

    public void selecionarEntrada() {
        clickElement(rdoMovimentacaoEntrada);
    }

    public void selecionarSaida() {
        clickElement(rdoMovimentacaoSaida);
    }

    public void fillQuantidadeMovimentacao(int quantidade) {
        fillInput(inpQuantidadeMovimentacao, String.valueOf(quantidade));
    }

    public void selecionarMotivo(String motivo) {
        selectInComboBox(selMotivoMovimentacao, motivo);
    }

    public void clickBtnRegistrarMovimentacao() {
        clickButton(btnRegistrarMovimentacao);
    }

    public boolean gridContemProduto(String produto) {
        return expectedGridContain(cardTabelaMovimentacoes, produto);
    }

}
