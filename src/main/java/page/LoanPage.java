package page;

import builder.LoanVO;
import builder.common.BankPartnerVO;
import builder.common.ContactDetailsVO;
import helpers.directory.loan.GuaranteeType;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import page.common.*;

import java.util.List;
import java.util.Optional;

public class LoanPage extends BasePage {
    public WebDriver driver;

    public LoanPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }


    @Step("Заполняем блок 'Общая информация' по кредиту")
    private void service(LoanVO.ServiceLoanVO vo) {
        Optional.ofNullable(vo.departments()).ifPresent(this::addDepartments);
        Optional.ofNullable(vo.loanName()).ifPresent(name -> insert("ServiceLoanPage.name",name));
        Optional.ofNullable(vo.segment()).ifPresent(segment -> select("ServiceInfoPage.segment",segment));
        Optional.ofNullable(vo.status()).ifPresent(status -> radio("ServiceInfoPage.status",status.number()));
        Optional.ofNullable(vo.loanCategory()).ifPresent(category -> multiSearchByNumber("ServiceLoanPage.category",category));
        Optional.ofNullable(vo.loanType()).ifPresent(type -> multiSearchByText("ServiceLoanPage.type",type));
        Optional.ofNullable(vo.loanForm()).ifPresent(form -> multiSearchByNumber("ServiceLoanPage.form",form));
        Optional.ofNullable(vo.creditLineType()).ifPresent(line -> singleSearchByNumber("ServiceLoanPage.creditLine",line.number()));
        Optional.ofNullable(vo.applicationType()).ifPresent(applicationTypes -> multiSearchByNumber("ServiceLoanPage.application",applicationTypes));
        Optional.ofNullable(vo.additionalServices()).ifPresent(services -> multiSearchByNumber("ServiceLoanPage.services",services));
        Optional.ofNullable(vo.isRenewable()).ifPresent(value -> radio("ServiceLoanPage.isRenewable",value ? 1 : 2));
        Optional.ofNullable(vo.url()).ifPresent(url -> insert("ServiceInfoPage.url",url));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("ServiceInfoPage.addInfo",text));
    }

    @Step("Заполняем блок 'Погашение' по кредиту") /**/
    private void repayment(LoanVO.RepaymentVO vo) {
        Optional.ofNullable(vo.repaymentType()).ifPresent(type -> select("RepaymentPage.type",type));
        Optional.ofNullable(vo.gracePeriod()).ifPresent(period -> insert("RepaymentPage.gracePeriod",period));
        Optional.ofNullable(vo.isEarlyRepayment()).ifPresent(value -> radio("RepaymentPage.isEarlyRepayment",value ? 1 : 2));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("RepaymentPage.addInfo",text));
    }

    @Step("Заполняем блок 'Условия для получения' по кредиту")
    private void eligibility(LoanVO.EligibilityVO vo) {
        click("EligibilityPage.openButton");
        Optional.ofNullable(vo.ageMin()).ifPresent(age -> insert("EligibilityPage.ageMin",age));
        Optional.ofNullable(vo.ageMax()).ifPresent(age -> insert("EligibilityPage.ageMax",age));
        Optional.ofNullable(vo.isSalaryProject()).ifPresent(value -> radio("EligibilityPage.isSalaryProject",value ? 1 : 2));
        Optional.ofNullable(vo.incomeMin()).ifPresent(income -> insert("EligibilityPage.incomeMin",income));
        Optional.ofNullable(vo.workPeriod()).ifPresent(period -> insert("EligibilityPage.workPeriod",period));
        Optional.ofNullable(vo.needIncomeCertificate()).ifPresent(value -> radio("EligibilityPage.needIncomeCertificate",value ? 1 : 2));
        Optional.ofNullable(vo.isRelativeIncome()).ifPresent(value -> radio("EligibilityPage.isRelativeIncome",value ? 1 : 2));
        Optional.ofNullable(vo.isResident()).ifPresent(value -> radio("EligibilityPage.isResident",value ? 1 : 2));
        Optional.ofNullable(vo.isEntrepreneur()).ifPresent(value -> radio("EligibilityPage.isEntrepreneur",value ? 1 : 2));
        Optional.ofNullable(vo.isRetired()).ifPresent(value -> radio("EligibilityPage.isRetired",value ? 1 : 2));
        Optional.ofNullable(vo.loanProtectionInsurance()).ifPresent(value -> radio("EligibilityPage.loanProtectionInsurance",value ? 1 : 2));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("EligibilityPage.addInfo",text));
    }

    private void partner(BankPartnerVO vo) {
        click("ServiceLoanPage.openPartners");
        new Partners(driver).fill(3,vo);
    }

    private void contacts(ContactDetailsVO vo) {
        click("ServiceLoanPage.openContacts");
        new Contacts(driver).fill(vo);
    }

    private void guarantee(List<GuaranteeType> types) {
        click("TermLoanPage.openGuarantee");
        new Popups(driver).guarantee(types);
    }

    private void payDeferment(LoanVO.TermVO.PaymentDefermentVO paymentDeferment) {
        click("TermLoanPage.openPayDef");
        new Popups(driver).payDeferment(paymentDeferment);
    }

    private void loanServiceCard(LoanVO.TermVO.LoanServiceCardVO service) {
        click("TermLoanPage.openLoanServiceCard");
        new Popups(driver).loanServiceCard(service);
    }



    @Step("Заполняем блок 'Условия' по кредиту")
    private void terms(LoanVO.TermVO vo) {
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("TermLoanPage.currency",currency));
        Optional.ofNullable(vo.amountMin()).ifPresent(amount -> insert("TermLoanPage.amountMin",amount));
        Optional.ofNullable(vo.amountMax()).ifPresent(amount -> insert("TermLoanPage.amountMax",amount));
        Optional.ofNullable(vo.period()).ifPresent(period -> insert("TermLoanPage.period", period));
        Optional.ofNullable(vo.periodType()).ifPresent(type -> select("TermLoanPage.periodType",type));
        Optional.ofNullable(vo.ownFunds()).ifPresent(ownFunds -> insert("TermLoanPage.ownFunds",ownFunds));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("TermLoanPage.addInfo",text));
        Optional.ofNullable(vo.interestRateType()).ifPresent(type -> select("TermLoanPage.interestRateType",type));
        Optional.ofNullable(vo.rate()).ifPresent(rate -> insert("TermLoanPage.rate",rate));
        Optional.ofNullable(vo.earlyRepaymentInterest()).ifPresent(value -> insert("TermLoanPage.earlyRepaymentInterest",value));
        Optional.ofNullable(vo.gracePeriodInterest()).ifPresent(period -> insert("TermLoanPage.gracePeriodInterest",period));
        Optional.ofNullable(vo.formula()).ifPresent(formula -> insert("TermLoanPage.formula",formula));
        Optional.ofNullable(vo.guarantee()).ifPresent(this::guarantee);
        Optional.ofNullable(vo.paymentDeferment()).ifPresent(this::payDeferment);
        Optional.ofNullable(vo.serviceCard()).ifPresent(this::loanServiceCard);
    }


    @Step("Начинаем создание кредита")
    public void createLoan(LoanVO vo) {
        createService();
        Optional.ofNullable(vo.serviceLoan()).ifPresent(this::service);
        Optional.ofNullable(vo.term()).ifPresent(this::terms);
        Optional.ofNullable(vo.repayment()).ifPresent(this::repayment);
        Optional.ofNullable(vo.eligibility()).ifPresent(this::eligibility);
        Optional.ofNullable(vo.bankPartner()).ifPresent(this::partner);
        Optional.ofNullable(vo.contactDetail()).ifPresent(this::contacts);
        save();
    }

}
