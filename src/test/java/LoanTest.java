import builder.common.BankPartnerVO;
import builder.LoanVO.ServiceLoanVO;
import builder.LoanVO.TermVO;
import factory.LoanFactory;
import factory.common.BankPartnerFactory;
import helpers.DataBase;
import helpers.Locators;
import helpers.directory.common.Currency;
import helpers.directory.common.MenuItem;
import helpers.directory.common.Msg;
import helpers.directory.common.Status;
import helpers.directory.loan.LoanCategory;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;
import page.LoanPage;
import page.LoginPage;
import page.common.*;
import utils.TestEngine;

@Epic("Вкладка \"Кредиты\" (UI)")
public class LoanTest extends TestEngine {
    Logger logger = Logger.getLogger(LoanTest.class);
    private LoanPage loanPage;


    @BeforeMethod
    public void goToLoan() {
        loanPage = new LoanPage(driver);
        loanPage.goToMenuItem(MenuItem.LOAN);
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    public void createLoanWithFullAttrs() {
        loanPage.createLoan(LoanFactory.FULL);
        Assert.assertEquals(loanPage.firstRowName(),LoanFactory.FULL.serviceLoan().loanName());
        DataBase.delete(loanPage.getFirstId());
    }


    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    public void createLoanOnlyRequired() {
        loanPage.createLoan(LoanFactory.ONLY_REQUIRED);
        Assert.assertEquals(loanPage.firstRowName(),LoanFactory.ONLY_REQUIRED.serviceLoan().loanName());
        DataBase.delete(loanPage.getFirstId());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    public void createLoanOpenBoxes() {
        loanPage.createLoan(LoanFactory.REQUIRED_BOX);
        Assert.assertEquals(loanPage.firstRowName(),LoanFactory.ONLY_REQUIRED.serviceLoan().loanName());
        DataBase.delete(loanPage.getFirstId());
    }

    @Test(dataProvider = "serviceLoanData", dataProviderClass = LoanFactory.class)
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createLoanWithoutAttrAtService(ServiceLoanVO vo) {
        loanPage.createLoan(LoanFactory.REQUIRED_BOX.serviceLoan(vo)); //insertService(vo)
        Assert.assertEquals(loanPage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test(dataProvider = "termLoanData", dataProviderClass = LoanFactory.class)
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createLoanWithoutAttrAtTerm(TermVO vo) {
        loanPage.createLoan(LoanFactory.FULL.term(vo));
        Assert.assertEquals(loanPage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createLoanWithoutAttrAtRepayment() {
        loanPage.createLoan(LoanFactory.FULL.repayment(LoanFactory.FULL_REP.repaymentType(null)));
        Assert.assertEquals(loanPage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());
    }

    @Test(dataProvider = "bankPartnerData", dataProviderClass = BankPartnerFactory.class)
    @Feature("Создание услуги")
    @Story("Контроли при создании услуги")
    public void createLoanWithoutAttrAtBankPartner(BankPartnerVO vo) {
        loanPage.createLoan(LoanFactory.ONLY_REQUIRED.bankPartner(vo));
        Assert.assertEquals(loanPage.getText(Locators.getLocator("Message.text")), Msg.FILL.message());

    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по ID")
    @Description("Фильтр по ID")
    public void selectLoanById() {
        //loanPage.setFilterById(74893);
        Assert.assertEquals(loanPage.getText(Locators.getLocator("Filter.firstRowID")), "74893");
    }


    @Test
    @Feature("Фильтры")
    @Story("Фильтр по наименованию")
    @Description("Фильтр по наименованию")
    public void selectCardsByName() {

        //loanPage.setFilterByName("Технический овердрафт (978)");
        Assert.assertEquals(loanPage.getText(Locators.getLocator("Filter.firstRowID")), "74893");
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по категории кредита")
    @Description("Фильтр по категории кредита")
    public void selectLoanByCategory() {
        //loanPage.setFilterByCategory(LoanCategory.CONSUMER);
        Assert.assertEquals(loanPage.filterCount(),DataBase.countLoans(null,null,LoanCategory.CONSUMER,null,null));
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по валюте")
    @Description("Фильтр по валюте")
    public void selectLoanByCurrency() {
        //loanPage.setFilterByCurrency(Currency.USD);
        Assert.assertEquals(loanPage.filterCount(),DataBase.countLoans(null,null,null, Currency.USD,null));
    }

    @Test
    @Feature("Фильтры")
    @Story("Фильтр по статусу")
    @Description("Фильтр по статусу")
    public void selectLoanByStatus() {
        //loanPage.setFilterByStatus(Status.ACTIVE);
        Assert.assertEquals(loanPage.filterCount(),DataBase.countLoans(null,null,null,null,Status.ACTIVE));
    }


}
