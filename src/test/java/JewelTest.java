import builder.JewelVO.CoinVO;
import builder.JewelVO;
import factory.JewelFactory;
import helpers.DataBase;
import helpers.Locators;
import helpers.directory.common.DropdownButton;
import helpers.directory.common.MenuItem;
import helpers.directory.common.Msg;
import helpers.directory.common.Status;
import helpers.directory.jewel.JewelMaterial;
import helpers.directory.jewel.JewelType;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;
import page.JewelPage;
import page.LoginPage;
import page.common.BasePage;
import page.common.Popups;
import utils.TestEngine;

@Epic("Вкладка \"Драгоценности\" (UI)")
public class JewelTest extends TestEngine {
    Logger logger = Logger.getLogger(JewelTest.class);
    private JewelPage jewelPage;

    @BeforeMethod
    public void goToJewel() {
        jewelPage = new JewelPage(driver);
        jewelPage.goToMenuItem(MenuItem.JEWEL);
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание монеты")
    public void createCoin() {
        JewelVO jewel = JewelVO.builder().serviceJewel(JewelFactory.SERVICE_COIN).coin(JewelFactory.COIN).build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.firstRowName(), jewel.serviceJewel().name());
        DataBase.delete(Integer.parseInt(jewelPage.getText(Locators.getLocator("Filter.firstRowID"))));
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание металла")
    public void createMetal() {
        JewelVO jewel = JewelVO.builder().serviceJewel(JewelFactory.SERVICE_METAL).metal(JewelFactory.METAL).build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.firstRowName(), jewel.serviceJewel().name());
        DataBase.delete(Integer.parseInt(jewelPage.getText(Locators.getLocator("Filter.firstRowID"))));
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание камней")
    public void createStone() {
        JewelVO jewel = JewelVO.builder().serviceJewel(JewelFactory.SERVICE_STONE).stone(JewelFactory.STONE).build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.firstRowName(), jewel.serviceJewel().name());
        DataBase.delete(Integer.parseInt(jewelPage.getText(Locators.getLocator("Filter.firstRowID"))));
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание металлического счета")
    public void createMetalAccount() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL_ACCOUNT)
                .metalAccount(JewelFactory.METAL_ACCOUNT)
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.firstRowName(), jewel.serviceJewel().name());
        DataBase.delete(Integer.parseInt(jewelPage.getText(Locators.getLocator("Filter.firstRowID"))));
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalAccountWithoutInteal() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL_ACCOUNT)
                .metalAccount(JewelFactory.METAL_ACCOUNT.weightInteal(null))
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalAccountWithoutSubsequent() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL_ACCOUNT)
                .metalAccount(JewelFactory.METAL_ACCOUNT.weightSubsequent(null))
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalAccountWithoutPurchasePrice() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL_ACCOUNT)
                .metalAccount(JewelFactory.METAL_ACCOUNT.purchasePrice(null))
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalAccountWithoutSellingPrice() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL_ACCOUNT)
                .metalAccount(JewelFactory.METAL_ACCOUNT.sellingPrice(null))
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalAccountWithoutCurrency() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL_ACCOUNT)
                .metalAccount(JewelFactory.METAL_ACCOUNT.currency(null))
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalAccountMinMoreMax() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL_ACCOUNT)
                .metalAccount(JewelFactory.METAL_ACCOUNT.sellingPrice(344.8))
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по ID")
    @Description("Фильтр по ID")
    public void selectJewelByID() {
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Filter.firstRowID")), "76127");
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по ID внешней системы")
    @Description("Фильтр по ID внешней системы")
    public void selectJewelByExternalID() {

        //jewelPage.setFilterByExternalId("STONES_5990990000");
        Assert.assertEquals(Integer.valueOf(jewelPage.getText(Locators.getLocator("Filter.firstRowID"))), "STONES_5990990000");
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по типу")
    @Description("Фильтр по типу")
    public void selectJewelByType() {

        //jewelPage.setFilterByJewelType(JewelType.COIN);
        Assert.assertEquals(jewelPage.filterCount(), DataBase.countJewels(JewelType.COIN,null,null));
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по статусу")
    @Description("Фильтр по статусу")
    public void selectJewelByStatus() {

        //jewelPage.setFilterByStatus(Status.INACTICE);
        Assert.assertEquals(jewelPage.filterCount(), DataBase.countJewels(null,Status.INACTICE,null));
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по наименованию")
    @Description("Фильтр по наименованию")
    public void selectJewelByName() {
        //jewelPage.setFilterByName(JewelFactory.COIN.name());

        Assert.assertEquals(jewelPage.filterCount(), DataBase.countJewels(null,null,JewelFactory.COIN.name()));
    }

    @Test
    public void goToViewPageByNameLink() {

        String expectedID = jewelPage.getText(Locators.getLocator("Filter.firstRowID"));
        jewelPage.click("Filter.firstRowName");
        //Assert.assertEquals(driver.findElement(jewelViewPage.getId()).getText(),expectedID);
    }

    @Test
    public void goToViewPageByDropdownList() {

        String expectedID = jewelPage.getText(Locators.getLocator("Filter.firstRowID"));
        jewelPage.selectDropDownButton(DropdownButton.SHOW);
        //Assert.assertEquals(jewelViewPage.getIdNumber(),expectedID);
    }

    @Test
    public void attemptToDelete() {

        jewelPage.selectDropDownButton(DropdownButton.DELETE);
        Assert.assertTrue(driver.findElement(Locators.getLocator("ConfirmPopup.delete")).isDisplayed());
    }

    @Test
    public void cancelDeleting(){

        String firstId = jewelPage.getText(Locators.getLocator("Filter.firstRowID"));
        jewelPage.selectDropDownButton(DropdownButton.DELETE);
        new Popups(driver).clickCancelConfirm();
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Filter.firstRowID")),firstId);

    }

    @Test
    public void deletingService() {

        int firstID = Integer.parseInt(jewelPage.getText(Locators.getLocator("Filter.firstRowID")));
        jewelPage.selectDropDownButton(DropdownButton.DELETE);
        new Popups(driver).clickConfirmConfirm();
        Assert.assertEquals(DataBase.getRowCountForId(firstID),0);
    }

    @Test
    public void resetFilterByText() {

        int before = jewelPage.filterCount();
        //jewelPage.setFilterByJewelType(JewelType.COIN);
        jewelPage.click("Filter.resetFilterByText");
        Assert.assertEquals(jewelPage.filterCount(),before);
    }

    @Test
    public void resetFilterByTag() {

        int before = jewelPage.filterCount();
        //jewelPage.setFilterByJewelType(JewelType.COIN);
        jewelPage.click("Filter.resetFilterByTag");
        Assert.assertEquals(jewelPage.filterCount(),before);
    }

    @Test
    public void useMultiFiltres() {

        //jewelPage.setFilterByJewelType(JewelType.COIN);
        //jewelPage.setFilterByStatus(Status.INACTICE);
        Assert.assertEquals(jewelPage.filterCount(), DataBase.countJewels(JewelType.COIN,Status.INACTICE,null));

    }

    @Test
    public void closeViewPage() {

        jewelPage.selectDropDownButton(DropdownButton.SHOW);
        //jewelViewPage.pressCloseButton();
        Assert.assertTrue(jewelPage.isDisplayed(Locators.getLocator("Filter.firstRow")));
    }



    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание камня")
    public void createStoneOnlyRequiredParams() {
        JewelVO jewel = JewelVO.builder().serviceJewel(JewelFactory.SERVICE_STONE).stone(JewelFactory.ONLY_REQUIRED_STONE).build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.firstRowName(), jewel.serviceJewel().name());
        DataBase.delete(Integer.parseInt(jewelPage.getText(Locators.getLocator("Filter.firstRowID"))));
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createStoneWithIncorrectMaterial() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_STONE)
                .stone(JewelVO.StoneVO.builder().material(JewelMaterial.SILVER).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createStoneWithoutMaterial() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_STONE)
                .stone(JewelVO.StoneVO.builder().material(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createStoneWithoutSellingPrice() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_STONE)
                .stone(JewelVO.StoneVO.builder()
                        .sellingPrice(null)
                        .build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createStoneWithoutCurrency() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_STONE)
                .stone(JewelVO.StoneVO.builder().currency(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createStoneWithoutWeight() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_STONE)
                .stone(JewelVO.StoneVO.builder().weight(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalWithIncorrectMaterial() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL)
                .metal(JewelVO.MetalVO.builder().material(JewelMaterial.DIAMOND).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalWithoutMaterial() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL)
                .metal(JewelVO.MetalVO.builder().material(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalWithoutNominal() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL)
                .metal(JewelVO.MetalVO.builder().nominal(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalWithoutFineness() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL)
                .metal(JewelVO.MetalVO.builder().fineless(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalWithoutSellingPrice() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL)
                .metal(JewelVO.MetalVO.builder().sellingPrice(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalWithoutPurchasePrice() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL)
                .metal(JewelVO.MetalVO.builder().purchasePrice(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createMetalWithoutCurrency() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_METAL)
                .metal(JewelVO.MetalVO.builder().currency(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание монеты")
    public void createCoinOnlyRequiredParams() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_COIN)
                .coin(JewelFactory.ONLY_REQUIRED_COIN)
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.firstRowName(),jewel.serviceJewel().name());
        DataBase.delete(Integer.parseInt(jewelPage.getText(Locators.getLocator("Filter.firstRowID"))));
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createCoinWithoutName() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_COIN)
                .coin(CoinVO.builder().name(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createCoinWithoutSellingPrice() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_COIN)
                .coin(CoinVO.builder().sellingPrice(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createCoinWithoutCurrency() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_COIN)
                .coin(CoinVO.builder().currency(null).build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание монеты")
    public void createCoinWithCoinMaterial() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_COIN)
                .coin(JewelFactory.COIN_WITH_MATERIAL)
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.firstRowName(),jewel.serviceJewel().name());
        DataBase.delete(Integer.parseInt(jewelPage.getText(Locators.getLocator("Filter.firstRowID"))));
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createCoinWithCoinMaterialOutNameMaterial() {
        JewelVO jewel = JewelVO.builder()
                .serviceJewel(JewelFactory.SERVICE_COIN)
                .coin(CoinVO.builder()
                        .coinMaterial(CoinVO.CoinMaterialVO.builder()
                                .coinMaterialName(null)
                                .build())
                        .build())
                .build();

        jewelPage.createJewel(jewel);
        Assert.assertEquals(jewelPage.getText(Locators.getLocator("Message.text")),Msg.FILL.message());
    }

}

