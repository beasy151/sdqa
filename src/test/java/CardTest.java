import builder.CardVO;
import factory.CardFactory;
import helpers.DataBase;
import helpers.Locators;
import helpers.directory.card.CardCategory;
import helpers.directory.card.PaymentCardSystem;
import helpers.directory.common.DropdownButton;
import helpers.directory.common.MenuItem;
import helpers.directory.common.Msg;
import helpers.directory.common.Status;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;
import page.CardPage;
import page.LoginPage;
import page.common.Popups;
import utils.TestEngine;

@Epic("Вкладка \"БПК\" (UI)")
public class CardTest extends TestEngine {
    Logger logger = Logger.getLogger(CardTest.class);
    private CardPage cardPage;

    @BeforeMethod
    public void goToCard() {
        cardPage = new CardPage(driver);
        cardPage.goToMenuItem(MenuItem.CARD);
    }

    @Test(dataProvider = "cardSuccess", dataProviderClass = CardFactory.class)
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    @Description("Тест создание БПК - {vo.cardServiceInfo().cardName()}")
    public void createCards(CardVO vo) {
        cardPage.createCard(vo);
        Assert.assertEquals(cardPage.firstRowName(),vo.cardServiceInfo().cardName());
        DataBase.delete(Integer.parseInt(cardPage.getText(Locators.getLocator("Filter.firstRowID"))));
    }

    @Test(dataProvider = "cardWithoutData", dataProviderClass = CardFactory.class)
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    @Description("Тест создание БПК - {vo.cardServiceInfo().cardName()}")
    public void createCardWithoutAttr(CardVO vo) {
        cardPage.createCard(vo);
        Assert.assertEquals(cardPage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по платёжной системе")
    @Description("Фильтр по платёжной системе")
    public void selectCardsByPaymentSystem() {
        //cardPage.setFilterByPaymentCardSystem(PaymentCardSystem.MONEYGRAM);

        Assert.assertEquals(cardPage.filterCount(), DataBase.countCards(PaymentCardSystem.MASTERCARD,null,null,null,null));
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по категории карты")
    @Description("Фильтр по категории карты")
    public void selectCardsByCardCategory() {
        //cardPage.setFilterByCardCategory(CardCategory.MASTERCARD_GOLD);

        Assert.assertEquals(cardPage.filterCount(), DataBase.countCards(null,CardCategory.MASTERCARD_GOLD,null,null,null));
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по статусу")
    @Description("Фильтр по статусу")
    public void selectCardsByStatus() {
        //cardPage.setFilterByStatus(Status.ACTIVE);

        Assert.assertEquals(cardPage.filterCount(), DataBase.countCards(null,null,null,Status.ACTIVE,null));
    }


    @Test
    @Feature("Фильтры")
    @Story("Фильтр по ID")
    @Description("Фильтр по ID")
    public void selectCardsByID() {

        //cardPage.setFilterById(74848);
        Assert.assertEquals(cardPage.getText(Locators.getLocator("Filter.firstRowID")), "81033");
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по ID внешней системы")
    @Description("Фильтр по ID внешней системы")
    public void selectCardsByExternalID() {

        //cardPage.setFilterByExternalId("7000953_7000593_643");
        Assert.assertEquals(Integer.valueOf(cardPage.getText(Locators.getLocator("Filter.firstRowID"))), 73932);
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по наименованию")
    @Description("Фильтр по наименованию")
    public void selectCardsByName() {

        //cardPage.setFilterByName("КартоFun");
        Assert.assertEquals(cardPage.getText(Locators.getLocator("Filter.firstRowID")),"73895");
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по валюте")
    @Description("Фильтр по валюте")
    public void selectCardsByCurrency() {

        //cardPage.setFilterByCurrency("AUD");
        Assert.assertEquals(cardPage.filterCount(), DataBase.countCards(null,null,"AUD",null,null));
    }

    @Test
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Переход на страницу просмотра кликом на наименование")
    public void goToViewPageByNameLink() {

        String expectedID = cardPage.getText(Locators.getLocator("Filter.firstRowID"));
        cardPage.click("Filter.firstRowName");
        //Assert.assertEquals(cardViewPage.getIdFieldText(),expectedID);
    }

    @Test
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Переход на страницу просмотра выпадающим списком")
    public void goToViewPageByDropdownList() {

        String expectedID = cardPage.getText(Locators.getLocator("Filter.firstRowID"));
        cardPage.selectDropDownButton(DropdownButton.SHOW);
        //Assert.assertEquals(cardViewPage.getIdFieldText(),expectedID);
    }

    @Test
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Переход на страницу редактирования")
    public void goToEditPage() {

        cardPage.selectDropDownButton(DropdownButton.EDIT);
        //Assert.assertTrue(driver.findElement(serviceCardPage.getCardName()).isDisplayed());
    }

    @Test
    @Feature("Общая работа функционала")
    @Story("Удаление")
    @Description("Проверяем появилось ли окно для удаления услуги")
    public void attemptToDelete() {

        cardPage.selectDropDownButton(DropdownButton.DELETE);
        Assert.assertTrue(driver.findElement(Locators.getLocator("ConfirmPopup.delete")).isDisplayed());
    }

    @Test
    @Feature("Общая работа функционала")
    @Story("Удаление")
    @Description("Отмена попытки удаления")
    public void cancelDeleting(){

        String firstId = cardPage.getText(Locators.getLocator("Filter.firstRowID"));
        cardPage.selectDropDownButton(DropdownButton.DELETE);
        new Popups(driver).clickCancelConfirm();
        Assert.assertEquals(cardPage.getText(Locators.getLocator("Filter.firstRowID")),firstId);

    }

    @Test
    @Feature("Общая работа функционала")
    @Story("Удаление")
    @Description("Удаление услуги")
    public void deletingService() {

        int firstID = Integer.valueOf(cardPage.getText(Locators.getLocator("Filter.firstRowID")));
        cardPage.selectDropDownButton(DropdownButton.DELETE);
        new Popups(driver).clickConfirmConfirm();
        Assert.assertEquals(DataBase.getRowCountForId(firstID),0);
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по валюте")
    @Description("Сброс фильтра нажатием на ссылку")
    public void resetFilterByText() {

        int before = cardPage.filterCount();
        //cardPage.setFilterByCardCategory(CardCategory.MASTERCARD_GOLD);
        cardPage.click("Filter.resetFilterByText");
        Assert.assertEquals(cardPage.filterCount(),before);
    }

    @Test
    @Feature("Фильтры")
    @Story("Сброс фильтра")
    @Description("Сброс фильтра нажатием кнопки")
    public void resetFilterByTag() {

        int before = cardPage.filterCount();
        //cardPage.setFilterByCardCategory(CardCategory.MASTERCARD_GOLD);
        cardPage.click("Filter.resetFilterByTag");
        Assert.assertEquals(cardPage.filterCount(),before);
    }

}
