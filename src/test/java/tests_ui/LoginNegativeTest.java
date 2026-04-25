package tests_ui;

import base.BaseTest;
import io.qameta.allure.*;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

@Epic("Banking Application")
@Feature("Authentication")
public class LoginNegativeTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Description("Verifica raspunsul aplicatiei la autentificarea cu date invalide")
    public void invalidLogin() {

        Allure.step("Introducere credentiale invalide");

        LoginPage loginPage = new LoginPage(driver, wait);
        loginPage.login(
                ConfigReader.get("invalid.username"),
                ConfigReader.get("invalid.password")
        );

        Allure.step("Verificare mesaj de eroare");

        String errorMessage = wait.until(driver ->
                driver.findElement(By.id("rightPanel")).getText()
        );

        System.out.println("Mesaj login invalid: " + errorMessage);

        Assert.assertTrue(
                errorMessage.contains("Error") ||
                        errorMessage.contains("could not be verified") ||
                        errorMessage.contains("invalid"),
                "Aplicatia nu a afisat un mesaj valid pentru login invalid!"
        );

        System.out.println("Login negativ verificat cu succes");
    }
}