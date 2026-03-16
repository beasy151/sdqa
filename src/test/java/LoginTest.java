import org.apache.log4j.Logger;
import org.testng.annotations.*;
import page.LoginPage;
import utils.TestEngine;

public class LoginTest extends TestEngine {
    Logger logger = Logger.getLogger(LoginTest.class);

    @Test
    public void successLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.attemptToLogin("sdasb","sdasb");

    }
}
