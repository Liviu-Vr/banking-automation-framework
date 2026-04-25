package tests_ui;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountOverviewPage;
import pages.RegisterPage;
import utils.ConfigReader;

@Epic("Banking Application")
@Feature("Account Overview")
public class AccountOverviewTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verifica afisarea conturilor si a soldului dupa crearea unui utilizator nou")
    public void verifyAccountOverviewAndBalance() {

        String username = "user" + System.currentTimeMillis();
        String password = ConfigReader.get("default.password");

        Allure.step("Creare utilizator nou");

        RegisterPage registerPage = new RegisterPage(driver, wait);
        String registerMessage = registerPage.registerNewUser(username, password);

        System.out.println("Mesaj register: " + registerMessage);

        Assert.assertTrue(
                registerMessage.contains("Welcome") ||
                        registerMessage.contains("Your account was created successfully"),
                "Userul nu a fost creat corect!"
        );

        Allure.step("Deschidere pagina Accounts Overview");

        AccountOverviewPage accountOverviewPage = new AccountOverviewPage(driver, wait);
        accountOverviewPage.openAccountsOverview();

        String overviewText = accountOverviewPage.getOverviewText();

        System.out.println("Account overview text: " + overviewText);

        Allure.step("Verificare existenta informatiilor despre conturi si sold");

        Assert.assertTrue(
                overviewText.contains("Accounts Overview") ||
                        overviewText.contains("Balance") ||
                        overviewText.contains("Available Amount") ||
                        accountOverviewPage.isAccountTableDisplayed(),
                "Pagina de conturi nu a afisat informatii despre sold!"
        );

        System.out.println("Account Overview verificat cu succes");
    }
}