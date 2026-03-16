package page.common;

import builder.common.BankPartnerVO;
import helpers.Locators;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Optional;

public class Partners extends BasePage {
    public WebDriver driver;

    public Partners(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }


    private void partnerRate(BankPartnerVO.PartnerVO.PartnerRateVO vo) {
        click("PartnersBlockPage.partnerRateButton");
        Optional.ofNullable(vo.partnerRate()).ifPresent(rate -> insert("PartnersBlockPage.rate",rate));
        Optional.ofNullable(vo.minSum()).ifPresent(minSum -> insert("PartnersBlockPage.minSum",minSum));
        Optional.ofNullable(vo.maxSum()).ifPresent(maxSum -> insert("PartnersBlockPage.maxSum",maxSum));
    }

    private void partner(BankPartnerVO.PartnerVO vo) {
        Optional.ofNullable(vo.partnerName()).ifPresent(name -> insert("PartnersBlockPage.partnerName",name));
        Optional.ofNullable(vo.partnerStatus()).ifPresent(status -> select("PartnersBlockPage.partnerCategory",status));
        Optional.ofNullable(vo.partnerUnn()).ifPresent(uin -> insert("PartnersBlockPage.uin",uin));
        Optional.ofNullable(vo.partnerRates()).ifPresent(this::partnerRate);
    }

    public void fill(Integer number, BankPartnerVO vo) {
        String prefix;
        if (number == 1) {
            prefix = "//app-cards-cashback//app-cards-partners";
        } else if (number == 2) {
            prefix = "//app-cards-loyalty-program//app-cards-partners";
        } else if (number == 3) {
            prefix = "//app-partners";
        } else {
            prefix = null;
        }

        Optional.ofNullable(vo.partnerCategory()).ifPresent(partnerCategory -> driver.findElement(By.xpath(String.format("%s %s",prefix, Locators.getSelector("PartnersBlockPage.categoryName")))).sendKeys(partnerCategory));
        Optional.ofNullable(vo.mcc()).ifPresent(mcc -> driver.findElement(By.xpath(String.format("%s %s",prefix, Locators.getSelector("PartnersBlockPage.mcc")))).sendKeys(mcc));
        Optional.ofNullable(vo.mccRate()).ifPresent(mccRate -> driver.findElement(By.xpath(String.format("%s %s",prefix, Locators.getSelector("PartnersBlockPage.mccRate")))).sendKeys(Double.toString(mccRate)));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("PartnersBlockPage.addInfo",prefix,addInfo));
        Optional.ofNullable(vo.partner()).ifPresent(partner -> {
            if (number == 3) {
                click("PartnersBlockPage.partnerLoanButton");
                partner(partner);
            } else {
                click("PartnersBlockPage.partnerButton");
                partner(partner);
                click("BasePage.savePopup");
            }
        });

    }
}
