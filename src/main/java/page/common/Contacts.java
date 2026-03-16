package page.common;

import builder.common.ContactDetailsVO;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

import java.util.Optional;

public class Contacts extends BasePage {
    public WebDriver driver;


    public Contacts(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }


    @Step("Заполняем блок 'Контактные данные' ")
    public void fill(ContactDetailsVO vo) {
        Optional.ofNullable(vo.position()).ifPresent(name -> insert("ContactsPage.name",name));
        Optional.ofNullable(vo.phoneNumber()).ifPresent(phone -> insert("ContactsPage.phoneNumber",phone));
        Optional.ofNullable(vo.mobileNumber()).ifPresent(phone -> insert("ContactsPage.mobileNumber",phone));
        Optional.ofNullable(vo.faxNumber()).ifPresent(phone -> insert("ContactsPage.faxNumber",phone));
        Optional.ofNullable(vo.emailAddress()).ifPresent(email -> insert("ContactsPage.email",email));
        Optional.ofNullable(vo.socialNetworks()).ifPresent(social -> {
            click("ContactsPage.socialsButton");
            new Popups(driver).socials(social);
        });
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insert("ContactsPage.addInfo",text));
    }

    public void fillAtm(ContactDetailsVO vo) {
        Optional.ofNullable(vo.phoneNumber()).ifPresent(phone -> insert("ContactsPage.atmPhoneNumber",phone));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("ContactsPage.atmAddInfo",text));
    }

}
