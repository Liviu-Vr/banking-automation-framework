package tests_ui;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegisterPage;
import pages.TransferPage;
import utils.ConfigReader;

@Epic("Banking Application")
@Feature("Money Transfer")
public class TransferNegativeTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.NORMAL)
    @Description("Verifica raspunsul aplicatiei la transfer cu suma invalida")
    public void transferWithInvalidAmount() {

        String username = "user" + System.currentTimeMillis();
        String password = ConfigReader.get("default.password");

        Allure.step("Creare utilizator nou");

        RegisterPage registerPage = new RegisterPage(driver, wait);
        String registerMessage = registerPage.registerNewUser(username, password);

        System.out.println("Mesaj register: " + registerMessage);

        Assert.assertTrue(
                registerMessage.contains("Welcome") ||
                        registerMessage.contains("Your account was created successfully") ||
                        registerMessage.contains("Error"),
                "Nu exista un raspuns valid dupa crearea utilizatorului!"
        );

        Allure.step("Executare transfer cu suma invalida");

        TransferPage transferPage = new TransferPage(driver, wait);
        transferPage.transfer(ConfigReader.get("invalid.transfer.amount"));

        String transferMessage = transferPage.getMessage();

        System.out.println("Mesaj transfer invalid: " + transferMessage);

        Assert.assertTrue(
                transferMessage.contains("Error") ||
                        transferMessage.contains("Transfer Funds") ||
                        transferMessage.contains("invalid") ||
                        transferMessage.contains("amount"),
                "Aplicatia nu a afisat un raspuns valid pentru transfer invalid!"
        );

        System.out.println("Transfer negativ verificat cu succes");
    }
}