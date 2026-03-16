package builder;

import helpers.directory.common.Currency;
import helpers.directory.common.Segments;
import helpers.directory.common.Status;
import helpers.directory.jewel.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class JewelVO {
    private ServiceJewelVO serviceJewel;
    @Builder.Default
    private MetalVO metal = null;
    @Builder.Default
    private CoinVO coin = null;
    @Builder.Default
    private StoneVO stone = null;
    @Builder.Default
    private MetalAccountVO metalAccount = null;

    @Data
    @Builder
    @Accessors(fluent = true,chain = true)
    @AllArgsConstructor
    public static class ServiceJewelVO {
        @Builder.Default
        private List<String> departments = List.of("20000001A1");
        @Builder.Default
        private String name = "Автотест для услуги";
        @Builder.Default
        private Segments segment = Segments.INDIVIDUAL;
        @Builder.Default
        private Status status = Status.ACTIVE;
        @Builder.Default
        private String url = "url";
        @Builder.Default
        private String addInfo = "Дополнительная информация о драгоценности";
        private JewelType jewelType;
    }

    @Data
    @Builder
    @Accessors(fluent = true,chain = true)
    @AllArgsConstructor
    public static class StoneVO {
        @Builder.Default
        private JewelMaterial material = JewelMaterial.DIAMOND;
        @Builder.Default
        private Double sellingPrice = 35.0;
        @Builder.Default
        private Currency currency = Currency.BYN;
        @Builder.Default
        private Double weight = 10.5;
        @Builder.Default
        private String photoImage = "http://linkPhoto.by";
        @Builder.Default
        private String certificate = "92385_3";
        @Builder.Default
        private StoneQuality quality = StoneQuality.GOOD;
        @Builder.Default
        private StoneClarity clarity = StoneClarity.FL;
        @Builder.Default
        private StoneColor color = StoneColor.GREEN;
        @Builder.Default
        private StoneShape shape = StoneShape.MARQUIS;
    }

    @Data
    @Builder
    @Accessors(fluent = true,chain = true)
    @AllArgsConstructor
    public static class MetalVO {
        @Builder.Default
        private JewelMaterial material = JewelMaterial.SILVER;
        @Builder.Default
        private Double nominal = 100.0;
        @Builder.Default
        private Double fineless = 999.5;
        @Builder.Default
        private Double purchasePrice = 41.0;
        @Builder.Default
        private Double sellingPrice = 30.5;
        @Builder.Default
        private Currency currency = Currency.BYN;
    }

    @Data
    @Builder
    @Accessors(fluent = true,chain = true)
    @AllArgsConstructor
    public static class MetalAccountVO {
        @Builder.Default
        private JewelMaterial material = JewelMaterial.GOLD;
        @Builder.Default
        private Double weightInteal = 3.1;
        @Builder.Default
        private Double weightSubsequent = 105.8;
        @Builder.Default
        private Double purchasePrice = 14.6;
        @Builder.Default
        private Double sellingPrice = 28.9;
        @Builder.Default
        private Currency currency = Currency.BYN;
        @Builder.Default
        private String addInfo = "Дополнительная информация о металлическом счете";
    }

    @Data
    @Builder
    @Accessors(fluent = true,chain = true)
    @AllArgsConstructor
    public static class CoinVO {
        @Builder.Default
        private String name = "Наименование монеты для автотестов";
        @Builder.Default
        private Integer nominal = 10;
        @Builder.Default
        private String coinStamping = "Хорошее качество";
        @Builder.Default
        private String coinSeries = "20070";
        @Builder.Default
        private String coinSet = "Полный комплект";
        @Builder.Default
        private Double sellingPrice = 53.5;
        @Builder.Default
        private Currency currency = Currency.BYN;
        @Builder.Default
        private String photoImageObserve = "http://observe.com";
        @Builder.Default
        private String photoImageReverse = "http://reverse.com";
        @Builder.Default
        private Boolean havePack = true;
        @Builder.Default
        private String addInfo = "Дополнительная информация о монете";
        @Builder.Default
        private CoinMaterialVO coinMaterial = CoinMaterialVO.builder().build();

        @Data
        @Builder
        @AllArgsConstructor
        public static class CoinMaterialVO {
            @Builder.Default
            private JewelMaterial coinMaterialName = JewelMaterial.GOLD;
            @Builder.Default
            private Double coinMaterialFineness = 99.8;
            @Builder.Default
            private String coinMaterialCustom = "Произвольный материал";
            @Builder.Default
            private String coinMaterialAddInfo = "Дополнительная информация о материале монеты";
        }
    }
}
