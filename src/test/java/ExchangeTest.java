import builder.ExchangeVO;
import builder.FilterVO;
import factory.ExchangeFactory;
import helpers.*;
import helpers.directory.common.*;
import helpers.directory.currency.ExchangeDirection;
import helpers.directory.currency.ExchangeType;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import page.ExchangePage;
import page.common.Popups;
import utils.TestEngine;

@Epic("Вкладка \"Обмен валют\" (UI)")
public class ExchangeTest extends TestEngine {
    private ExchangePage exchangePage;

    @BeforeMethod
    public void goToCurrencyExchange() {
        exchangePage = new ExchangePage(driver);
        exchangePage.goToMenuItem(MenuItem.RATE);
    }


    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    @Description("Создание курса обмена со всеми атрибутами")
    public void createExchangeWithFullParams() {
        exchangePage.createExchange(ExchangeFactory.DEFAULT);
        Assert.assertEquals(exchangePage.firstRowName(), ExchangeFactory.DEFAULT.service().name());
        DataBase.delete(exchangePage.getFirstId());
    }


    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    @Description("Создание курса обмена только с обязательными полями")
    public void createExchangeOnlyRequired() {
        exchangePage.createExchange(ExchangeVO.builder()
                .service(ExchangeFactory.ONLY_REQUIRED_SERVICE)
                .build());

        Assert.assertEquals(exchangePage.firstRowName(), ExchangeFactory.ONLY_REQUIRED_SERVICE.name());
        DataBase.delete(Integer.parseInt(exchangePage.getText(Locators.getLocator("Filter.firstRowID"))));
    }



    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    @Description("Создание курса обмена без атрибута Тип")
    public void createExchangeWithoutType() {
        exchangePage.createExchange(ExchangeFactory.ONLY_REQUIRED.rate(ExchangeVO.ExchangeRateVO.builder()
                .type(null).build()));
        Assert.assertEquals(exchangePage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    @Description("Создание курса обмена без атрибута Направление")
    public void createExchangeWithoutDirection() {
        exchangePage.createExchange(ExchangeFactory.ONLY_REQUIRED.rate(ExchangeVO.ExchangeRateVO.builder()
                .direction(null).build()));
        Assert.assertEquals(exchangePage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    @Description("Создание курса обмена без атрибута Валюта из")
    public void createExchangeWithoutSourceCurrency() {
        exchangePage.createExchange(ExchangeFactory.ONLY_REQUIRED.rate(ExchangeVO.ExchangeRateVO.builder()
                .source(null).build()));
        Assert.assertEquals(exchangePage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    @Description("Создание курса обмена без атрибута TargetCurrency")
    public void createExchangeWithoutTargetCurrency() {
        exchangePage.createExchange(ExchangeFactory.ONLY_REQUIRED.rate(ExchangeVO.ExchangeRateVO.builder()
                .target(null).build()));
        Assert.assertEquals(exchangePage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    @Description("Создание курса обмена без атрибута Количество")
    public void createExchangeWithoutScale() {
        exchangePage.createExchange(ExchangeFactory.ONLY_REQUIRED.rate(ExchangeVO.ExchangeRateVO.builder()
                .scale(null).build()));
        Assert.assertEquals(exchangePage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    @Description("Создание курса обмена без атрибута Курс обмена")
    public void createExchangeWithoutRate() {
        exchangePage.createExchange(ExchangeFactory.ONLY_REQUIRED.rate(ExchangeVO.ExchangeRateVO.builder()
                .rate(null).build()));
        Assert.assertEquals(exchangePage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    @Description("Создание курса обмена со значением максимальная сумма меньше чем минимальная")
    public void createExchangeMinMoreThanMax() {
        exchangePage.createExchange(ExchangeFactory.ONLY_REQUIRED.rate(ExchangeVO.ExchangeRateVO.builder()
                .amountMin(3.5)
                .amountMax(2.1)
                .build()));
        Assert.assertEquals(exchangePage.getText(Locators.getLocator("Message.text")), Msg.MINMAX_EXCHANGE.message());
    }


    @Test
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Находясь на форме создания, нажали на кнопку - Закрыть ")
    public void pressCloseOnCreatingForm() {
        int firstIdBefore  = Integer.parseInt(exchangePage.getText(Locators.getLocator("Filter.firstRowID")));
        exchangePage.createService();
        exchangePage.cancel();
        Assert.assertEquals(Integer.parseInt(exchangePage.getText(Locators.getLocator("Filter.firstRowID"))),firstIdBefore);
    }

    @Test
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Переход на страницу просмотра через гиперссылку на наименовании")
    public void goToViewPageByNameLink() {
        exchangePage.filterId("",ExchangeFactory.EXCHANGE_81156.id());
        exchangePage.click("Filter.firstRowName");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(exchangePage.getText(Locators.getLocator("ViewPage.id")),ExchangeFactory.EXCHANGE_81156.id().toString());
        softAssert.assertEquals(exchangePage.getText(Locators.getLocator("ViewPage.name")), ExchangeFactory.EXCHANGE_81156.name().toUpperCase());
        softAssert.assertAll();
    }

    @Test
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Переход на страницу просмотра через выпадающий список")
    public void goToViewPageByDropDownList() {
        exchangePage.filterId("",ExchangeFactory.EXCHANGE_81156.id());
        exchangePage.selectDropDownButton(DropdownButton.SHOW);
        Assert.assertEquals(exchangePage.getText(Locators.getLocator("ViewPage.id")),ExchangeFactory.EXCHANGE_81156.id().toString());
    }


    @Test
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Переход на страницу редактирования через выпадающий список")
    public void goToEditPage() {
        exchangePage.filterId("",ExchangeFactory.EXCHANGE_81156.id());
        exchangePage.selectDropDownButton(DropdownButton.EDIT);
        Assert.assertTrue(driver.findElement(Locators.getLocator("ServiceExchangePage.exchangeName")).isDisplayed());
    }


    @Test
    @Feature("Общая работа функционала")
    @Story("Удаление")
    @Description("Попытка удалить услугу через выпадающий список")
    public void attemptToDelete() {
        exchangePage.filterId("",ExchangeFactory.EXCHANGE_81156.id());
        exchangePage.selectDropDownButton(DropdownButton.DELETE);
        Assert.assertTrue(driver.findElement(Locators.getLocator("ConfirmPopup.delete")).isDisplayed());
    }

    @Test(enabled = false)
    @Feature("Общая работа функционала")
    @Story("Удаление")
    @Description("Отменяем удаление")
    public void cancelDeleting() {
        int firstID = Integer.parseInt(exchangePage.getText(Locators.getLocator("Filter.firstRowID")));
        exchangePage.selectDropDownButton(DropdownButton.DELETE);
        new Popups(driver).clickConfirmConfirm();
        Assert.assertEquals(Integer.parseInt(exchangePage.getText(Locators.getLocator("Filter.firstRowID"))),firstID);
    }

    @Test(enabled = false)
    @Feature("Общая работа функционала")
    @Story("Удаление")
    @Description("Удаление услуги")
    public void DeletingService() {
        int firstID = Integer.parseInt(exchangePage.getText(Locators.getLocator("Filter.firstRowID")));
        exchangePage.selectDropDownButton(DropdownButton.DELETE);
        new Popups(driver).clickCancelConfirm();
        Assert.assertEquals(DataBase.getRowCountForId(firstID), 0);
    }

    @Test(enabled = false)
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Просмотр курсов валют")
    public void showCurrencyExchange() {
        Assert.assertEquals(Integer.parseInt(exchangePage.getText(Locators.getLocator("Filter.firstRowID"))), Integer.parseInt(DataBase.getServiceId()));
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по ID")
    @Description("Фильтр по ID")
    public void selectExchangesById() {
        exchangePage.filterId("Filter.id", FilterVO.builder().id(81122).build().id());
        Assert.assertEquals(Integer.parseInt(exchangePage.getText(Locators.getLocator("Filter.firstRowID"))), FilterVO.builder().id(81122).build().id());
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по сегменту")
    @Description("Фильтр по сегменту")
    public void selectExchangesBySegment() {
        exchangePage.filterSelect("Filter.segment", Segments.INDIVIDUAL);
        Assert.assertEquals(exchangePage.filterCount(), DataBase.countRates(null,null,null,null,null,Segments.INDIVIDUAL));
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по наименованию")
    @Description("Фильтр по наименованию")
    public void selectExchangeByName() {
        String name = "Currency Exchange #1";
        exchangePage.filterText("Filter.name",FilterVO.builder().name(name).build().name());
        Assert.assertEquals(exchangePage.filterCount(), DataBase.countRates(null,null,null,name,null,null));
    }


    @Test
    @Feature("Фильтры")
    @Story("Фильтр по направлению")
    @Description("Фильтр по направлению")
    public void selectExchangesByDirection() {
        exchangePage.filterSelect("Filter.direction",ExchangeDirection.BUY);
        Assert.assertEquals(exchangePage.filterCount(), DataBase.countRates(null,ExchangeDirection.BUY,null,null,null,null));
    }


    @Test
    @Feature("Фильтры")
    @Story("Фильтр по типу")
    @Description("Фильтр по типу")
    public void selectExchangeByType() {
        exchangePage.filterSelect("Filter.exchangeType",ExchangeType.ONLINE);
        Assert.assertEquals(exchangePage.filterCount(), DataBase.countRates(ExchangeType.ONLINE,null,null,null,null,null));
    }


    @Test
    @Feature("Фильтры")
    @Story("Фильтр по статусу")
    @Description("Фильтр по статусу")
    public void selectExchangeByStatus() {
        exchangePage.filterSelect("Filter.status",Status.ACTIVE);
        Assert.assertEquals(exchangePage.filterCount(), DataBase.countRates(null,null,Status.ACTIVE,null,null,null));
    }



    @Test
    @Feature("Фильтры")
    @Story("Фильтр по валюте")
    @Description("Фильтр по валюте")
    public void selectExchangeByCurrency() {
        exchangePage.filterCurrency("Filter.currency",Currency.USD);
        Assert.assertEquals(exchangePage.filterCount(), DataBase.countRates(null,null,null,null, Currency.USD,null));
    }

    @Test(enabled = false)
    @Feature("Фильтры")
    @Story("Сброс фильтра по ссылке")
    @Description("Сброс фильтра по ссылке")
    public void resetFilterByText() {
        int before = exchangePage.filterCount();
        exchangePage.click("Filter.resetFilterByText");
        Assert.assertEquals(exchangePage.filterCount(),before);
    }

    @Test(enabled = false)
    @Feature("Фильтры")
    @Story("Сброс фильтра по тегу")
    @Description("Сброс фильтра по тегу")
    public void resetFilterByTag() {
        int before = exchangePage.filterCount();
        exchangePage.click("Filter.resetFilterByTag");
        Assert.assertEquals(exchangePage.filterCount(),before);
    }

    @Test
    @Feature("Фильтры")
    @Story("Использование нескольких фильтров")
    @Description("Использование нескольких фильтров")
    public void useMultiFiltres() {
        exchangePage.filterSelect("Filter.exchangeType",ExchangeType.ATM);
        exchangePage.filterSelect("Filter.status",Status.ACTIVE);
        Assert.assertEquals(exchangePage.filterCount(),DataBase.countRates(ExchangeType.ATM,null,Status.ACTIVE,null,null,null));
    }


    @Test(enabled = false)
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Закрыть Просмотр курсов валют")
    public void closeViewPage() {
        exchangePage.selectDropDownButton(DropdownButton.SHOW);
        //viewPage.pressCloseButton();

    }

    @Test(enabled = false)
    @Feature("Общая работа функционала")
    @Story("Переход на страницы")
    @Description("Перейти в Редактирование из просмотра курсов валют")
    public void editViewPage() {
        exchangePage.selectDropDownButton(DropdownButton.SHOW);
        //viewPage.pressEditButton();
        Assert.assertTrue(driver.findElement(Locators.getLocator("ServiceExchangePage.exchangeName")).isDisplayed());
    }






}

