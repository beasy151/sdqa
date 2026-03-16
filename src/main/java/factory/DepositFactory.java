package factory;

import builder.DepositVO;
import builder.DepositVO.*;
import builder.DepositVO.CapitalizationVO;
import builder.DepositVO.ConditionVO;
import builder.DepositVO.ConditionVO.CondReplenishmentVO;
import builder.DepositVO.ServiceDepositVO;
import factory.common.ContactDetailsFactory;

public class DepositFactory {
    public final static DepositVO FULL = DepositVO.builder().build();

    public final static DepositVO ONLY_TERMS = DepositVO.builder()
            .capitalization(null)
            .withDrawal(null)
            .minBal(null)
            .contactDetail(null)
            .build();

    public final static DepositVO ONLY_REQUIRED = DepositVO.builder()
            .serviceDeposit(ServiceDepositVO.builder()
                    .url(null)
                    .addInfo(null)
                    .build())
            .condition(ConditionVO.builder()
                    .minSum(null)
                    .maxSum(null)
                    .periodType(null)
                    .addInfo(null)
                    .replenishment_periodType(null)
                    .replenishment_addInfo(null)
                    .build())
            .capitalization(CapitalizationVO.builder()
                    .addInfo(null)
                    .build())
            .withDrawal(WithDrawalVO.builder()
                    .addInfo(null)
                    .build())
            .minBal(MinBalVO.builder()
                    .addInfo(null)
                    .build())
            .contactDetail(null)
            .build();
}
