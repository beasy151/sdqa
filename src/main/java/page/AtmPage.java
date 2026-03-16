package page;

import builder.AtmVO;
import builder.ExchangeVO;
import builder.common.ContactDetailsVO;
import builder.common.LocationVO;
import builder.common.ScheduleVO;
import helpers.directory.atm.AtmAccessibility;
import helpers.directory.atm.AtmService;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import page.common.BasePage;
import page.common.Contacts;
import page.common.Schedule;

import java.util.List;
import java.util.Optional;

public class AtmPage extends BasePage {
    public WebDriver driver;


    public AtmPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public void deleteLast() {
        driver.findElement(By.cssSelector("app-atm-grid app-icon")).click();
        driver.findElement(By.cssSelector("app-atm-grid .red")).click();
        driver.findElement(By.cssSelector("app-confirmation-new-popup .confirm")).click();
    }

    private void atmService(List<AtmService> service) {
        click("ServiceAtmPage.openAtmService");
        selectList("ServiceAtmPage.serviceGrid",service);
    }

    private void accessibility(List<AtmAccessibility> accessibility) {
        click("ServiceAtmPage.openAccessibility");
        selectList("ServiceAtmPage.accessibilityGrid",accessibility);
    }

    private void schedule(ScheduleVO vo) {
        click("ServiceAtmPage.openSchedule");
        new Schedule(driver).fill(vo);
    }

    private void rate(ExchangeVO.ExchangeRateVO vo) {
        click("ServiceAtmPage.openExchange");
        new ExchangePage(driver).rate(vo);
    }

    private void contacts(ContactDetailsVO vo) {
        click("ServiceAtmPage.openContacts");
        new Contacts(driver).fillAtm(vo);
    }

    private void service(AtmVO.ServiceAtmVO vo) {
        Optional.ofNullable(vo.type()).ifPresent(type -> select("ServiceAtmPage.type",type));
        Optional.ofNullable(vo.id()).ifPresent(id -> insert("ServiceAtmPage.id",id));
        Optional.ofNullable(vo.baseCurrency()).ifPresent(currency -> selectCurrency("ServiceAtmPage.baseCurrency",currency));
        Optional.ofNullable(vo.currencies()).ifPresent(currencies -> multiSearchByText("ServiceAtmPage.currencies",currencies));
        Optional.ofNullable(vo.paymentCards()).ifPresent(paymentCards -> multiSearchByText("ServiceAtmPage.paymentCards",paymentCards));
        Optional.ofNullable(vo.atmStatus()).ifPresent(status -> radio("ServiceAtmPage.atmStatus",status.number()));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("ServiceAtmPage.addInfo",text));
    }

    public void location(LocationVO vo) {
        Optional.ofNullable(vo.townName()).ifPresent(town -> insert("LocationPage.town",town));
        Optional.ofNullable(vo.districtName()).ifPresent(district -> insert("LocationPage.district",district));
        Optional.ofNullable(vo.country()).ifPresent(country -> singleSearchByText("LocationPage.country",country));
        Optional.ofNullable(vo.streetName()).ifPresent(street -> insert("LocationPage.street",street));
        Optional.ofNullable(vo.buildingNumber()).ifPresent(building -> insert("LocationPage.building",building));
        Optional.ofNullable(vo.department()).ifPresent(department -> insert("LocationPage.department",department));
        Optional.ofNullable(vo.postCode()).ifPresent(postCode -> insert("LocationPage.postCode",postCode));
        Optional.ofNullable(vo.countrySubDivision()).ifPresent(countrySubDivision -> insert("LocationPage.countrySubDivision",countrySubDivision));
        Optional.ofNullable(vo.addressLine()).ifPresent(addressLine -> insert("LocationPage.addressLine",addressLine));
        Optional.ofNullable(vo.latitude()).ifPresent(latitude -> insert("LocationPage.latitude",latitude));
        Optional.ofNullable(vo.longitude()).ifPresent(longitude -> insert("LocationPage.longitude",longitude));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("LocationPage.addInfo",addInfo));
    }



    @Step("Создаем ATM")
    public void createAtm(AtmVO vo) {
        createService();
        Optional.ofNullable(vo.service()).ifPresent(this::service);
        Optional.ofNullable(vo.location()).ifPresent(this::location);
        Optional.ofNullable(vo.atmService()).ifPresent(this::atmService);
        Optional.ofNullable(vo.schedule()).ifPresent(this::schedule);
        Optional.ofNullable(vo.accessibility()).ifPresent(this::accessibility);
        Optional.ofNullable(vo.exchangeRate()).ifPresent(this::rate);
        Optional.ofNullable(vo.contacts()).ifPresent(this::contacts);
        save();
    }
}

