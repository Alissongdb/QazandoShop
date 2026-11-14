package base;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;

public abstract class BasePage {

    protected final WebDriver driver;
    private final WebDriverWait wait;

    protected BasePage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void clickElement(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void clickButton(By locator) {
        this.clickElement(locator);
    }

    protected WebElement expectVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean expectedGridContain(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public String getToastText() {
        return expectVisible(By.cssSelector("#areaToasts > [role='status']:last-of-type span"))
                .getText();
    }

    protected void fillInput(By locator, String value) {
        expectVisible(locator).sendKeys(value);
    }

    protected void selectInComboBox(By locator, String text) {
        Select select = new Select(expectVisible(locator));
        String optionText = select.getOptions().stream()
                .map(WebElement::getText)
                .filter(option -> option.contains(text))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        "Nenhuma opção do combo contém o texto: " + text
                ));
        select.selectByVisibleText(optionText);
    }
}
