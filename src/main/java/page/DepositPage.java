package page;

import builder.DepositVO;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import page.common.BasePage;
import page.common.Contacts;
import page.common.Popups;

import java.util.Optional;

public class DepositPage extends BasePage {
    public WebDriver driver;

    public DepositPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    @Step("Заполняем блок 'Депозит'")
    private void service(DepositVO.ServiceDepositVO vo) {
        Optional.ofNullable(vo.departments()).ifPresent(this::addDepartments);
        Optional.ofNullable(vo.name()).ifPresent(name -> insert("ServiceDepositPage.name",name));
        Optional.ofNullable(vo.segment()).ifPresent(segment -> select("ServiceInfoPage.segment",segment));
        Optional.ofNullable(vo.type()).ifPresent(type -> select("ServiceDepositPage.type",type));
        Optional.ofNullable(vo.canWithdrawal()).ifPresent(value -> radio("ServiceDepositPage.earlyWithdrawal",value ? 1 : 2));
        Optional.ofNullable(vo.status()).ifPresent(status -> radio("ServiceInfoPage.status",status.number()));
        Optional.ofNullable(vo.url()).ifPresent(url -> insert("ServiceInfoPage.url",url));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("ServiceInfoPage.addInfo",addInfo));
    }

    private void CondReplenishment(DepositVO.ConditionVO.CondReplenishmentVO vo) {
        click("DepositConditionPage.Replenishment.conditionButton");
        new Popups(driver).condReplenishment(vo);
    }

    private void condWithdrawal(DepositVO.ConditionVO.WithDrawalRateVO vo) {
        click("DepositConditionPage.Replenishment.EarlyReturnButton");
        new Popups(driver).condWithdrawal(vo);
    }


    private void irreducibleBalance(DepositVO.ConditionVO.IrreducibleBalanceVO vo) {
        click("DepositConditionPage.irreducibleButton");
        Optional.ofNullable(vo.amount()).ifPresent(amount -> insert("DepositConditionPage.Irreducible.amount",amount));
        Optional.ofNullable(vo.rate()).ifPresent(rate -> insert("DepositConditionPage.Irreducible.rate",rate));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("DepositConditionPage.Irreducible.addInfo",text));
    }


    @Step("Заполняем блок 'Условия'")
    private void condition(DepositVO.ConditionVO vo) {
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("DepositConditionPage.currency",currency));
        Optional.ofNullable(vo.minSum()).ifPresent(sum -> insert("DepositConditionPage.minSum",sum));
        Optional.ofNullable(vo.maxSum()).ifPresent(sum -> insert("DepositConditionPage.maxSum",sum));
        Optional.ofNullable(vo.periodType()).ifPresent(periodType -> select("DepositConditionPage.periodType",periodType));
        Optional.ofNullable(vo.periodMin()).ifPresent(period -> insert("DepositConditionPage.periodMin",period));
        Optional.ofNullable(vo.periodMax()).ifPresent(period -> insert("DepositConditionPage.periodMax",period));
        Optional.ofNullable(vo.taxIncluded()).ifPresent(tax -> radio("DepositConditionPage.taxIncluded",tax ? 1 : 2));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("DepositConditionPage.addInfo",text));
        Optional.ofNullable(vo.replenishment_periodType()).ifPresent(periodType -> select("DepositConditionPage.Replenishment.periodType",periodType));
        Optional.ofNullable(vo.replenishment_periodMin()).ifPresent(period -> insert("DepositConditionPage.Replenishment.periodMin",period));
        Optional.ofNullable(vo.replenishment_periodMax()).ifPresent(period -> insert("DepositConditionPage.Replenishment.periodMax",period));
        Optional.ofNullable(vo.replenishment_addInfo()).ifPresent(text -> insertAddInfo("DepositConditionPage.Replenishment.addInfo",text));
        Optional.ofNullable(vo.replenishment_rateType()).ifPresent(rateType -> select("DepositConditionPage.Replenishment.rateType",rateType));
        Optional.ofNullable(vo.replenishment_rate()).ifPresent(rate -> insert("DepositConditionPage.Replenishment.rate",rate));
        Optional.ofNullable(vo.replenishment_formula()).ifPresent(formula -> insert("DepositConditionPage.Replenishment.formula",formula));
        Optional.ofNullable(vo.replenishment_addInfo()).ifPresent(text -> insertAddInfo("DepositConditionPage.Replenishment.rateAddInfo",text));
        Optional.ofNullable(vo.canReplenishment()).ifPresent(value -> radio("DepositConditionPage.Replenishment.canReplenishment",value ? 1 : 2));
        Optional.ofNullable(vo.condReplenishment()).ifPresent(this::CondReplenishment);
        Optional.ofNullable(vo.withdrawalRate()).ifPresent(this::condWithdrawal);
        Optional.ofNullable(vo.irreducibleBalance()).ifPresent(this::irreducibleBalance);
    }


    @Step("Заполняем блок 'Капитализация'")
    private void capitalization(DepositVO.CapitalizationVO vo) {
        click("ServiceDepositPage.capitalization");
        Optional.ofNullable(vo.capitalizationType()).ifPresent(type -> select("CapitalizationPage.type",type));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("CapitalizationPage.addInfo",text));
    }

    @Step("Заполняем блок 'Досрочное снятие'")
    private void condWithdrawal(DepositVO.WithDrawalVO vo) {
        click("ServiceDepositPage.withdrawal");
        Optional.ofNullable(vo.type()).ifPresent(type -> select("WithdrawalPage.type",type));
        Optional.ofNullable(vo.partitional()).ifPresent(value ->radio("WithdrawalPage.partitional",value ? 1 : 2));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("WithdrawalPage.addInfo",text));
    }


    @Step("Начинаем создание депозита")
    public void createDeposit(DepositVO vo) {
        createService();
        Optional.ofNullable(vo.serviceDeposit()).ifPresent(this::service);
        Optional.ofNullable(vo.condition()).ifPresent(this::condition);
        Optional.ofNullable(vo.capitalization()).ifPresent(this::capitalization);
        Optional.ofNullable(vo.withDrawal()).ifPresent(this::condWithdrawal);
        Optional.ofNullable(vo.contactDetail()).ifPresent(contactDetailsVO -> {
            click("ServiceDepositPage.contacts");
            new Contacts(driver).fill(contactDetailsVO);
        });
        save();
    }
}
