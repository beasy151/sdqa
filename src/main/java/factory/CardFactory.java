package factory;

import builder.CardVO;
import builder.CardVO.*;
import builder.CardVO.FeeChargesVO;
import factory.common.BankPartnerFactory;
import org.testng.annotations.DataProvider;

public class CardFactory {
    public final static ServiceCardVO SERVICE_FULL = ServiceCardVO.builder().build();

    public final static FeeChargesVO FEE_FULL = FeeChargesVO.builder()
            .additionalCardIssueFee(FeeChargesVO.AdditionalCardIssueFeeVO.builder().build())
            .atmWithdrawalFee(FeeChargesVO.AtmWithdrawalFeeVO.builder().build())
            .balanceCheckFee(FeeChargesVO.BalanceCheckFeeVO.builder().build())
            .bankWithdrawalFee(FeeChargesVO.BankWithdrawalFeeVO.builder().build())
            .cardTransferFee(FeeChargesVO.CardTransferFeeVO.builder().build())
            .customFee(FeeChargesVO.CustomFeeVO.builder().build())
            .instantIssueFee(FeeChargesVO.InstantIssueFeeVO.builder().build())
            .issueFee(FeeChargesVO.IssueFeeVO.builder().build())
            .notificationFee(FeeChargesVO.NotificationFeeVO.builder().build())
            .reIssueFee(FeeChargesVO.ReIssueFeeVO.builder().build())
            .replenishmentFee(FeeChargesVO.ReplenishmentFeeVO.builder().build())
            .serviceFee(FeeChargesVO.ServiceFeeVO.builder().build())
            .urgentIssueFee(FeeChargesVO.UrgentIssueFeeVO.builder().build())
            .build();

    public final static CardVO CARD_FULL = CardVO.builder()
            .cardServiceInfo(ServiceCardVO.builder()
                    .build()
                    .cardName("Автотест БПК cо всеми атрибутами"))
            .feeCharges(FEE_FULL)
            .cashback(CashbackVO.builder()
                    .bankPartner(BankPartnerFactory.FULL)
                    .build())
            .loyalty(LoyaltyVO.builder()
                    .bankPartner(BankPartnerFactory.FULL)
                    .build())
            .overdraft(OverdraftVO.builder()
                    .build())
            .build();

    public final static CardVO ONLY_REQUIRED = CardVO.builder()
            .cardServiceInfo(ServiceCardVO.builder()
                    .cardName("Автотест БПК только с обязательными атрибутами")
                    .internetPayments(null)
                    .threeDSecure(null)
                    .cardholderName(null)
                    .instantIssue(null)
                    .urgentIssue(null)
                    .embossed(null)
                    .permanentBalance(null)
                    .issueAdditionalCard(null)
                    .notifications(null)
                    .interestRateOnBalance(null)
                    .mobilePayments(null)
                    .url(null)
                    .build())
            .cashback(CashbackVO.builder()
                    .amountMin(null)
                    .amountMax(null)
                    .transactionMin(null)
                    .transactionMax(null)
                    .nonPartnersRate(null)
                    //.bankPartner(BankPartnerFactory.ONLY_REQUIRED)
                    .addInfo(null)
                    .build())
            .loyalty(LoyaltyVO.builder()
                    .bankPartner(BankPartnerFactory.FULL)
                    .build())
            .overdraft(OverdraftVO.builder()
                    .minSum(null)
                    .gracePeriodDay(null)
                    .addInfo(null)
                    .build())
            .build();

    public final static CardVO ONLY_FEE = CardVO.builder()
            .cardServiceInfo(ServiceCardVO.builder().build().cardName("Автотест БПК - только блок Комиссии"))
            .feeCharges(FEE_FULL)
            .build();

    public final static CardVO ONLY_CASHBACK = CardVO.builder()
            .cardServiceInfo(ServiceCardVO.builder().build().cardName("Автотест БПК - только блок Манибэк"))
            .cashback(CashbackVO.builder().build())
            .build();

    public final static CardVO ONLY_LOYALTY = CardVO.builder()
            .cardServiceInfo(ServiceCardVO.builder().build().cardName("Автотест БПК - только блок Лояльность"))
            .loyalty(LoyaltyVO.builder().build())
            .build();

    public final static CardVO ONLY_OVERDRAFT = CardVO.builder()
            .cardServiceInfo(ServiceCardVO.builder().build().cardName("Автотест БПК - только блок Овердрафт"))
            .overdraft(OverdraftVO.builder().build())
            .build();

    @DataProvider(name = "cardSuccess")
    public static Object[][] createCard() {
        return new Object[][] {
                {CARD_FULL}/*,
                {ONLY_REQUIRED},
                {ONLY_FEE},
                {ONLY_CASHBACK},
                {ONLY_LOYALTY},
                {ONLY_OVERDRAFT}*/
        };
    }


    @DataProvider(name = "cardWithoutData")
    public static Object[][] cardWithoutData() {
        return new Object[][] {
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().cardName(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().segment(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().status(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().paymentCardSystem(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().cardCategory(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().cardType(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().consumerCard(null))},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().cardDataEntryMode(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().foreignCountryPayments(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().customDesign(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().bankPartners(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().currency(null)).build()},
                {CardVO.builder().cardServiceInfo(ServiceCardVO.builder().build().cardExpirationDate(null)).build()}
        };
    }
}
