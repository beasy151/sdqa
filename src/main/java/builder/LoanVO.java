package builder;

import builder.common.BankPartnerVO;
import builder.common.ContactDetailsVO;
import helpers.directory.common.*;
import helpers.directory.loan.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class LoanVO {
    @Builder.Default
    private ServiceLoanVO serviceLoan = ServiceLoanVO.builder().build();
    @Builder.Default
    private TermVO term = TermVO.builder().build();
    @Builder.Default
    private RepaymentVO repayment = RepaymentVO.builder().build();
    @Builder.Default
    private EligibilityVO eligibility = EligibilityVO.builder().build();
    @Builder.Default
    private ContactDetailsVO contactDetail = ContactDetailsVO.builder().build();
    @Builder.Default
    private BankPartnerVO bankPartner = BankPartnerVO.builder().build();

    @Data
    @Builder
    @AllArgsConstructor
    public static class ServiceLoanVO {
        @Builder.Default
        private List<String> departments = List.of("20000001A1"); // "20000001A1","1000000220"
        @Builder.Default
        private String loanName = "Автотест услуги";
        @Builder.Default
        private Segments segment = Segments.INDIVIDUAL;
        @Builder.Default
        private Status status = Status.ACTIVE;
        @Builder.Default
        private List<LoanCategory> loanCategory =  List.of(LoanCategory.CONSUMER);
        @Builder.Default
        private List<LoanForm> loanForm = List.of(LoanForm.CASH);
        @Builder.Default
        private List<LoanType> loanType = List.of(LoanType.CAPITAL);
        @Builder.Default
        private CreditLine creditLineType = CreditLine.REVOLVING;
        @Builder.Default
        private List<ApplicationType> applicationType = List.of(ApplicationType.ONLINE);
        @Builder.Default
        private List<AdditionalServices> additionalServices = List.of(AdditionalServices.OTHER);
        @Builder.Default
        private Boolean isRenewable = false;
        @Builder.Default
        private String url = "url";
        @Builder.Default
        private String addInfo = "Дополнительная информация";
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class EligibilityVO {
        @Builder.Default
        private Integer ageMin = 18;
        @Builder.Default
        private Integer ageMax = 65;
        @Builder.Default
        private Boolean isSalaryProject = false;
        @Builder.Default
        private Double incomeMin = 394.00;
        @Builder.Default
        private Integer workPeriod = 5;
        @Builder.Default
        private Boolean isRelativeIncome = false;
        @Builder.Default
        private Boolean isResident = true;
        @Builder.Default
        private Boolean needIncomeCertificate = false;
        @Builder.Default
        private Boolean loanProtectionInsurance = true;
        @Builder.Default
        private Boolean isRetired = true;
        @Builder.Default
        private Boolean isEntrepreneur = true;
        @Builder.Default
        private String addInfo = "Дополнительная информация об условиях получения кредита";
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class RepaymentVO {
        @Builder.Default
        private RepaymentType repaymentType = RepaymentType.DIFFERENTIAL;
        @Builder.Default
        private Integer gracePeriod = 3;
        @Builder.Default
        private Boolean isEarlyRepayment = true;
        @Builder.Default
        private String addInfo = "Дополнительная информация о погашении кредита";
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class TermVO {
        @Builder.Default
        private Currency currency = Currency.BYN;
        @Builder.Default
        private Double amountMin = 1030.00;
        @Builder.Default
        private Double amountMax = 2335.00;
        @Builder.Default
        private Integer period = 3;
        @Builder.Default
        private PeriodType periodType = PeriodType.ANNUAL;
        @Builder.Default
        private Double ownFunds = 4.54;
        @Builder.Default
        private String addInfo = "Дополнительная информация об условиях кредита";
        @Builder.Default
        private InterestRateType interestRateType = InterestRateType.FIX;
        @Builder.Default
        private Double rate = 3.52;
        @Builder.Default
        private Double earlyRepaymentInterest = 2.34;
        @Builder.Default
        private Double gracePeriodInterest = 3.0;
        @Builder.Default
        private String interestAddInfo = "Дополнительная информация о процентной ставке";
        @Builder.Default
        private String formula = "a+b";
        @Builder.Default
        private List<GuaranteeType> guarantee = List.of(GuaranteeType.PENALTY,GuaranteeType.COLLATERAL);
        @Builder.Default
        private PaymentDefermentVO paymentDeferment = PaymentDefermentVO.builder().build();
        @Builder.Default
        private LoanServiceCardVO serviceCard = LoanServiceCardVO.builder().build();

        @Data
        @Builder
        @AllArgsConstructor
        public static class PaymentDefermentVO {
            @Builder.Default
            private PaymentDeferment paymentDeferment = PaymentDeferment.PRINCIPAL;
            @Builder.Default
            private PeriodType periodType = PeriodType.ANNUAL;
            @Builder.Default
            private Integer periodMin = 1;
            @Builder.Default
            private Integer periodMax = 7;
            @Builder.Default
            private String addInfo = "Дополнительная информация об отсрочке по погашению";
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class LoanServiceCardVO {
            @Builder.Default
            private String serviceIdCard = "2958";
            @Builder.Default
            private Currency currency = Currency.BYN;
        }
    }
}
