package builder.common;

import helpers.directory.common.PartnerStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class BankPartnerVO {
    @Builder.Default
    private String partnerCategory = "Категория партнера";
    @Builder.Default
    private String mcc = "9325";
    @Builder.Default
    private Double mccRate = 4.5;
    @Builder.Default
    private String addInfo = "Дополнительная информация о партнере";
    @Builder.Default
    private PartnerVO partner = PartnerVO.builder().build();

    @Data
    @Builder
    @AllArgsConstructor
    public static class PartnerVO {
        @Builder.Default
        private String partnerName = "Наименование партнера";
        @Builder.Default
        private PartnerStatus partnerStatus = PartnerStatus.INI;
        @Builder.Default
        private String partnerUnn = "159752406";
        @Builder.Default
        private PartnerRateVO partnerRates = PartnerRateVO.builder().build();

        @Data
        @Builder
        @AllArgsConstructor
        public static class PartnerRateVO {
            @Builder.Default
            private Double partnerRate = 3.45;
            @Builder.Default
            private Double minSum = 1.00;
            @Builder.Default
            private Double maxSum = 99.00;
        }
    }
}

