package page;

import builder.DepartmentVO;
import builder.common.ContactDetailsVO;
import builder.common.ScheduleVO;
import helpers.directory.atm.AtmAccessibility;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import page.common.BasePage;
import page.common.Schedule;
import page.common.Popups;

import java.util.List;
import java.util.Optional;

public class DepartmentPage extends BasePage {
    public WebDriver driver;


    public DepartmentPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private void fillAccessibility(List<AtmAccessibility> accessibility) {
        click("ServiceDepartments.openAccessibility");
        selectList("ServiceDepartments.accessibilityGrid",accessibility);
    }

    @Step("Заполняем блок 'Подразделение' ")
    private void service(DepartmentVO.ServiceDepartmentVO vo) {
        Optional.ofNullable(vo.name()).ifPresent(name -> insert("ServiceDepartments.name",name));
        Optional.ofNullable(vo.id()).ifPresent(id -> insert("ServiceDepartments.id",id));
        Optional.ofNullable(vo.wifi()).ifPresent(value -> radio("ServiceDepartments.wifi",value ? 1 : 2));
        Optional.ofNullable(vo.eQueue()).ifPresent(value -> radio("ServiceDepartments.queue",value ? 1 : 2));
        Optional.ofNullable(vo.status()).ifPresent(value -> radio("ServiceInfoPage.status",value.number()));
    }

    private void contacts(ContactDetailsVO vo) {
        click("DepartmentInfoPage.openContacts");
        Optional.ofNullable(vo.position()).ifPresent(name -> insert("DepartmentContactsPage.name",name));
        Optional.ofNullable(vo.phoneNumber()).ifPresent(phone -> insert("DepartmentContactsPage.phoneNumber",phone));
        Optional.ofNullable(vo.mobileNumber()).ifPresent(phone -> insert("DepartmentContactsPage.mobileNumber",phone));
        Optional.ofNullable(vo.faxNumber()).ifPresent(phone -> insert("DepartmentContactsPage.faxNumber",phone));
        Optional.ofNullable(vo.emailAddress()).ifPresent(email -> insert("DepartmentContactsPage.email",email));
        Optional.ofNullable(vo.socialNetworks()).ifPresent(social -> {
            click("DepartmentContactsPage.socialsButton");
            new Popups(driver).socials(social);
        });
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insert("DepartmentContactsPage.addInfo",text));
    }

    private void schedule(ScheduleVO vo) {
        click("DepartmentInfoPage.openSchedule");
        new Schedule(driver).fill(vo);
    }

    @Step("Заполняем блок 'Информация' о подразделении ")
    private void info(DepartmentVO.DepartmentInfoVO vo) {
        click("DepartmentInfoPage.openInfo");
        Optional.ofNullable(vo.segment()).ifPresent(segment -> select("DepartmentInfoPage.segment",segment));
        Optional.ofNullable(vo.schedule()).ifPresent(this::schedule);
        Optional.ofNullable(vo.contact()).ifPresent(this::contacts);
    }

    @Step("Создаем Подразделение")
    public void createDepartment(DepartmentVO vo) {
        createService();
        Optional.ofNullable(vo.service()).ifPresent(this::service);
        Optional.ofNullable(vo.location()).ifPresent(locationVO -> new AtmPage(driver).location(locationVO));
        Optional.ofNullable(vo.accessibility()).ifPresent(this::fillAccessibility);
        Optional.ofNullable(vo.info()).ifPresent(this::info);
        save();
    }
}
