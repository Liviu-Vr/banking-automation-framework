package tests_ui;

import base.BaseTest;
import io.qameta.allure.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.RegisterPage;
import utils.ConfigReader;

@Epic("Banking Application")
@Feature("Authentication")
public class LoginTest extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(LoginTest.class);

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verifica autentificarea implicita dupa crearea unui cont nou")
    public void validLoginAfterRegister() {

        logger.info("Pornire test: validLoginAfterRegister");

        String username = "user" + System.currentTimeMillis();
        String password = ConfigReader.get("default.password");

        logger.info("Utilizator generat pentru test: {}", username);

        RegisterPage registerPage = new RegisterPage(driver, wait);

        String registerMessage = registerPage.registerNewUser(username, password);

        logger.info("Mesaj primit dupa register: {}", registerMessage);

        Assert.assertTrue(
                registerMessage.contains("Welcome") ||
                        registerMessage.contains("Your account was created successfully"),
                "Userul nu a fost creat si autentificat corect!"
        );

        logger.info("Test finalizat cu succes: validLoginAfterRegister");
    }
}