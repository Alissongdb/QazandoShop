package login;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/login",
        glue = {
                "login",
                "utils"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-login-report.html"
        },
        monochrome = true
)
public class LoginRunCucumber {
}
