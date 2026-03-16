import factory.DepositFactory;
import helpers.directory.common.MenuItem;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import page.DepositPage;
import page.LoginPage;
import utils.TestEngine;

@Epic("Вкладка \"Депозиты\" (UI)")
public class DepositTest extends TestEngine {
    private DepositPage depositPage;

    @BeforeMethod
    public void goToDeposit() {
        depositPage = new DepositPage(driver);
        depositPage.goToMenuItem(MenuItem.DEPOSIT);
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    public void createDeposit() {
        depositPage.createDeposit(DepositFactory.FULL);
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    public void createDepositOnlyTerms() {
        depositPage.createDeposit(DepositFactory.ONLY_TERMS);
    }


}
