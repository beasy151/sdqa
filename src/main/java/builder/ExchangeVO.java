package builder;

import helpers.directory.common.Currency;
import helpers.directory.common.Segments;
import helpers.directory.common.Status;
import helpers.directory.currency.ExchangeDirection;
import helpers.directory.currency.ExchangeType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class ExchangeVO {
    @Builder.Default
    private ServiceExchangeVO service = ServiceExchangeVO.builder().build();
    @Builder.Default
    private ExchangeRateVO rate = ExchangeRateVO.builder().build();


    @Data
    @Builder
    @Accessors(fluent = true,chain = true)
    @AllArgsConstructor
    public static class ExchangeRateVO{
        @Builder.Default
        private ExchangeType type = ExchangeType.ATM;
        @Builder.Default
        private ExchangeDirection direction = ExchangeDirection.SELL;
        @Builder.Default
        private Currency source = Currency.BYN;
        @Builder.Default
        private Currency target = Currency.USD;
        @Builder.Default
        private Integer scale = 1;
        @Builder.Default
        private Double rate = 3.32;
        @Builder.Default
        private Double amountMin = 0.00;
        @Builder.Default
        private Double amountMax = 10000.00;
        @Builder.Default
        private LocalDate date = LocalDate.now();
        @Builder.Default
        private LocalTime time = LocalTime.of(0,3);
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class ServiceExchangeVO {
        @Builder.Default
        private List<String> departments = List.of("20000001A1"); // 20000001A1","1000000220  50010810
        @Builder.Default
        private String name = "Автотест для услуги";
        @Builder.Default
        private Segments segment = Segments.INDIVIDUAL;
        @Builder.Default
        private Status status = Status.ACTIVE;
        @Builder.Default
        private String url = "url";
        @Builder.Default
        private String addInfo = "Дополнительная информация об курсе обмена валют";
    }
}


