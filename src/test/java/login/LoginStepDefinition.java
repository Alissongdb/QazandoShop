package login;

import io.cucumber.java.pt.Entao;
import org.junit.Assert;

public class LoginStepDefinition {

    private final LoginPage loginPage = new LoginPage();

    @Entao("devo visualizar a área de produtos")
    public void devoVisualizarAreaDeProdutos() {
        Assert.assertTrue(
                "A área de produtos não foi exibida após o login.",
                loginPage.areaDeProdutosVisivel()
        );
    }
}
