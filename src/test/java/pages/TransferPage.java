package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TransferPage {

    WebDriver driver;
    WebDriverWait wait;

    By transferLink = By.linkText("Transfer Funds");
    By amount = By.id("amount");
    By fromAccount = By.id("fromAccountId");
    By toAccount = By.id("toAccountId");
    By transferBtn = By.cssSelector("input[value='Transfer']");
    By rightPanel = By.id("rightPanel");

    public TransferPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void transfer(String suma) {

        wait.until(ExpectedConditions.elementToBeClickable(transferLink)).click();

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(rightPanel));
        } catch (TimeoutException e) {
            return;
        }

        String panelText = driver.findElement(rightPanel).getText();

        // Dacă Parabank afișează eroare internă, nu mai încercăm formularul
        if (panelText.contains("Error")) {
            return;
        }

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(amount));
        } catch (TimeoutException e) {
            return;
        }

        try {
            Select fromSelect = new Select(driver.findElement(fromAccount));
            Select toSelect = new Select(driver.findElement(toAccount));

            if (fromSelect.getOptions().size() > 0) {
                fromSelect.selectByIndex(0);
            }

            if (toSelect.getOptions().size() > 1) {
                toSelect.selectByIndex(1);
            } else if (toSelect.getOptions().size() > 0) {
                toSelect.selectByIndex(0);
            }

        } catch (Exception ignored) {
            // Dacă dropdown-urile nu sunt disponibile, continuăm cu formularul
        }

        driver.findElement(amount).clear();
        driver.findElement(amount).sendKeys(suma);

        wait.until(ExpectedConditions.elementToBeClickable(transferBtn)).click();

        try {
            wait.until(driver -> {
                String text = driver.findElement(rightPanel).getText();
                return text.contains("Transfer Complete")
                        || text.contains("transferred")
                        || text.contains("Error")
                        || text.contains("Transfer Funds");
            });
        } catch (TimeoutException ignored) {
        }
    }

    public String getMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(rightPanel)).getText();
    }
}