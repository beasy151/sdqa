import builder.AtmVO;
import factory.AtmFactory;
import helpers.Locators;
import helpers.directory.common.MenuItem;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import page.AtmPage;
import page.LoginPage;
import utils.TestEngine;

@Epic("Вкладка \"ATM\" (UI)")
public class AtmTest extends TestEngine {
    private AtmPage atmPage;

    @BeforeMethod
    public void goToAtm() {
        atmPage = new AtmPage(driver);
        atmPage.goToMenuItem(MenuItem.ATM);
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    @Description("Создание АТМ со всеми атрибутами")
    public void createAtm() {
        atmPage.createAtm(AtmFactory.FULL);
        Assert.assertTrue(atmPage.isDisplayed(Locators.getLocator("Filter.firstRow")));
        atmPage.deleteLast();
    }

    /*

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    @Description("Создание АТМ только с обязательными атрибутами")
    public void createAtmOnlyRequired() {
        atmPage.createAtm(AtmFactory.ONLY_REQUIRED);
        Assert.assertTrue(atmPage.isDisplayed(Locators.getLocator("Filter.firstRow")));
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    @Description("Создание АТМ только с локацией")
    public void createAtmOnlyLocation() {
        atmPage.createAtm(AtmFactory.ONLY_LOCATION);
        Assert.assertTrue(atmPage.isDisplayed(Locators.getLocator("Filter.firstRow")));
    }


     */
}
