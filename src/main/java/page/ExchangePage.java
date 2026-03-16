package page;

import builder.ExchangeVO;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import page.common.BasePage;

import java.util.Optional;

public class ExchangePage extends BasePage {
    public WebDriver driver;
    Logger logger = Logger.getLogger(ExchangePage.class);


    public ExchangePage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }


    private void service(ExchangeVO.ServiceExchangeVO vo) {
        Optional.ofNullable(vo.departments()).ifPresent(this::addDepartments);
        Optional.ofNullable(vo.name()).ifPresent(name -> insert("ServiceExchangePage.exchangeName",name));
        Optional.ofNullable(vo.segment()).ifPresent(segment -> select("ServiceInfoPage.segment",segment));
        Optional.ofNullable(vo.status()).ifPresent(status -> radio("ServiceInfoPage.status",status.number()));
        Optional.ofNullable(vo.url()).ifPresent(site -> insert("ServiceInfoPage.url",site));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("ServiceInfoPage.addInfo",addInfo));
    }

    @Step("Заполняем блок информации о курсе")
    public void rate(ExchangeVO.ExchangeRateVO vo) {
        Optional.ofNullable(vo.type()).ifPresent(exchangeType -> select("ExchangeRatePage.exchangeType",exchangeType));
        Optional.ofNullable(vo.direction()).ifPresent(exchangeDirection -> select("ExchangeRatePage.direction",exchangeDirection));
        Optional.ofNullable(vo.source()).ifPresent(currency -> selectCurrency("ExchangeRatePage.sourceCurrency",currency));
        Optional.ofNullable(vo.target()).ifPresent(currency -> selectCurrency("ExchangeRatePage.targetCurrency",currency));
        Optional.ofNullable(vo.scale()).ifPresent(scale -> insert("ExchangeRatePage.scaleCurrency",scale));
        Optional.ofNullable(vo.rate()).ifPresent(rate -> insert("ExchangeRatePage.exchangeRate",rate));
        Optional.ofNullable(vo.amountMin()).ifPresent(amountMin -> insert("ExchangeRatePage.amountMin",amountMin));
        Optional.ofNullable(vo.amountMax()).ifPresent(amountMax -> insert("ExchangeRatePage.amountMax",amountMax));
        Optional.ofNullable(vo.date()).ifPresent(date -> insertDate("ExchangeRatePage.updatedDateTime",date));
        Optional.ofNullable(vo.time()).ifPresent(time -> insertTime("ExchangeRatePage.updatedTime",time));
        logger.info("Создаем курс обмена валют");
    }

    @Step("Начинаем создание курса валюты")
    public void createExchange(ExchangeVO vo) {
        createService();
        service(vo.service());
        rate(vo.rate());
        save();
    }
}
