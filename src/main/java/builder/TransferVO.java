package builder;


import builder.common.ContactDetailsVO;
import builder.common.ScheduleVO;
import helpers.directory.common.*;
import helpers.directory.loan.AdditionalServices;
import helpers.directory.transfer.ChargeBearer;
import helpers.directory.transfer.Country;
import helpers.directory.transfer.TransferSystem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class TransferVO {
    @Builder.Default
    private ServiceTransferVO serviceTransfer = ServiceTransferVO.builder().build();
    @Builder.Default
    private TransferTermVO transferTerm = TransferTermVO.builder().build();
    @Builder.Default
    private ScheduleVO schedule = ScheduleVO.builder().build();
    @Builder.Default
    private ContactDetailsVO contactDetail = ContactDetailsVO.builder().build();

    @Data
    @Builder
    @AllArgsConstructor
    public static class ServiceTransferVO {
        @Builder.Default
        private List<String> departments = List.of("20000001A1");
        @Builder.Default
        private String transferName = "Aвтотест для услуги";
        @Builder.Default
        private Segments segment = Segments.INDIVIDUAL;
        @Builder.Default
        private TransferSystem system = TransferSystem.SWIFT;
        @Builder.Default
        private String service = "Сервис";
        @Builder.Default
        private Boolean canRecieve = true;
        @Builder.Default
        private Status status = Status.ACTIVE;
        @Builder.Default
        private String url = "url";
        @Builder.Default
        private String addInfo = "Дополнительная информация";
        @Builder.Default
        private AdditionalServiceVO additionalService = AdditionalServiceVO.builder().build();
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class AdditionalServiceVO {
        @Builder.Default
        private String additionalService = "Дополнительная услуга по переводу";
        @Builder.Default
        private Currency additionalServiceCurrency = Currency.BYN;
        @Builder.Default
        private Double additionalServiceAmount = 32.75;
        @Builder.Default
        private String addInfo = "Дополнительная информация по услуге по переводу";

    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class TransferTermVO {
        @Builder.Default
        private Currency currency = Currency.BYN;
        @Builder.Default
        private List<Currency> issueCurrency = List.of(Currency.BYN);
        @Builder.Default
        private List<Country> countryDestination = List.of(Country.AE);
        @Builder.Default
        private Integer transferPeriod = 3;
        @Builder.Default
        private TimePeriodType timePeriod = TimePeriodType.DAY;
        @Builder.Default
        private Double amountMin = 1.0;
        @Builder.Default
        private Double amountMax = 10.0;
        @Builder.Default
        private TransferLimitsVO limit = TransferLimitsVO.builder().build();
        @Builder.Default
        private FeeTermTransferVO feeTermTransfer = FeeTermTransferVO.builder().build();

        @Data
        @Builder
        @AllArgsConstructor
        public static class FeeTermTransferVO {

            @Builder.Default
            private Double amountMin  = 1.00;
            @Builder.Default
            private Double amountMax = 2.01;
            @Builder.Default
            private String addInfo = "Дополнительная информация";
            @Builder.Default
            private FeeRateTransferVO feeRateTransfer = FeeRateTransferVO.builder().build();


            @Data
            @Builder
            @AllArgsConstructor
            public static class FeeRateTransferVO {
                @Builder.Default
                private Currency feeAmountCurrency = Currency.BYN;
                @Builder.Default
                private Double feeRate = 3.45;
                @Builder.Default
                private Double feeAmountMin = 3.45;
                @Builder.Default
                private Double feeAmountMax = 3.45;
                @Builder.Default
                private Currency extraFeeCurrency = Currency.BYN;
                @Builder.Default
                private Double extraFeeAmount = 32.57;
                @Builder.Default
                private ChargeBearer chargeBearer = ChargeBearer.DEBT;
                @Builder.Default
                private String transferMethod = "Способ отправки перевода";
            }

        }

        @Data
        @Builder
        @AllArgsConstructor
        public static class TransferLimitsVO {
            @Builder.Default
            private String limitName = "Наименование лимита";
            @Builder.Default
            private Integer period = 5;
            @Builder.Default
            private PeriodType periodType = PeriodType.MONTH;
            @Builder.Default
            private Double amountMax = 35.00;
            @Builder.Default
            private String addInfo = "Дополнительная информация";

        }

    }

}
