package movimentacoes;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/movimentacoes",
        glue = {
                "movimentacoes",
                "produto",
                "utils"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-movimentacoes-report.html"
        },
        monochrome = true
)
public class MovimentacoesRunCucumber {
}
