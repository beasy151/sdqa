package builder;

import builder.common.BankPartnerVO;
import helpers.directory.card.*;
import helpers.directory.common.*;
import helpers.directory.loan.GuaranteeType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class CardVO {
    @Builder.Default
    private ServiceCardVO cardServiceInfo = ServiceCardVO.builder().build();
    @Builder.Default
    private FeeChargesVO feeCharges = FeeChargesVO.builder().build();
    @Builder.Default
    private CashbackVO cashback = CashbackVO.builder().build();
    @Builder.Default
    private LoyaltyVO loyalty = LoyaltyVO.builder().build();
    @Builder.Default
    private OverdraftVO overdraft = OverdraftVO.builder().build();

    @Data
    @Builder
    @AllArgsConstructor
    public static class OverdraftVO {
        @Builder.Default
        private Double minSum = 1.5;
        @Builder.Default
        private Double maxSum = 54.6;
        @Builder.Default
        private PeriodType periodType = PeriodType.MONTH;
        @Builder.Default
        private InterestRateType interestRateType = InterestRateType.FIX;
        @Builder.Default
        private Integer overdraftPeriod = 3;
        @Builder.Default
        private Double rate = 3.5;
        @Builder.Default
        private Integer gracePeriodDay = 10;
        @Builder.Default
        private String addInfo = "Дополнительная информация об овердрафте";
        @Builder.Default
        private List<GuaranteeType> guarantee = List.of(GuaranteeType.DEPOSIT,GuaranteeType.COLLATERAL);
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class LoyaltyVO {
        @Builder.Default
        private String loyaltyServiceName = "Наименование категории лояльности";
        @Builder.Default
        private String paymentSystemLoyaltyURL = "http://loyalty.pro";
        @Builder.Default
        private BankPartnerVO bankPartner = BankPartnerVO.builder().build();
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class CashbackVO {
        @Builder.Default
        private Double amountMin = 3.56;
        @Builder.Default
        private Double amountMax = 5.61;
        @Builder.Default
        private Double transactionMin = 7.89;
        @Builder.Default
        private Double transactionMax = 9.65;
        @Builder.Default
        private Double nonPartnersRate = 10.0;
        @Builder.Default
        private Frequencies frequency = Frequencies.MONTHLY;
        @Builder.Default
        private Currency currency = Currency.BYN;
        @Builder.Default
        private Integer mcc = 1643;
        @Builder.Default
        private String addInfo = "Дополнительная информация о кэшбеке";
        @Builder.Default
        private BankPartnerVO bankPartner = BankPartnerVO.builder().build();
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class ServiceCardVO {
        @Builder.Default
        private List<String> departments = List.of("20000001A1");
        @Builder.Default
        private String cardName = "Автотест услуги";
        @Builder.Default
        private Segments segment = Segments.INDIVIDUAL;
        @Builder.Default
        private Status status = Status.ACTIVE;
        @Builder.Default
        private List<PaymentCardSystem> paymentCardSystem = List.of(PaymentCardSystem.VISA,PaymentCardSystem.MASTERCARD);
        @Builder.Default
        private CardCategory cardCategory = CardCategory.VISA_CLASSIC;
        @Builder.Default
        private CardType cardType = CardType.DEBET;
        @Builder.Default
        private ConsumerCard consumerCard = ConsumerCard.OTHER;
        @Builder.Default
        private CardDataEntryMode cardDataEntryMode = CardDataEntryMode.EMV;
        @Builder.Default
        private Boolean foreignCountryPayments = true;
        @Builder.Default
        private Boolean customDesign = false;
        @Builder.Default
        private Boolean internetPayments = true;
        @Builder.Default
        private Boolean threeDSecure = true;
        @Builder.Default
        private Boolean cardholderName = true;
        @Builder.Default
        private Boolean instantIssue = false;
        @Builder.Default
        private Boolean urgentIssue = true;
        @Builder.Default
        private Boolean embossed = true;
        @Builder.Default
        private Boolean permanentBalance = true;
        @Builder.Default
        private Boolean issueAdditionalCard = true;
        @Builder.Default
        private Boolean notifications = false;
        @Builder.Default
        private Double interestRateOnBalance = 4.5;
        @Builder.Default
        private List<BankPartners> bankPartners = List.of(BankPartners.RRB,BankPartners.BSB);
        @Builder.Default
        private List<MobilePayments> mobilePayments = List.of(MobilePayments.APPLE,MobilePayments.SAMSUNG);
        @Builder.Default
        private List<Currency> currency = List.of(Currency.BYN);
        @Builder.Default
        private Integer cardExpirationDate = 24;
        @Builder.Default
        private String url = "url";
        @Builder.Default
        private String addInfo = "Дополнительная информация по услуге";
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class FeeChargesVO {
        @Builder.Default
        private IssueFeeVO issueFee = IssueFeeVO.builder().build();
        @Builder.Default
        private InstantIssueFeeVO instantIssueFee = InstantIssueFeeVO.builder().build();
        @Builder.Default
        private UrgentIssueFeeVO urgentIssueFee = UrgentIssueFeeVO.builder().build();
        @Builder.Default
        private AdditionalCardIssueFeeVO additionalCardIssueFee = AdditionalCardIssueFeeVO.builder().build();
        @Builder.Default
        private NotificationFeeVO notificationFee = NotificationFeeVO.builder().build();
        @Builder.Default
        private ReIssueFeeVO reIssueFee = ReIssueFeeVO.builder().build();
        @Builder.Default
        private ReplenishmentFeeVO replenishmentFee = ReplenishmentFeeVO.builder().build();
        @Builder.Default
        private ServiceFeeVO serviceFee = ServiceFeeVO.builder().build();
        @Builder.Default
        private BalanceCheckFeeVO balanceCheckFee = BalanceCheckFeeVO.builder().build();
        @Builder.Default
        private CardTransferFeeVO cardTransferFee = CardTransferFeeVO.builder().build();
        @Builder.Default
        private BankWithdrawalFeeVO bankWithdrawalFee = BankWithdrawalFeeVO.builder().build();
        @Builder.Default
        private AtmWithdrawalFeeVO atmWithdrawalFee = AtmWithdrawalFeeVO.builder().build();
        @Builder.Default
        private CustomFeeVO customFee = CustomFeeVO.builder().build();

        @Data
        @Builder
        @AllArgsConstructor
        public static class IssueFeeVO {
            @Builder.Default
            private Double feeAmount = 4.5;
            @Builder.Default
            private Currency currency = Currency.BYN;
            @Builder.Default
            private SalesChannel salesChannel = SalesChannel.BRANCH;

        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class InstantIssueFeeVO {
            @Builder.Default
            private Double feeAmount = 3.45;
            @Builder.Default
            private Currency currency = Currency.BYN;
            @Builder.Default
            private SalesChannel salesChannel = SalesChannel.DIGITAL_BANKING;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class UrgentIssueFeeVO {
            @Builder.Default
            private Double feeAmount = 2.6;
            @Builder.Default
            private Currency currency = Currency.BYN;
            @Builder.Default
            private SalesChannel salesChannel = SalesChannel.BRANCH;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class AdditionalCardIssueFeeVO {
            @Builder.Default
            private Double feeAmount = 3.5;
            @Builder.Default
            private Currency currency = Currency.BYN;
            @Builder.Default
            private SalesChannel salesChannel = SalesChannel.BRANCH;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class NotificationFeeVO {
            @Builder.Default
            private Double notificationFee = 3.57;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class ReIssueFeeVO {
            @Builder.Default
            private ReIssueTypes type = ReIssueTypes.COMPROMISE_FEE;
            @Builder.Default
            private Double fee = 5.8;
            @Builder.Default
            private Currency currency = Currency.BYN;
            @Builder.Default
            private SalesChannel salesChannel = SalesChannel.BRANCH;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class ReplenishmentFeeVO {
            @Builder.Default
            private Double amountMin = 1.0;
            @Builder.Default
            private Double amountMax = 2.0;
            @Builder.Default
            private Double rateMin = 1.0;
            @Builder.Default
            private Double rateMax = 3.0;
            @Builder.Default
            private Currency currency = Currency.BYN;
            @Builder.Default
            private String addInfo = "Дополнительная информация о пополнении";
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class ServiceFeeVO {
            @Builder.Default
            private Double feeAnnual = 63.2;
            @Builder.Default
            private Double feeMonthly = 5.4;
            @Builder.Default
            private Double feeOneTime = 5.3;
            @Builder.Default
            private Double feeEIssue = 12.5;
            @Builder.Default
            private Currency currency = Currency.BYN;
            @Builder.Default
            private SalesChannel salesChannel = SalesChannel.NONE;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class BalanceCheckFeeVO {
            @Builder.Default
            private Double issuerAmount = 5.85;
            @Builder.Default
            private Currency issuerCurrency = Currency.BYN;
            @Builder.Default
            private Double partnersAmount = 7.54;
            @Builder.Default
            private Currency partnersCurrency = Currency.BYN;
            @Builder.Default
            private Double otherAmount = 8.5;
            @Builder.Default
            private Currency otherCurrency = Currency.BYN;
            @Builder.Default
            private Double nonResidentAmount = 9.4;
            @Builder.Default
            private Currency nonResidentCurrency = Currency.BYN;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class CardTransferFeeVO {
            @Builder.Default
            private Double issuerBankFeeRate = 3.4;
            @Builder.Default
            private Double issuerBankFeeAmountMin = 12.0;
            @Builder.Default
            private Double issuerBankFeeAmountMax = 51.0;
            @Builder.Default
            private Currency issuerBankCurrency = Currency.BYN;

            @Builder.Default
            private Double otherBankFeeRate = 5.6;
            @Builder.Default
            private Double otherBankFeeAmountMin = 14.9;
            @Builder.Default
            private Double otherBankFeeAmountMax = 65.2;
            @Builder.Default
            private Currency otherBankCurrency = Currency.BYN;

            @Builder.Default
            private Double nonResidentBankFeeRate = 32.0;
            @Builder.Default
            private Double nonResidentBankFeeAmountMin = 5.3;
            @Builder.Default
            private Double nonResidentBankFeeAmountMax = 35.0;
            @Builder.Default
            private Currency nonResidentBankCurrency = Currency.BYN;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class BankWithdrawalFeeVO {
            @Builder.Default
            private Double issuerBankFeeRate = 4.3;
            @Builder.Default
            private Double issuerBankFeeAmountMin = 6.7;
            @Builder.Default
            private Double issuerBankFeeAmountMax = 6.94;
            @Builder.Default
            private Currency issuerBankCurrency = Currency.BYN;

            @Builder.Default
            private Double partnerBankFeeRate = 5.5;
            @Builder.Default
            private Double partnerBankFeeAmountMin = 3.4;
            @Builder.Default
            private Double partnerBankFeeAmountMax = 8.5;
            @Builder.Default
            private Currency partnerBankCurrency = Currency.BYN;

            @Builder.Default
            private Double otherBankFeeRate = 3.4;
            @Builder.Default
            private Double otherBankFeeAmountMin = 7.3;
            @Builder.Default
            private Double otherBankFeeAmountMax = 21.5;
            @Builder.Default
            private Currency otherBankCurrency = Currency.BYN;

            @Builder.Default
            private Double nonResidentBankFeeRate = 5.3;
            @Builder.Default
            private Double nonResidentBankFeeAmountMin = 5.62;
            @Builder.Default
            private Double nonResidentBankFeeAmountMax = 74.4;
            @Builder.Default
            private Currency nonResidentBankCurrency = Currency.BYN;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class AtmWithdrawalFeeVO {
            @Builder.Default
            private Double issuerBankFeeRate = 2.58;
            @Builder.Default
            private Double issuerBankFeeAmountMin = 0.54;
            @Builder.Default
            private Double issuerBankFeeAmountMax = 45.5;
            @Builder.Default
            private Currency issuerBankCurrency = Currency.BYN;

            @Builder.Default
            private Double partnerBankFeeRate = 5.88;
            @Builder.Default
            private Double partnerBankFeeAmountMin = 1.2;
            @Builder.Default
            private Double partnerBankFeeAmountMax = 6.4;
            @Builder.Default
            private Currency partnerBankCurrency = Currency.BYN;

            @Builder.Default
            private Double otherBankFeeRate = 7.7;
            @Builder.Default
            private Double otherBankFeeAmountMin = 6.4;
            @Builder.Default
            private Double otherBankFeeAmountMax = 74.3;
            @Builder.Default
            private Currency otherBankCurrency = Currency.BYN;

            @Builder.Default
            private Double nonResidentBankFeeRate = 3.5;
            @Builder.Default
            private Double nonResidentBankFeeAmountMin = 0.0;
            @Builder.Default
            private Double nonResidentBankFeeAmountMax = 5.6;
            @Builder.Default
            private Currency nonResidentBankCurrency = Currency.BYN;
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class CustomFeeVO {
            @Builder.Default
            private String name = "Название комиссии";
            @Builder.Default
            private Double feeMinRate = 4.5;
            @Builder.Default
            private Double feeMaxRate = 5.6;
            @Builder.Default
            private Double feeAmount = 15.0;
            @Builder.Default
            private Double feeAmountMin = 1.5;
            @Builder.Default
            private Double feeAmountMax = 2.7;
            @Builder.Default
            private Frequencies frequency = Frequencies.WEEKLY;
            @Builder.Default
            private Currency currency = Currency.BYN;
            @Builder.Default
            private SalesChannel salesChannel = SalesChannel.DIGITAL_BANKING;
            @Builder.Default
            private String description = "Дополнительная информация о другом вознаграждении";
        }
    }
}
