package factory;

import builder.AtmVO;
import builder.AtmVO.*;
import builder.common.LocationVO;
import builder.common.ScheduleVO;
import factory.common.LocationFactory;
import factory.common.ScheduleFactory;

public class AtmFactory {
    public final static ServiceAtmVO FULL_SERVICE = AtmVO.ServiceAtmVO.builder().build();

    public final static AtmVO FULL = AtmVO.builder()
            .service(AtmFactory.FULL_SERVICE)
            .location(LocationFactory.FULL)
            .schedule(ScheduleFactory.FULL)
            .exchangeRate(ExchangeFactory.DEFAULT_RATE)
            .build();

    public final static AtmVO ONLY_REQUIRED = AtmVO.builder()
            .service(AtmVO.ServiceAtmVO.builder()
                    .phoneNumber(null)
                    .contacts(null)
                    .availableHelpers(null)
                    .addInfo(null)
                    .build())
            .location(LocationVO.builder()
                    .streetName(null)
                    .buildingNumber(null)
                    .department(null)
                    .postCode(null)
                    .countrySubDivision(null)
                    .longitude(null)
                    .latitude(null)
                    .addInfo(null)
                    .build())
            .schedule(ScheduleVO.builder()
                    .addInfo(null)
                    .standardMode(null)
                    .nonStandardMode(null).build())
            .exchangeRate(ExchangeFactory.ONLY_REQUIRED_RATE)
            .build();

    public final static AtmVO ONLY_LOCATION = AtmVO.builder()
            .service(ServiceAtmVO.builder().id("AUTOTEST_ONLY_LOCATION").build())
            .location(LocationVO.builder().build())
            .schedule(null)
            .exchangeRate(null)
            .build();

    public final static AtmVO WITHOUT_TYPE = AtmVO.builder()
            .service(ServiceAtmVO.builder().type(null).build())
            .location(LocationFactory.FULL)
            .schedule(ScheduleFactory.FULL)
            .exchangeRate(ExchangeFactory.DEFAULT_RATE)
            .build();

    public final static AtmVO WITHOUT_ID = AtmVO.builder()
            .service(ServiceAtmVO.builder().id(null).build())
            .location(LocationFactory.FULL)
            .schedule(ScheduleFactory.FULL)
            .exchangeRate(ExchangeFactory.DEFAULT_RATE)
            .build();

    public final static AtmVO WITHOUT_CURRENCY = AtmVO.builder()
            .service(ServiceAtmVO.builder().baseCurrency(null).build())
            .location(LocationFactory.FULL)
            .schedule(ScheduleFactory.FULL)
            .exchangeRate(ExchangeFactory.DEFAULT_RATE)
            .build();

    public final static AtmVO WITHOUT_CURRENCIES = AtmVO.builder()
            .service(ServiceAtmVO.builder().currencies(null).build())
            .location(LocationFactory.FULL)
            .schedule(ScheduleFactory.FULL)
            .exchangeRate(ExchangeFactory.DEFAULT_RATE)
            .build();

    public final static AtmVO WITHOUT_PAYMENT = AtmVO.builder()
            .service(ServiceAtmVO.builder().paymentCards(null).build())
            .location(LocationFactory.FULL)
            .schedule(ScheduleFactory.FULL)
            .exchangeRate(ExchangeFactory.DEFAULT_RATE)
            .build();

    public final static AtmVO WITHOUT_SERVICES = AtmVO.builder()
            .service(ServiceAtmVO.builder().services(null).build())
            .location(LocationFactory.FULL)
            .schedule(ScheduleFactory.FULL)
            .exchangeRate(ExchangeFactory.DEFAULT_RATE)
            .build();

    public final static AtmVO WITHOUT_STATUS = AtmVO.builder()
            .service(ServiceAtmVO.builder().atmStatus(null).build())
            .location(LocationFactory.FULL)
            .schedule(ScheduleFactory.FULL)
            .exchangeRate(ExchangeFactory.DEFAULT_RATE)
            .build();
}
