package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountOverviewPage {

    WebDriver driver;
    WebDriverWait wait;

    By accountsOverviewLink = By.linkText("Accounts Overview");
    By rightPanel = By.id("rightPanel");
    By accountTable = By.id("accountTable");

    public AccountOverviewPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openAccountsOverview() {
        wait.until(ExpectedConditions.elementToBeClickable(accountsOverviewLink)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(rightPanel));
    }

    public String getOverviewText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rightPanel)).getText();
    }

    public boolean isAccountTableDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(accountTable)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}