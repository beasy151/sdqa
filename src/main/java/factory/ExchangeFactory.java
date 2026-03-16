package factory;

import builder.ExchangeVO;
import builder.FilterVO;
import builder.ExchangeVO.ServiceExchangeVO;
import builder.ExchangeVO.*;

public class ExchangeFactory {
    public static final ServiceExchangeVO DEFAULT_SERVICE = ServiceExchangeVO.builder().build();

    public static final ExchangeRateVO DEFAULT_RATE = ExchangeRateVO.builder().build();

    public static final ServiceExchangeVO ONLY_REQUIRED_SERVICE = ServiceExchangeVO.builder()
            .url(null)
            .addInfo(null)
            .build();

    public static final ExchangeVO DEFAULT = ExchangeVO.builder().build();

    public static final ExchangeVO ONLY_REQUIRED = ExchangeVO.builder()
            .service(ServiceExchangeVO.builder()
                    .name("Автоест для обмена валют с только обязательными полями")
                    .url(null)
                    .addInfo(null).build())
            .rate(ExchangeRateVO.builder()
                    .amountMin(null)

                    .amountMax(null)
                    .time(null).build())
            .build();

    public static final ExchangeRateVO ONLY_REQUIRED_RATE = ExchangeRateVO.builder()
            .amountMin(null)
            .amountMax(null)
            .time(null)
            .build();

    public static final ExchangeRateVO WITHOUT_TYPE = ExchangeRateVO.builder()
            .type(null)
            .build();

    public static final ExchangeRateVO WITHOUT_DIRECTION = ExchangeRateVO.builder()
            .direction(null)
            .build();

    public static final ExchangeRateVO WITHOUT_SOURCE_CURRENCY = ExchangeRateVO.builder()
            .source(null)
            .build();

    public static final ExchangeRateVO WITHOUT_TARGET_CURRENCY = ExchangeRateVO.builder()
            .target(null)
            .build();

    public static final ExchangeRateVO WITHOUT_SCALE = ExchangeRateVO.builder()
            .scale(null)
            .build();

    public static final ExchangeRateVO WITHOUT_RATE = ExchangeRateVO.builder()
            .rate(null)
            .build();

    public static final ExchangeRateVO MIN_MORE_MAX = ExchangeRateVO.builder()
            .amountMin(105.0)
            .amountMax(100.0)
            .build();

    public static final FilterVO EXCHANGE_81156 = FilterVO.builder()
            .id(81156)
            .name("Автоест для обмена валют с только обязательными полями")
            .build();

}
