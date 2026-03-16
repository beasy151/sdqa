package factory.common;

import builder.common.BankPartnerVO;
import helpers.directory.common.PartnerStatus;
import org.testng.annotations.DataProvider;

public class BankPartnerFactory {
    public final static BankPartnerVO.PartnerVO.PartnerRateVO FULL_PARTNER_RATE = BankPartnerVO.PartnerVO.PartnerRateVO.builder().build();


    public final static BankPartnerVO FULL = BankPartnerVO.builder().build();

    /*public final static BankPartnerVO ONLY_REQUIRED = BankPartnerVO.builder()
            .mccRate(null)
            .description(null)
            .partnerName(null)
            .partnerRate(null)
            .build();


    @DataProvider(name = "bankPartnerData")
    public Object[][] bankPartnerData() {
        return new Object[][] {
                {FULL.mcc(null)},
                {FULL.partnerStatus(null)},
                {FULL.partnerUnn(null)}
        };
    }*/

}
