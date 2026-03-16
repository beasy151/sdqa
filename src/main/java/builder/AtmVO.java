package builder;

import builder.common.ContactDetailsVO;
import builder.common.LocationVO;
import builder.ExchangeVO.*;
import builder.common.ScheduleVO;
import helpers.directory.atm.AtmAccessibility;
import helpers.directory.atm.AtmService;
import helpers.directory.atm.AtmStatus;
import helpers.directory.atm.AtmType;
import helpers.directory.card.PaymentCardSystem;
import helpers.directory.common.Currency;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

import static factory.common.ContactDetailsFactory.ATM_FULL;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class AtmVO {
    @Builder.Default
    private ServiceAtmVO service = ServiceAtmVO.builder().build();
    @Builder.Default
    private LocationVO location = LocationVO.builder().build();
    @Builder.Default
    private List<AtmService> atmService = List.of(AtmService.BAL,AtmService.CASH,AtmService.MIN_STAT);
    @Builder.Default
    private ScheduleVO schedule = ScheduleVO.builder().build();
    @Builder.Default
    private List<AtmAccessibility> accessibility = List.of(AtmAccessibility.BRAILLE);
    @Builder.Default
    private ExchangeRateVO exchangeRate = ExchangeRateVO.builder().build();
    @Builder.Default
    private ContactDetailsVO contacts = ATM_FULL;

    @Data
    @Builder
    @AllArgsConstructor
    public static class ServiceAtmVO {
        @Builder.Default
        private AtmType type = AtmType.ATM;
        @Builder.Default
        private String id = "AUTOTEST_125";
        @Builder.Default
        private Currency baseCurrency = Currency.BYN;
        @Builder.Default
        private List<Currency> currencies = List.of(Currency.BYN); //,Currency.USD
        @Builder.Default
        private List<PaymentCardSystem> paymentCards = List.of(PaymentCardSystem.VISA,PaymentCardSystem.MASTERCARD);
        @Builder.Default
        private List<AtmService> services = List.of(AtmService.CASH,AtmService.BAL);
        @Builder.Default
        private String phoneNumber = "+375298520145";
        @Builder.Default
        private String contacts = "Дополнительные контактные данные";
        @Builder.Default
        private AtmStatus atmStatus = AtmStatus.ON;
        @Builder.Default
        private List<AtmAccessibility> availableHelpers = List.of(AtmAccessibility.BRAILLE, AtmAccessibility.EXT_RAMP);
        @Builder.Default
        private String addInfo = "Дополнительная информация об ATM";
    }
}
