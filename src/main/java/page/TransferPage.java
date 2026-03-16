package page;

import builder.TransferVO;
import builder.common.ContactDetailsVO;
import builder.common.ScheduleVO;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import page.common.*;

import java.util.Optional;

public class TransferPage extends BasePage {
    public WebDriver driver;

    public TransferPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private void additionalServices(TransferVO.AdditionalServiceVO vo) {
        click("ServiceTransferPage.transferServices");
        Optional.ofNullable(vo.additionalService()).ifPresent(service -> insert("ServiceTransferPage.additional.name",service));
        Optional.ofNullable(vo.additionalServiceCurrency()).ifPresent(currency -> selectCurrency("ServiceTransferPage.additional.currency",currency));
        Optional.ofNullable(vo.additionalServiceAmount()).ifPresent(amount -> insert("ServiceTransferPage.additional.amount",amount));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("ServiceTransferPage.additional.addInfo",text));
    }

    @Step("Заполняем блок 'Общая информация' для трансфера")
    private void service(TransferVO.ServiceTransferVO vo) {
        Optional.ofNullable(vo.departments()).ifPresent(this::addDepartments);
        Optional.ofNullable(vo.transferName()).ifPresent(name -> insert("ServiceTransferPage.transferName",name));
        Optional.ofNullable(vo.segment()).ifPresent(segment -> select("ServiceInfoPage.segment",segment));
        Optional.ofNullable(vo.system()).ifPresent(system -> select("ServiceTransferPage.transferSystem",system));
        Optional.ofNullable(vo.canRecieve()).ifPresent(value -> radio("ServiceTransferPage.canReceive",value ? 1 : 2));
        Optional.ofNullable(vo.status()).ifPresent(status -> radio("ServiceInfoPage.status",status.number()));
        Optional.ofNullable(vo.url()).ifPresent(url -> insert("ServiceInfoPage.url",url));
        Optional.ofNullable(vo.additionalService()).ifPresent(this::additionalServices);
        //Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("",text));
    }

    @Step("Заполняем блок 'Общая информация' для трансфера")
    private void contacts(ContactDetailsVO vo) {
        click("ServiceTransferPage.openContactBlock");
        new Contacts(driver).fill(vo);
    }

    private void feeTermTransfer(TransferVO.TransferTermVO.FeeTermTransferVO vo) {
        click("TransferTermPage.openFeeTerm");
        new Popups(driver).feeTermTransfer(vo);
    }

    private void transferLimits(TransferVO.TransferTermVO.TransferLimitsVO vo) {
        click("TransferTermPage.openLimit");
        new Popups(driver).transferLimits(vo);
    }

    @Step("Заполняем блок 'Условия' для трансфера")
    private void terms(TransferVO.TransferTermVO vo) {
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("TransferTermPage.currency",currency));
        Optional.ofNullable(vo.countryDestination()).ifPresent(country -> multiSearchByText("TransferTermPage.country",country));
        Optional.ofNullable(vo.issueCurrency()).ifPresent(currencies -> multiSearchByText("TransferTermPage.issueCurrency",currencies));
        Optional.ofNullable(vo.transferPeriod()).ifPresent(period -> insert("TransferTermPage.period",period));
        Optional.ofNullable(vo.timePeriod()).ifPresent(period -> select("TransferTermPage.periodType",period));
        Optional.ofNullable(vo.amountMin()).ifPresent(amount -> insert("TransferTermPage.amountMin",amount));
        Optional.ofNullable(vo.amountMax()).ifPresent(amount -> insert("TransferTermPage.amountMax",amount));
        Optional.ofNullable(vo.limit()).ifPresent(this::transferLimits);
        Optional.ofNullable(vo.feeTermTransfer()).ifPresent(this::feeTermTransfer);
    }

    @Step("Заполняем блок 'Режим работы' ")
    private void schedule(ScheduleVO vo) {
        click("SchedulePage.open");
        new Schedule(driver).fill(vo);
    }



    @Step("Начинаем создание Перевода")
    public void createTransfer(TransferVO vo) {
        createService();
        Optional.ofNullable(vo.serviceTransfer()).ifPresent(this::service);
        Optional.ofNullable(vo.transferTerm()).ifPresent(this::terms);
        Optional.ofNullable(vo.schedule()).ifPresent(this::schedule);
        Optional.ofNullable(vo.contactDetail()).ifPresent(this::contacts);
        save();
    }
}
