package page;


import builder.JewelVO;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import page.common.BasePage;

import java.util.Optional;

public class JewelPage extends BasePage {
    public WebDriver driver;
    Logger logger = Logger.getLogger(ExchangePage.class);



    public JewelPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    @Step("Заполняем блок 'Общая информация' по драгоценности")
    private void service(JewelVO.ServiceJewelVO vo) {
        Optional.ofNullable(vo.departments()).ifPresent(this::addDepartments);
        Optional.ofNullable(vo.name()).ifPresent(name -> insert("ServiceJewelPage.jewelName",name));
        Optional.ofNullable(vo.jewelType()).ifPresent(type -> radio("ServiceJewelPage.jewelType",type.number()));
        Optional.ofNullable(vo.segment()).ifPresent(segment -> select("ServiceInfoPage.segment",segment));
        Optional.ofNullable(vo.status()).ifPresent(status -> radio("ServiceInfoPage.status",status.number()));
        Optional.ofNullable(vo.url()).ifPresent(site -> insert("ServiceInfoPage.url",site));
        //Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("ServiceInfoPage.addInfo",addInfo));
        logger.info("Создаем курс обмена валют");
    }

    @Step("Заполняем блок информации о металлическом счете")
    private void metalAccount(JewelVO.MetalAccountVO vo) {
        Optional.ofNullable(vo.material()).ifPresent(material -> select("MetalAccountBlockPage.accountMaterial",material));
        Optional.ofNullable(vo.weightInteal()).ifPresent(weight -> insert("MetalAccountBlockPage.weightInteal",weight));
        Optional.ofNullable(vo.weightSubsequent()).ifPresent(weight -> insert("MetalAccountBlockPage.weightSubsequent",weight));
        Optional.ofNullable(vo.purchasePrice()).ifPresent(purchase -> insert("MetalAccountBlockPage.purchasePrice",purchase));
        Optional.ofNullable(vo.sellingPrice()).ifPresent(selling -> insert("MetalAccountBlockPage.sellingPrice",selling));
        Optional.ofNullable(vo.currency()).ifPresent(currencies -> selectCurrency("MetalAccountBlockPage.currency",currencies));
        Optional.ofNullable(vo.addInfo()).ifPresent(add -> insertAddInfo("MetalAccountBlockPage.addInfo",add));
    }

    @Step("Заполняем блок информации о металле")
    private void metal(JewelVO.MetalVO vo) {
        Optional.ofNullable(vo.material()).ifPresent(material -> select("MetalBlockPage.metalMaterial",material));
        Optional.ofNullable(vo.nominal()).ifPresent(nominal -> insert("MetalBlockPage.nominal",nominal));
        Optional.ofNullable(vo.fineless()).ifPresent(proba -> insert("MetalBlockPage.fineness",proba));
        Optional.ofNullable(vo.sellingPrice()).ifPresent(sell -> insert("MetalBlockPage.sellingPrice",sell));
        Optional.ofNullable(vo.purchasePrice()).ifPresent(purchase -> insert("MetalBlockPage.purchasePrice",purchase));
        Optional.ofNullable(vo.currency()).ifPresent(currencies -> selectCurrency("MetalBlockPage.currency",currencies));
    }

    @Step("Заполняем информацию по камням")
    private void stone(JewelVO.StoneVO vo) {
        Optional.ofNullable(vo.material()).ifPresent(jewelMaterial -> select("StoneBlockPage.material",jewelMaterial));
        Optional.ofNullable(vo.sellingPrice()).ifPresent(sellingPrice -> insert("StoneBlockPage.sellingPrice",sellingPrice));
        Optional.ofNullable(vo.currency()).ifPresent(currencies -> selectCurrency("StoneBlockPage.currency",currencies));
        Optional.ofNullable(vo.weight()).ifPresent(weight -> insert("StoneBlockPage.weight",weight));
        Optional.ofNullable(vo.photoImage()).ifPresent(photoImage -> insert("StoneBlockPage.photoImage",photoImage));
        Optional.ofNullable(vo.certificate()).ifPresent(certificate -> insert("StoneBlockPage.certificate",certificate));
        Optional.ofNullable(vo.quality()).ifPresent(quality -> select("StoneBlockPage.quality",quality));
        Optional.ofNullable(vo.clarity()).ifPresent(clarity -> select("StoneBlockPage.clarity",clarity));
        Optional.ofNullable(vo.color()).ifPresent(color -> select("StoneBlockPage.color",color));
        Optional.ofNullable(vo.shape()).ifPresent(shape -> select("StoneBlockPage.shape",shape));
    }

    private void coinMaterial(JewelVO.CoinVO.CoinMaterialVO vo) {
        click("CoinBlockPage.openCoinMaterial");
        Optional.ofNullable(vo.coinMaterialName()).ifPresent(name -> select("CoinBlockPage.CoinMaterial.name",name));
        Optional.ofNullable(vo.coinMaterialFineness()).ifPresent(fineness -> insert("CoinBlockPage.CoinMaterial.fineness",fineness));
        Optional.ofNullable(vo.coinMaterialCustom()).ifPresent(custom -> insert("CoinBlockPage.CoinMaterial.custom",custom));
        Optional.ofNullable(vo.coinMaterialAddInfo()).ifPresent(addInfo -> insertAddInfo("CoinBlockPage.CoinMaterial.addInfo",addInfo));
    }

    @Step("Заполняем информацию по монетам")
    private void coin(JewelVO.CoinVO vo) {
        Optional.ofNullable(vo.name()).ifPresent(name -> insert("CoinBlockPage.name",name));
        Optional.ofNullable(vo.nominal()).ifPresent(nominal -> insert("CoinBlockPage.nominal",nominal));
        Optional.ofNullable(vo.coinStamping()).ifPresent(stamp -> insert("CoinBlockPage.coinStamping",stamp));
        Optional.ofNullable(vo.coinSeries()).ifPresent(series -> insert("CoinBlockPage.coinSeries",series));
        Optional.ofNullable(vo.coinSet()).ifPresent(set -> insert("CoinBlockPage.coinSet",set));
        Optional.ofNullable(vo.sellingPrice()).ifPresent(sell -> insert("CoinBlockPage.sellingPrice",sell));
        Optional.ofNullable(vo.currency()).ifPresent(currencies -> selectCurrency("CoinBlockPage.currency",currencies));
        Optional.ofNullable(vo.photoImageObserve()).ifPresent(photoImageObserve -> insert("CoinBlockPage.photoImageObserve",photoImageObserve));
        Optional.ofNullable(vo.photoImageReverse()).ifPresent(photoImageReverse -> insert("CoinBlockPage.photoImageReverse",photoImageReverse));
        Optional.ofNullable(vo.havePack()).ifPresent(pack -> radio("CoinBlockPage.pack",pack ? 1 : 2));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("CoinBlockPage.addInfo",addInfo));
        Optional.ofNullable(vo.coinMaterial()).ifPresent(this::coinMaterial);
    }



    @Step("Начинаем создание драгоценности")
    public void createJewel(JewelVO vo) {
        createService();
        service(vo.serviceJewel());
        Optional.ofNullable(vo.metal()).ifPresent(this::metal);
        Optional.ofNullable(vo.stone()).ifPresent(this::stone);
        Optional.ofNullable(vo.metalAccount()).ifPresent(this ::metalAccount);
        Optional.ofNullable(vo.coin()).ifPresent(this::coin);
        save();
    }


}
