package factory;

import builder.LoanVO;
import builder.LoanVO.*;
import builder.LoanVO.TermVO.*;
import factory.common.BankPartnerFactory;
import factory.common.ContactDetailsFactory;
import helpers.directory.common.Currency;
import helpers.directory.common.InterestRateType;
import helpers.directory.common.PeriodType;
import helpers.directory.loan.GuaranteeType;
import org.testng.annotations.DataProvider;

import java.util.List;

public class LoanFactory {

    public final static PaymentDefermentVO FULL_DEFERMENT = PaymentDefermentVO.builder().build();
    public final static LoanServiceCardVO FULL_SERVICE_CARD = LoanServiceCardVO.builder().build();
    public final static TermVO FULL_TERM = TermVO.builder().paymentDeferment(FULL_DEFERMENT).serviceCard(FULL_SERVICE_CARD).build();

    public final static TermVO ONLY_REQUIRED_TERM = TermVO.builder()
            .currency(Currency.BYN)
            .period(3)
            .periodType(PeriodType.DAY)
            .interestRateType(InterestRateType.REFINANCE)
            .rate(3.76)
            .guarantee(List.of(GuaranteeType.DEPOSIT,GuaranteeType.PENALTY))
            .build();


    @DataProvider(name = "termLoanData")
    public Object[][] termLoanData() {
        return new Object[][] {
                {LoanFactory.FULL_TERM.currency(null)},
                {LoanFactory.FULL_TERM.period(null)},
                {LoanFactory.FULL_TERM.periodType(null)},
                {LoanFactory.FULL_TERM.interestRateType(null)},
                {LoanFactory.FULL_TERM.rate(null)},
                {LoanFactory.FULL_TERM.guarantee(null)}
        };
    }



    /**/
    public final static EligibilityVO FULL_EL = EligibilityVO.builder().build();

    public static final RepaymentVO FULL_REP = RepaymentVO.builder().build();

    public static final RepaymentVO ONLY_REQUIRED_REP = RepaymentVO.builder()
            .gracePeriod(null)
            .isEarlyRepayment(null)
            .addInfo(null)
            .build();

    public final static ServiceLoanVO FULL_SERVICE = ServiceLoanVO.builder()
            .loanName("Автотест - Кредиты - Все атрибуты").build();

    public final static ServiceLoanVO ONLY_REQUIRED_SERVICE = ServiceLoanVO.builder()
            .loanName("Автотест - Кредиты - Только обязательные")
            .creditLineType(null)
            .url(null)
            .build();

    @DataProvider(name = "serviceLoanData")
    public Object[][] serviceLoanData() {
        return new Object[][] {
                { LoanFactory.FULL_SERVICE.loanName(null) },
                { LoanFactory.FULL_SERVICE.segment(null) },
                { LoanFactory.FULL_SERVICE.status(null) },
                { LoanFactory.FULL_SERVICE.loanCategory(null) },
                { LoanFactory.FULL_SERVICE.loanType(null) },
                { LoanFactory.FULL_SERVICE.loanForm(null) },
                { LoanFactory.FULL_SERVICE.applicationType(null) },
                { LoanFactory.FULL_SERVICE.additionalServices(null) },
                { LoanFactory.FULL_SERVICE.isRenewable(null) }
        };
    }

    public final static LoanVO FULL = LoanVO.builder()
            .serviceLoan(LoanFactory.FULL_SERVICE)
            .term(LoanFactory.FULL_TERM)
            .repayment(LoanFactory.FULL_REP)
            .eligibility(LoanFactory.FULL_EL)
            .contactDetail(ContactDetailsFactory.FULL)
            .bankPartner(BankPartnerFactory.FULL)
            .build();

    public final static LoanVO REQUIRED_BOX = LoanVO.builder()
            .serviceLoan(LoanFactory.ONLY_REQUIRED_SERVICE)
            .term(LoanFactory.FULL_TERM)
            .repayment(LoanFactory.ONLY_REQUIRED_REP)
            .build();

    public final static LoanVO ONLY_REQUIRED = LoanVO.builder()
            .serviceLoan(LoanFactory.ONLY_REQUIRED_SERVICE)
            .term(LoanFactory.ONLY_REQUIRED_TERM)
            .repayment(LoanFactory.ONLY_REQUIRED_REP)
            .eligibility(LoanFactory.FULL_EL)
            .contactDetail(ContactDetailsFactory.FULL)
            //.bankPartner(BankPartnerFactory.ONLY_REQUIRED)
            .build();



}
