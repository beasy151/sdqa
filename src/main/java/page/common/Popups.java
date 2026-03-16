package page.common;

import builder.DepositVO;
import builder.LoanVO;
import builder.TransferVO;
import builder.common.ContactDetailsVO;
import builder.common.ScheduleVO;
import helpers.Locators;
import helpers.directory.common.SocialNetwork;
import helpers.directory.loan.GuaranteeType;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import static utils.ScreenshotUtils.takeScreenshot;

public class Popups extends BasePage {
    Logger logger = Logger.getLogger(Popups.class);
    public WebDriver driver;


    public Popups(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void save() {
        click("BasePage.savePopup");
    }

    public void cancel() {
        click("BasePage.cancelPopup");
    }

    public void addField() {
        click("BasePage.addIcon");
    }


    public void clickConfirmConfirm() {
        driver.findElement(Locators.getLocator("ConfirmPopup.confirm")).click();
        logger.info("Подтверждаем удаление");
    }


    public void clickCancelConfirm() {
        driver.findElement(Locators.getLocator("ConfirmPopup.cancel")).click();
        logger.info("Отклоняем удаление");
    }

    public void condReplenishment(DepositVO.ConditionVO.CondReplenishmentVO vo) {
        Optional.ofNullable(vo.minSum()).ifPresent(sum -> insert("DepositConditionPage.ConditionReplenishment.minSum",sum));
        Optional.ofNullable(vo.maxSum()).ifPresent(sum -> insert("DepositConditionPage.ConditionReplenishment.maxSum",sum));
        Optional.ofNullable(vo.type()).ifPresent(periodType -> select("DepositConditionPage.ConditionReplenishment.periodType",periodType));
        Optional.ofNullable(vo.periodMin()).ifPresent(period -> insert("DepositConditionPage.ConditionReplenishment.periodMin",period));
        Optional.ofNullable(vo.periodMax()).ifPresent(period -> insert("DepositConditionPage.ConditionReplenishment.periodMax",period));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("DepositConditionPage.ConditionReplenishment.addInfo",text));
        save();
    }

