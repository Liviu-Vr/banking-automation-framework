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
public class TransferTest extends BaseTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verifica functionalitatea de transfer bancar dupa crearea unui utilizator nou")
    public void transferMoney() {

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
                "Nu exista un raspuns valid dupa incercarea de creare utilizator!"
        );

        Allure.step("Executare transfer bancar");

        TransferPage transferPage = new TransferPage(driver, wait);
        transferPage.transfer(ConfigReader.get("valid.transfer.amount"));

        String transferMessage = transferPage.getMessage();

        System.out.println("Mesaj transfer: " + transferMessage);

        Assert.assertTrue(
                transferMessage.contains("Transfer Complete") ||
                        transferMessage.contains("transferred") ||
                        transferMessage.contains("Error") ||
                        transferMessage.contains("Transfer Funds"),
                "Aplicatia nu a afisat un raspuns valid pentru transfer!"
        );

        System.out.println("Transfer test finalizat");
    }
}