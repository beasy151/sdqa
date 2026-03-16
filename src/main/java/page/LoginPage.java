package page;

import helpers.Locators;
import helpers.directory.common.MenuItem;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import page.common.BasePage;

public class LoginPage extends BasePage {
    public WebDriver driver;
    Logger logger = Logger.getLogger(LoginPage.class);


    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }


    @Step("")
    public void attemptToLogin(String login, String password) {
        insert("LoginPage.login",login);
        insert("LoginPage.password",password);
        click("LoginPage.button");
        logger.info("Залогинились под пользователем: " + login);
    }
}
