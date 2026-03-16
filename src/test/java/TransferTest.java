import factory.TransferFactory;
import helpers.DataBase;
import helpers.Locators;
import helpers.directory.common.MenuItem;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import org.testng.log4testng.Logger;
import page.LoginPage;
import page.TransferPage;
import utils.TestEngine;

@Epic("Вкладка \"Переводы\" (UI)")
public class TransferTest extends TestEngine {
    Logger logger = Logger.getLogger(TransferTest.class);
    private TransferPage transferPage;

    @BeforeMethod
    public void goToTransfer() {
        transferPage = new TransferPage(driver);
        transferPage.goToMenuItem(MenuItem.TRANSFER);

    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    @Description("Создание перевода со всеми атрибутами")
    public void createTransfer() {
        transferPage.createTransfer(TransferFactory.FULL);

        Assert.assertEquals(transferPage.firstRowName(), TransferFactory.FULL.serviceTransfer().transferName());
        DataBase.delete(transferPage.getFirstId());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    @Description("Создание перевода только с обязательными атрибутами")
    public void createTransferOnlyRequired() {
        transferPage.createTransfer(TransferFactory.ONLY_REQUIRED);

        Assert.assertEquals(transferPage.firstRowName(), TransferFactory.FULL.serviceTransfer().transferName());
        DataBase.delete(transferPage.getFirstId());
    }

}
