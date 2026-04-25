package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OpenAccountPage {

    WebDriver driver;
    WebDriverWait wait;

    By openAccountLink = By.linkText("Open New Account");
    By accountType = By.id("type");
    By fromAccount = By.id("fromAccountId");
    By openAccountButton = By.cssSelector("input[value='Open New Account']");
    By rightPanel = By.id("rightPanel");

    public OpenAccountPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String openNewAccount() {

        wait.until(ExpectedConditions.elementToBeClickable(openAccountLink)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(accountType));

        Select typeSelect = new Select(driver.findElement(accountType));
        typeSelect.selectByVisibleText("SAVINGS");

        wait.until(driver -> {
            Select fromSelect = new Select(driver.findElement(fromAccount));
            return fromSelect.getOptions().size() > 0;
        });

        wait.until(ExpectedConditions.elementToBeClickable(openAccountButton)).click();

        return wait.until(ExpectedConditions.visibilityOfElementLocated(rightPanel)).getText();
    }
}