    public void condWithdrawal(DepositVO.ConditionVO.WithDrawalRateVO vo) {
        Optional.ofNullable(vo.rate()).ifPresent(rate -> insert("DepositConditionPage.Withdrawal.rate",rate));
        Optional.ofNullable(vo.rateFormula()).ifPresent(formula -> insert("DepositConditionPage.Withdrawal.formula",formula));
        Optional.ofNullable(vo.periodType()).ifPresent(periodType -> select("DepositConditionPage.Withdrawal.periodType",periodType));
        Optional.ofNullable(vo.periodMin()).ifPresent(period -> insert("DepositConditionPage.Withdrawal.periodMin",period));
        Optional.ofNullable(vo.periodMax()).ifPresent(period -> insert("DepositConditionPage.Withdrawal.periodMax",period));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("DepositConditionPage.Withdrawal.addInfo",text));
        save();
    }

    public void socials(ContactDetailsVO.SocialNetworksVO vo) {
        for(SocialNetwork network : vo.network()) {
            select("Socials.network",network);
            insert("Socials.url",network.description());
            if (vo.network().indexOf(network) + 1 < vo.network().size()) {
                addField();
            }
        }
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("Socials.addInfo",text));
        save();
    }

    public void guarantee(List<GuaranteeType> types) {
        for (GuaranteeType type : types) {
            WebElement parent = driver.findElement(By.id(type.formId()));
            parent.findElement(By.tagName("app-check-box")).click();
        }
        save();
    }

    public void payDeferment(LoanVO.TermVO.PaymentDefermentVO vo) {
        Optional.ofNullable(vo.paymentDeferment()).ifPresent(type -> select("TermLoanPage.paymentDeferment.type",type));
        Optional.ofNullable(vo.periodType()).ifPresent(periodType -> select("TermLoanPage.paymentDeferment.periodType",periodType));
        Optional.ofNullable(vo.periodMin()).ifPresent(period -> insert("TermLoanPage.paymentDeferment.periodMin",period));
        Optional.ofNullable(vo.periodMax()).ifPresent(period -> insert("TermLoanPage.paymentDeferment.periodMax",period));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("TermLoanPage.paymentDeferment.addInfo",text));
        save();
    }

    public void loanServiceCard(LoanVO.TermVO.LoanServiceCardVO vo) {
        Optional.ofNullable(vo.serviceIdCard()).ifPresent(service -> insert("TermLoanPage.serviceCard.service",service));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("TermLoanPage.serviceCard.currency",currency));
        save();
    }

    private void rateTransfer(TransferVO.TransferTermVO.FeeTermTransferVO.FeeRateTransferVO vo) {
        Optional.ofNullable(vo.feeAmountCurrency()).ifPresent(currency -> selectCurrency("TransferTermPage.fee.currency",currency));
        Optional.ofNullable(vo.feeRate()).ifPresent(rate -> insert("TransferTermPage.fee.rate",rate));
        Optional.ofNullable(vo.feeAmountMin()).ifPresent(amount -> insert("TransferTermPage.fee.feeAmountMin",amount));
        Optional.ofNullable(vo.feeAmountMax()).ifPresent(amount -> insert("TransferTermPage.fee.feeAmountMax",amount));
        Optional.ofNullable(vo.extraFeeCurrency()).ifPresent(currency -> selectCurrency("TransferTermPage.fee.feeCurrency",currency));
        Optional.ofNullable(vo.extraFeeAmount()).ifPresent(amount -> insert("TransferTermPage.fee.amount",amount));
        Optional.ofNullable(vo.chargeBearer()).ifPresent(bearer -> select("TransferTermPage.fee.chargeBearer",bearer));
        Optional.ofNullable(vo.transferMethod()).ifPresent(method -> insert("TransferTermPage.fee.method",method));
    }

    public void feeTermTransfer(TransferVO.TransferTermVO.FeeTermTransferVO vo) {
        Optional.ofNullable(vo.amountMin()).ifPresent(amount -> insert("TransferTermPage.fee.amountMin", amount));
        Optional.ofNullable(vo.amountMax()).ifPresent(amount -> insert("TransferTermPage.fee.amountMax", amount));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("TransferTermPage.fee.addInfo", text));
        Optional.ofNullable(vo.feeRateTransfer()).ifPresent(this::rateTransfer);
        save();
    }

    public void transferLimits(TransferVO.TransferTermVO.TransferLimitsVO vo) {
        Optional.ofNullable(vo.limitName()).ifPresent(name -> insert("TransferTermPage.limit.name",name));
        Optional.ofNullable(vo.amountMax()).ifPresent(amountMax -> insert("TransferTermPage.limit.maxSum",amountMax));
        Optional.ofNullable(vo.period()).ifPresent(period -> insert("TransferTermPage.limit.period",period));
        Optional.ofNullable(vo.periodType()).ifPresent(periodType -> select("TransferTermPage.limit.periodType",periodType));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("TransferTermPage.limit.addInfo",addInfo));
        save();
    }

    public void breaks(ScheduleVO.BreakVO vo) {
        Optional.ofNullable(vo.breakFromTime()).ifPresent(time -> insertTime("SchedulePage.break.from",time));
        Optional.ofNullable(vo.breakToTime()).ifPresent(time -> insertTime("SchedulePage.break.to",time));
        save();
    }

    public void workDays(ScheduleVO.NonStandardModeVO.NonStandardDaysVO vo){
        Optional.ofNullable(vo.dayOfWeek()).ifPresent(days -> radioDays("SchedulePage.workDays.days",days));
        Optional.ofNullable(vo.openingTime()).ifPresent(time -> insertTime("SchedulePage.workDays.openingTime",time));
        Optional.ofNullable(vo.closingTime()).ifPresent(time -> insertTime("SchedulePage.workDays.closingTime",time));
        Optional.ofNullable(vo.breakTime()).ifPresent(breakVO -> {
            click("SchedulePage.workDays.openBreak");
            breaks(breakVO);
        });
    }

    public void addDepartments(List<String> departments) {
        for (String depid : departments) {
            WebElement search = driver.findElement(Locators.getLocator("DepartmentPage.search"));
            search.clear();
            search.sendKeys(depid);

            // Ждём появления чекбоксов после поиска
            By selectAllLocator = Locators.getLocator("DepartmentPage.selectAll");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(selectAllLocator));
            wait.until(ExpectedConditions.elementToBeClickable(selectAllLocator));

            // Делам safeClick
            safeClick(selectAllLocator);
        }
        save();

        /*for (String depid : departments) {
            driver.findElement(Locators.getLocator("DepartmentPage.search")).sendKeys(Keys.chord(Keys.CONTROL,"a") + Keys.DELETE);
            driver.findElement(Locators.getLocator("DepartmentPage.search")).sendKeys(depid);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            driver.findElement(Locators.getLocator("DepartmentPage.selectAll")).click();
        }
        save();*/
    }
}
