package movimentacoes;

import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Entao;
import io.cucumber.java.pt.Quando;
import org.junit.Assert;
import produto.factory.ProdutoFactory;

public class MovimentacoesStepDefinition {

    private final ProdutoFactory produtoFactory = new ProdutoFactory();
    private final Movimentacoes movimentacoes = new Movimentacoes();
    private String produtoCriado;

    @Dado("que possuo um produto cadastrado")
    public void quePossuoUmProdutoCadastrado() {
        produtoCriado = produtoFactory.criarProdutoParaMovimentacao();
    }

    @Dado("que estou na tela de movimentacoes de estoque")
    public void que_estou_na_tela_de_movimentacoes_de_estoque() {

        movimentacoes.acessarTelaMovimentacoes();
    }

    @Dado("seleciono o produto")
    public void seleciono_o_produto() {
        movimentacoes.selecionarProduto(produtoCriado);
    }

    @Dado("seleciono o tipo da movimentacao saida")
    public void seleciono_o_tipo_da_movimentacao_saida() {
        movimentacoes.selecionarSaida();
    }

    @Dado("seleciono a quantidade do produto")
    public void seleciono_a_quantidade_do_produto() {

        movimentacoes.fillQuantidadeMovimentacao(10);
    }

    @Dado("seleciono o motivo da movimentacao")
    public void seleciono_o_motivo_da_movimentacao() {

        movimentacoes.selecionarMotivo("Ajuste");
    }

    @Quando("clico no botao registrar movimentacao")
    public void clico_no_botao_registrar_movimentacao() {

        movimentacoes.clickBtnRegistrarMovimentacao();
    }

    @Entao("deve exibir a mensagem {string}")
    public void deve_exibir_a_mensagem(String mensagemEsperada) {

        String mensagemRecebida = movimentacoes.getToastText();
        Assert.assertEquals(mensagemEsperada,mensagemRecebida);
    }

    @Entao("deve aparecer o registro da movimentacao na grid")
    public void deve_aparecer_o_registro_da_movimentacao_na_grid() {

        Assert.assertTrue(movimentacoes.gridContemProduto(produtoCriado));
    }
}
