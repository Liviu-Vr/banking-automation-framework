package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {

    WebDriver driver;
    WebDriverWait wait;

    By registerLink = By.linkText("Register");

    By firstName = By.id("customer.firstName");
    By lastName = By.id("customer.lastName");
    By address = By.id("customer.address.street");
    By city = By.id("customer.address.city");
    By state = By.id("customer.address.state");
    By zipCode = By.id("customer.address.zipCode");
    By phone = By.id("customer.phoneNumber");
    By ssn = By.id("customer.ssn");

    By username = By.id("customer.username");
    By password = By.id("customer.password");
    By confirmPassword = By.id("repeatedPassword");

    By registerButton = By.cssSelector("input[value='Register']");
    By rightPanel = By.id("rightPanel");

    public RegisterPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public String registerNewUser(String user, String pass) {

        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys("Test");
        driver.findElement(lastName).sendKeys("User");
        driver.findElement(address).sendKeys("Test Street 1");
        driver.findElement(city).sendKeys("Chisinau");
        driver.findElement(state).sendKeys("MD");
        driver.findElement(zipCode).sendKeys("2000");
        driver.findElement(phone).sendKeys("060000000");
        driver.findElement(ssn).sendKeys("123456789");

        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(pass);

        driver.findElement(registerButton).click();

        return wait.until(ExpectedConditions.visibilityOfElementLocated(rightPanel)).getText();
    }
}