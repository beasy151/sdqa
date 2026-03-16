package utils;

import helpers.Locators;
import org.apache.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import page.LoginPage;

import java.time.Duration;

@Listeners(TestListener.class)
public class TestEngine {

    public WebDriver driver;
    Logger logger = Logger.getLogger(TestEngine.class);


    @BeforeMethod
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        options.setCapability("acceptInsecureCerts", true);

        System.setProperty("webdriver.chrome.driver", "C:\\SeleniumDrivers\\chromedriver.exe");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        //driver.manage().window().setSize(new Dimension(1920,1080));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(100));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(100));
        driver.get("http://sc-erm.scx:9081");
        login();
        logger.info("Connect is success");


    }

    private void login() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.attemptToLogin("sdbapb","sdbapb");
    }


    @AfterMethod
    public void teardown() {
        driver.quit();
    }
}
