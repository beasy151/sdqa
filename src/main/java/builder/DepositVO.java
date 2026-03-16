package builder;

import builder.common.ContactDetailsVO;
import helpers.directory.common.Currency;
import helpers.directory.common.PeriodType;
import helpers.directory.common.Segments;
import helpers.directory.common.Status;
import helpers.directory.deposit.CapitalizationType;
import helpers.directory.deposit.DepositType;
import helpers.directory.deposit.WithdrawalType;
import helpers.directory.loan.RateType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class DepositVO {
    @Builder.Default
    private ServiceDepositVO serviceDeposit = ServiceDepositVO.builder().build();
    @Builder.Default
    private ConditionVO condition = ConditionVO.builder().build();
    @Builder.Default
    private CapitalizationVO capitalization = CapitalizationVO.builder().build();
    @Builder.Default
    private WithDrawalVO withDrawal = WithDrawalVO.builder().build();
    @Builder.Default
    private MinBalVO minBal = MinBalVO.builder().build();
    @Builder.Default
    private ContactDetailsVO contactDetail = ContactDetailsVO.builder().build();

    @Data
    @Builder
    @AllArgsConstructor
    public static class ServiceDepositVO {
        @Builder.Default
        private List<String> departments = List.of("20000001A1");
        @Builder.Default
        private String name = "Наименование автотеста1";
        @Builder.Default
        private Segments segment = Segments.INDIVIDUAL;
        @Builder.Default
        private DepositType type = DepositType.NOM_REV;
        @Builder.Default
        private Boolean canWithdrawal = true;
        @Builder.Default
        private Status status = Status.ACTIVE;
        @Builder.Default
        private String url = "url";
        @Builder.Default
        private String addInfo = "Дополнительная информация о депозите";
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class CapitalizationVO {
        @Builder.Default
        private CapitalizationType capitalizationType = CapitalizationType.ANNUAL;
        @Builder.Default
        private String addInfo = "Дополнительная информация о капитализации";
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class MinBalVO {
        @Builder.Default
        private Integer amount = 3;
        @Builder.Default
        private Double rate = 3.56;
        @Builder.Default
        private String addInfo = "Дополнительная информация о неснижаемом остатке";
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class WithDrawalVO {
        @Builder.Default
        private WithdrawalType type = WithdrawalType.WEEK;
        @Builder.Default
        private Boolean partitional = true;
        @Builder.Default
        private String addInfo = "Дополнительная информация о досрочном снятии";
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class ConditionVO {
        @Builder.Default
        private Currency currency = Currency.BYN;
        @Builder.Default
        private Double minSum = 23.4;
        @Builder.Default
        private Double maxSum = 100.00;
        @Builder.Default
        private PeriodType periodType = PeriodType.ANNUAL;
        @Builder.Default
        private Integer periodMin = 1;
        @Builder.Default
        private Integer periodMax = 7;
        @Builder.Default
        private Boolean taxIncluded = true;
        @Builder.Default
        private String addInfo = "Дополнительная информация об условиях депозита";
        @Builder.Default
        private Boolean  canReplenishment = true;
        @Builder.Default
        private PeriodType replenishment_periodType = PeriodType.ANNUAL;
        @Builder.Default
        private Integer replenishment_periodMin = 1;
        @Builder.Default
        private Integer replenishment_periodMax = 4;
        @Builder.Default
        private Double replenishment_rate = 54.3;
        @Builder.Default
        private RateType replenishment_rateType = RateType.FIX;
        @Builder.Default
        private String replenishment_addInfo = "Дополнительная информация о периоде и процентной ставке депозита";
        @Builder.Default
        private String replenishment_formula = "a+b";
        @Builder.Default
        private CondReplenishmentVO condReplenishment = CondReplenishmentVO.builder().build();
        @Builder.Default
        private WithDrawalRateVO withdrawalRate = WithDrawalRateVO.builder().build();
        @Builder.Default
        private IrreducibleBalanceVO irreducibleBalance = IrreducibleBalanceVO.builder().build();

        @Data
        @Builder
        @AllArgsConstructor
        public static class CondReplenishmentVO {
            @Builder.Default
            private Double minSum = 2.7;
            @Builder.Default
            private Double maxSum = 5.4;
            @Builder.Default
            private PeriodType type = PeriodType.QUARTER;
            @Builder.Default
            private Integer periodMin = 1;
            @Builder.Default
            private Integer periodMax = 3;
            @Builder.Default
            private String addInfo = "Дополнительная информация об условиях пополнения депозита";

        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class IrreducibleBalanceVO {
            @Builder.Default
            private Double amount = 2.74;
            @Builder.Default
            private Double rate = 2.00;
            @Builder.Default
            private String addInfo = "Дополнительная информация о неснижаемом остатке";
        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class WithDrawalRateVO {
            @Builder.Default
            private Double rate = 2.00;
            @Builder.Default
            private String rateFormula = "a+b";
            @Builder.Default
            private Integer periodMin = 1;
            @Builder.Default
            private Integer periodMax = 5;
            @Builder.Default
            private PeriodType periodType = PeriodType.MONTH;
            @Builder.Default
            private String addInfo = "Дополнительная информация о неснижаемом остатке";
        }
    }

}
