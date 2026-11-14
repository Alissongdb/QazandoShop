package login;

import base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    public boolean paginaInicialVisivel() {
        return expectVisible(By.name("inpUsuarioLogin")).isDisplayed();
    }

    public void informarCredenciais(String usuario, String senha) {
        expectVisible(By.name("inpUsuarioLogin")).sendKeys(usuario);
        expectVisible(By.name("inpSenhaLogin")).sendKeys(senha);
    }

    public void solicitarEntrada() {
        clickElement(By.name("btnEntrar"));
    }

    public boolean areaDeProdutosVisivel() {
        String conteudo = expectVisible(By.name("conteudoPrincipal")).getText();
        return conteudo.contains("Produtos");
    }
}
