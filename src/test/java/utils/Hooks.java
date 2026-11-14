package utils;

import io.cucumber.java.Before;
import login.LoginPage;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class Hooks {

    @Before
    public void beforeScenario() {
        WebDriver driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        driver.get("https://estoquelab.netlify.app/");

        LoginPage loginPage = new LoginPage();
        loginPage.informarCredenciais("admin", "123456");
        loginPage.solicitarEntrada();
        Assert.assertTrue(
                "A área de produtos não foi exibida após o login.",
                loginPage.areaDeProdutosVisivel()
        );
    }
}
