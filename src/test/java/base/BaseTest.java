package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.time.Duration;

public class BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        String browser = ConfigReader.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));

        logger.info("Initializare test. Browser configurat: {}, headless: {}", browser, headless);

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();

            if (headless) {
                options.addArguments("--headless=new");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--window-size=1920,1080");
            }

            driver = new ChromeDriver(options);
            logger.info("ChromeDriver initializat cu succes");

        } else {
            logger.error("Browser nesuportat: {}", browser);
            throw new RuntimeException("Browser nesuportat: " + browser);
        }

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getInt("implicit.wait"))
        );

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(ConfigReader.getInt("wait.timeout"))
        );

        String baseUrl = ConfigReader.get("base.url");
        driver.get(baseUrl);

        logger.info("Aplicatia a fost deschisa: {}", baseUrl);
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            logger.info("Inchidere browser");
            driver.quit();
        }
    }
}