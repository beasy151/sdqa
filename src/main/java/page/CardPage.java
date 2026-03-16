package page;

import builder.CardVO;
import builder.common.BankPartnerVO;
import helpers.directory.loan.GuaranteeType;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import page.common.BasePage;
import page.common.Partners;

import java.util.List;
import java.util.Optional;

public class CardPage extends BasePage {
    public WebDriver driver;
    Logger logger = Logger.getLogger(ExchangePage.class);

    public CardPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    @Step("Начинаем заполнение блока 'Общая информация по карте', vo - {0} ")
    private void service(CardVO.ServiceCardVO vo) {
        Optional.ofNullable(vo.departments()).ifPresent(this::addDepartments);
        Optional.ofNullable(vo.cardName()).ifPresent(cardName -> insert("ServiceCardPage.cardName",cardName));
        Optional.ofNullable(vo.segment()).ifPresent(segment -> select("ServiceInfoPage.segment",segment));
        Optional.ofNullable(vo.status()).ifPresent(status -> radio("ServiceInfoPage.status",status.number()));
        Optional.ofNullable(vo.paymentCardSystem()).ifPresent(system -> multiSearchByText("ServiceCardPage.paymentCardSystem",system));
        Optional.ofNullable(vo.cardCategory()).ifPresent(category -> select("ServiceCardPage.cardCategory",category));
        Optional.ofNullable(vo.cardType()).ifPresent(type -> select("ServiceCardPage.cardType",type));
        Optional.ofNullable(vo.consumerCard()).ifPresent(consumer -> select("ServiceCardPage.consumerCard",consumer));
        Optional.ofNullable(vo.cardDataEntryMode()).ifPresent(mode -> select("ServiceCardPage.cardDataEntryMode",mode));
        Optional.ofNullable(vo.foreignCountryPayments()).ifPresent(value -> radio("ServiceCardPage.foreignCountryPayments",value ? 1 : 2));
        Optional.ofNullable(vo.customDesign()).ifPresent(value -> radio("ServiceCardPage.customDesign",value ? 1 : 2));
        Optional.ofNullable(vo.internetPayments()).ifPresent(value -> radio("ServiceCardPage.internetPayments",value ? 1 : 2));
        Optional.ofNullable(vo.threeDSecure()).ifPresent(value -> radio("ServiceCardPage.threeDSecure",value ? 1 : 2));
        Optional.ofNullable(vo.cardholderName()).ifPresent(value -> radio("ServiceCardPage.cardholderName",value ? 1 : 2));
        Optional.ofNullable(vo.instantIssue()).ifPresent(value -> radio("ServiceCardPage.instantIssue",value ? 1 : 2));
        Optional.ofNullable(vo.urgentIssue()).ifPresent(value -> radio("ServiceCardPage.urgentIssue",value ? 1 : 2));
        Optional.ofNullable(vo.embossed()).ifPresent(value -> radio("ServiceCardPage.embossed",value ? 1 : 2));
        Optional.ofNullable(vo.permanentBalance()).ifPresent(value -> radio("ServiceCardPage.permanentBalance",value ? 1 : 2));
        Optional.ofNullable(vo.issueAdditionalCard()).ifPresent(value -> radio("ServiceCardPage.issueAdditionalCard",value ? 1 : 2));
        Optional.ofNullable(vo.notifications()).ifPresent(value -> radio("ServiceCardPage.notifications",value ? 1 : 2));
        Optional.ofNullable(vo.interestRateOnBalance()).ifPresent(rate -> insert("ServiceCardPage.interestRateOnBalance",rate));
        Optional.ofNullable(vo.bankPartners()).ifPresent(partners -> multiSearchByText("ServiceCardPage.bankPartners",partners));
        Optional.ofNullable(vo.mobilePayments()).ifPresent(payments -> multiSearchByNumber("ServiceCardPage.mobilePayments",payments));
        Optional.ofNullable(vo.currency()).ifPresent(currencies -> multiSearchByText("ServiceCardPage.currency",currencies));
        Optional.ofNullable(vo.cardExpirationDate()).ifPresent(expiry -> insert("ServiceCardPage.cardExpirationDate",expiry));
        Optional.ofNullable(vo.url()).ifPresent(url -> insert("ServiceInfoPage.url",url));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("ServiceInfoPage.addInfo",addInfo));
    }


    private void notificationFee(CardVO.FeeChargesVO.NotificationFeeVO vo) {
        click("FeeBlockPage.openNotificationFee");
        Optional.ofNullable(vo.notificationFee()).ifPresent(fee->insert("FeeBlockPage.notification.fee",fee));
    }

    private void issueFee(CardVO.FeeChargesVO.IssueFeeVO vo) {
        click("FeeBlockPage.openIssue");
        Optional.ofNullable(vo.feeAmount()).ifPresent(fee -> insert("FeeBlockPage.issue.fee",fee));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("FeeBlockPage.issue.currency",currency));
        Optional.ofNullable(vo.salesChannel()).ifPresent(channel -> select("FeeBlockPage.issue.salesChannel",channel));
    }

    private void instantIssueFee(CardVO.FeeChargesVO.InstantIssueFeeVO vo) {
        click("FeeBlockPage.openInstantIssue");
        Optional.ofNullable(vo.feeAmount()).ifPresent(fee -> insert("FeeBlockPage.instantIssue.fee",fee));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("FeeBlockPage.instantIssue.currency",currency));
        Optional.ofNullable(vo.salesChannel()).ifPresent(channel -> select("FeeBlockPage.instantIssue.salesChannel",channel));
    }

    private void urgentIssueFee(CardVO.FeeChargesVO.UrgentIssueFeeVO vo) {
        click("FeeBlockPage.openUrgentIssue");
        Optional.ofNullable(vo.feeAmount()).ifPresent(fee -> insert("FeeBlockPage.urgentIssue.fee",fee));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("FeeBlockPage.urgentIssue.currency",currency));
        Optional.ofNullable(vo.salesChannel()).ifPresent(channel -> select("FeeBlockPage.urgentIssue.salesChannel",channel));
    }

    private void additionalCardIssueFee(CardVO.FeeChargesVO.AdditionalCardIssueFeeVO vo) {
        click("FeeBlockPage.openAddCardIssue");
        Optional.ofNullable(vo.feeAmount()).ifPresent(fee -> insert("FeeBlockPage.addCardIssue.fee",fee));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("FeeBlockPage.addCardIssue.currency",currency));
        Optional.ofNullable(vo.salesChannel()).ifPresent(channel -> select("FeeBlockPage.addCardIssue.salesChannel",channel));
    }

    private void reIssueFee(CardVO.FeeChargesVO.ReIssueFeeVO vo) {
        click("FeeBlockPage.openReIssueFee");
        Optional.ofNullable(vo.type()).ifPresent(fee -> select("FeeBlockPage.reissue.type",fee));
        Optional.ofNullable(vo.fee()).ifPresent(fee -> insert("FeeBlockPage.reissue.fee",fee));
        Optional.ofNullable(vo.salesChannel()).ifPresent(channel -> select("FeeBlockPage.reissue.salesChannel",channel));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("FeeBlockPage.reissue.currency",currency));

    }

    private void replenishmentFee(CardVO.FeeChargesVO.ReplenishmentFeeVO vo) {
        click("FeeBlockPage.openReplenishmentFee");
        Optional.ofNullable(vo.amountMin()).ifPresent(amountMin -> insert("FeeBlockPage.replenishment.amountMin",amountMin));
        Optional.ofNullable(vo.amountMax()).ifPresent(amountMax -> insert("FeeBlockPage.replenishment.amountMax",amountMax));
        Optional.ofNullable(vo.rateMin()).ifPresent(rateMin -> insert("FeeBlockPage.replenishment.rateMin",rateMin));
        Optional.ofNullable(vo.rateMax()).ifPresent(rateMax -> insert("FeeBlockPage.replenishment.rateMax",rateMax));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("FeeBlockPage.replenishment.currency",currency));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("FeeBlockPage.replenishment.addInfo",addInfo));

    }

    private void serviceFee(CardVO.FeeChargesVO.ServiceFeeVO vo) {
        click("FeeBlockPage.openServiceFee");
        Optional.ofNullable(vo.feeAnnual()).ifPresent(fee -> insert("FeeBlockPage.service.annual",fee));
        Optional.ofNullable(vo.feeMonthly()).ifPresent(fee -> insert("FeeBlockPage.service.monthly",fee));
        Optional.ofNullable(vo.feeOneTime()).ifPresent(fee -> insert("FeeBlockPage.service.oneTime",fee));
        Optional.ofNullable(vo.feeEIssue()).ifPresent(fee -> insert("FeeBlockPage.service.internet",fee));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("FeeBlockPage.service.currency",currency));
        Optional.ofNullable(vo.salesChannel()).ifPresent(channel -> select("FeeBlockPage.service.salesChannel",channel));
    }

    private void balanceCheckFee(CardVO.FeeChargesVO.BalanceCheckFeeVO vo) {
        click("FeeBlockPage.openBalanceCheckFee");
        Optional.ofNullable(vo.issuerAmount()).ifPresent(fee -> insert("FeeBlockPage.balance.issuerAmount",fee));
        Optional.ofNullable(vo.issuerCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.balance.issuerCurrency",currency));
        Optional.ofNullable(vo.partnersAmount()).ifPresent(fee -> insert("FeeBlockPage.balance.partnerAmount",fee));
        Optional.ofNullable(vo.partnersCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.balance.partnerCurrency",currency));
        Optional.ofNullable(vo.otherAmount()).ifPresent(fee -> insert("FeeBlockPage.balance.otherAmount",fee));
        Optional.ofNullable(vo.otherCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.balance.otherCurrency",currency));
        Optional.ofNullable(vo.nonResidentAmount()).ifPresent(fee -> insert("FeeBlockPage.balance.nonResidentAmount",fee));
        Optional.ofNullable(vo.nonResidentCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.balance.nonResidentCurrency",currency));
    }

    private void cardTransferFee(CardVO.FeeChargesVO.CardTransferFeeVO vo) {
        click("FeeBlockPage.openTransferFee");
        Optional.ofNullable(vo.issuerBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.transfer.issuerRate",fee));
        Optional.ofNullable(vo.issuerBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.transfer.issuerAmountMin",amount));
        Optional.ofNullable(vo.issuerBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.transfer.issuerAmountMax",amount));
        Optional.ofNullable(vo.issuerBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.transfer.issuerCurrency",currency));

        Optional.ofNullable(vo.otherBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.transfer.otherRate",fee));
        Optional.ofNullable(vo.otherBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.transfer.otherAmountMin",amount));
        Optional.ofNullable(vo.otherBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.transfer.otherAmountMax",amount));
        Optional.ofNullable(vo.otherBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.transfer.otherCurrency",currency));

        Optional.ofNullable(vo.nonResidentBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.transfer.nonResidentRate",fee));
        Optional.ofNullable(vo.nonResidentBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.transfer.nonResidentAmountMin",amount));
        Optional.ofNullable(vo.nonResidentBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.transfer.nonResidentAmountMax",amount));
        Optional.ofNullable(vo.nonResidentBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.transfer.nonResidentCurrency",currency));
    }

    private void bankWithdrawalFee(CardVO.FeeChargesVO.BankWithdrawalFeeVO vo) {
        click("FeeBlockPage.openBankWithdrawal");
        Optional.ofNullable(vo.issuerBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.withdrawal.issuerRate",fee));
        Optional.ofNullable(vo.issuerBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.withdrawal.issuerAmountMin",amount));
        Optional.ofNullable(vo.issuerBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.withdrawal.issuerAmountMax",amount)); //
        Optional.ofNullable(vo.issuerBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.withdrawal.issuerCurrency",currency));
        Optional.ofNullable(vo.partnerBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.withdrawal.partnerRate",fee));
        Optional.ofNullable(vo.partnerBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.withdrawal.partnerAmountMin",amount));
        Optional.ofNullable(vo.partnerBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.withdrawal.partnerAmountMax",amount)); //
        Optional.ofNullable(vo.partnerBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.withdrawal.partnerCurrency",currency));
        Optional.ofNullable(vo.otherBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.withdrawal.otherRate",fee));
        Optional.ofNullable(vo.otherBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.withdrawal.otherAmountMin",amount));
        Optional.ofNullable(vo.otherBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.withdrawal.otherAmountMax",amount));
        Optional.ofNullable(vo.otherBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.withdrawal.otherCurrency",currency));
        Optional.ofNullable(vo.nonResidentBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.withdrawal.nonResidentRate",fee));
        Optional.ofNullable(vo.nonResidentBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.withdrawal.nonResidentAmountMin",amount));
        Optional.ofNullable(vo.nonResidentBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.withdrawal.nonResidentAmountMax",amount));
        Optional.ofNullable(vo.nonResidentBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.withdrawal.nonResidentCurrency",currency));
    }

    private void atmWithdrawalFee(CardVO.FeeChargesVO.AtmWithdrawalFeeVO vo) {
        click("FeeBlockPage.openAtmWithdrawal");
        Optional.ofNullable(vo.issuerBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.atmWithdrawal.issuerRate",fee));
        Optional.ofNullable(vo.issuerBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.atmWithdrawal.issuerAmountMin",amount));
        Optional.ofNullable(vo.issuerBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.atmWithdrawal.issuerAmountMax",amount)); //
        Optional.ofNullable(vo.issuerBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.atmWithdrawal.issuerCurrency",currency));
        Optional.ofNullable(vo.partnerBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.atmWithdrawal.partnerRate",fee));
        Optional.ofNullable(vo.partnerBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.atmWithdrawal.partnerAmountMin",amount));
        Optional.ofNullable(vo.partnerBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.atmWithdrawal.partnerAmountMax",amount)); //
        Optional.ofNullable(vo.partnerBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.atmWithdrawal.partnerCurrency",currency));
        Optional.ofNullable(vo.otherBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.atmWithdrawal.otherRate",fee));
        Optional.ofNullable(vo.otherBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.atmWithdrawal.otherAmountMin",amount));
        Optional.ofNullable(vo.otherBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.atmWithdrawal.otherAmountMax",amount));
        Optional.ofNullable(vo.otherBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.atmWithdrawal.otherCurrency",currency));
        Optional.ofNullable(vo.nonResidentBankFeeRate()).ifPresent(fee -> insert("FeeBlockPage.atmWithdrawal.nonResidentRate",fee));
        Optional.ofNullable(vo.nonResidentBankFeeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.atmWithdrawal.nonResidentAmountMin",amount));
        Optional.ofNullable(vo.nonResidentBankFeeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.atmWithdrawal.nonResidentAmountMax",amount));
        Optional.ofNullable(vo.nonResidentBankCurrency()).ifPresent(currency -> selectCurrency("FeeBlockPage.atmWithdrawal.nonResidentCurrency",currency));
    }

    private void customFee(CardVO.FeeChargesVO.CustomFeeVO vo) {
        click("FeeBlockPage.openCustomFee");
        Optional.ofNullable(vo.name()).ifPresent(name -> insert("FeeBlockPage.custom.name",name));
        Optional.ofNullable(vo.feeMinRate()).ifPresent(fee -> insert("FeeBlockPage.custom.minRate",fee));
        Optional.ofNullable(vo.feeMaxRate()).ifPresent(fee -> insert("FeeBlockPage.custom.maxRate",fee));
        Optional.ofNullable(vo.feeAmountMin()).ifPresent(amount -> insert("FeeBlockPage.custom.amountMin",amount));
        Optional.ofNullable(vo.feeAmountMax()).ifPresent(amount -> insert("FeeBlockPage.custom.amountMax",amount));
        Optional.ofNullable(vo.feeAmount()).ifPresent(amount -> insert("FeeBlockPage.custom.fee",amount));
        Optional.ofNullable(vo.frequency()).ifPresent(frequency -> select("FeeBlockPage.custom.frequency",frequency));
        Optional.ofNullable(vo.salesChannel()).ifPresent(salesChannel -> select("FeeBlockPage.custom.salesChannel",salesChannel));
        Optional.ofNullable(vo.currency()).ifPresent(currency -> selectCurrency("FeeBlockPage.custom.currency",currency));
        Optional.ofNullable(vo.description()).ifPresent(addInfo -> insertAddInfo("FeeBlockPage.custom.addInfo",addInfo));
    }

    @Step("Начинаем заполнение блока 'Комиссии', vo - {0} ")
    private void fee(CardVO.FeeChargesVO vo) {
        click("FeeBlockPage.open");
        Optional.ofNullable(vo.notificationFee()).ifPresent(this::notificationFee);
        Optional.ofNullable(vo.issueFee()).ifPresent(this::issueFee);
        Optional.ofNullable(vo.instantIssueFee()).ifPresent(this::instantIssueFee);
        Optional.ofNullable(vo.urgentIssueFee()).ifPresent(this::urgentIssueFee);
        Optional.ofNullable(vo.additionalCardIssueFee()).ifPresent(this::additionalCardIssueFee);
        Optional.ofNullable(vo.reIssueFee()).ifPresent(this::reIssueFee);
        Optional.ofNullable(vo.replenishmentFee()).ifPresent(this::replenishmentFee);
        Optional.ofNullable(vo.serviceFee()).ifPresent(this::serviceFee);
        Optional.ofNullable(vo.balanceCheckFee()).ifPresent(this::balanceCheckFee);
        Optional.ofNullable(vo.cardTransferFee()).ifPresent(this::cardTransferFee);
        Optional.ofNullable(vo.bankWithdrawalFee()).ifPresent(this::bankWithdrawalFee);
        Optional.ofNullable(vo.atmWithdrawalFee()).ifPresent(this::atmWithdrawalFee);
        Optional.ofNullable(vo.customFee()).ifPresent(this::customFee);
    }



    private void moneyBackPartner(BankPartnerVO vo) {
        new Partners(driver).fill(1,vo);
    }


    @Step("Начинаем заполнение блока 'Мани-бэк', vo - {0} ")
    private void moneyBack(CardVO.CashbackVO vo) {
        click("MoneyBackPage.open");
        Optional.ofNullable(vo.amountMin()).ifPresent(amount -> insert("MoneyBackPage.amountMin",amount));
        Optional.ofNullable(vo.amountMax()).ifPresent(amount -> insert("MoneyBackPage.amountMax",amount));
        Optional.ofNullable(vo.transactionMin()).ifPresent(amount -> insert("MoneyBackPage.transactionMin",amount));
        Optional.ofNullable(vo.transactionMax()).ifPresent(amount -> insert("MoneyBackPage.transactionMax",amount));
        Optional.ofNullable(vo.nonPartnersRate()).ifPresent(rate -> insert("MoneyBackPage.nonPartnersRate",rate));
        Optional.ofNullable(vo.frequency()).ifPresent(frequency -> select("MoneyBackPage.frequency",frequency));
        Optional.ofNullable(vo.currency()).ifPresent(currency1 -> selectCurrency("MoneyBackPage.currency",currency1));
        Optional.ofNullable(vo.mcc()).ifPresent(mcc ->insert("MoneyBackPage.mcc",mcc));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("MoneyBackPage.addInfo",addInfo));
        Optional.ofNullable(vo.bankPartner()).ifPresent(bankPartner -> {
            click("MoneyBackPage.openPartners");
            moneyBackPartner(bankPartner);});
    }

    private void partnerLoyalty(BankPartnerVO vo) {
        click("LoyaltyBlockPage.openPartners");
        new Partners(driver).fill(2,vo);
    }

    @Step("Начинаем заполнение блока 'Программа лояльности', vo - {0} ")
    private void loyalty(CardVO.LoyaltyVO vo) {
        click("LoyaltyBlockPage.open");
        Optional.ofNullable(vo.loyaltyServiceName()).ifPresent(name -> insert("LoyaltyBlockPage.name", name));
        Optional.ofNullable(vo.paymentSystemLoyaltyURL()).ifPresent(url -> insert("LoyaltyBlockPage.url", url));
        Optional.ofNullable(vo.bankPartner()).ifPresent(this::partnerLoyalty);
    }


    private void guarantee(List<GuaranteeType> types) {
        click("OverdraftBlockPage.guaranteeButton");
        selectPopup(types);
        click("BasePage.savePopup");
    }

    @Step("Начинаем заполнение блока 'Овердрафт', vo - {0} ")
    private void overdraft(CardVO.OverdraftVO vo) {
        click("OverdraftBlockPage.open");
        Optional.ofNullable(vo.minSum()).ifPresent(minSum -> insert("OverdraftBlockPage.minSum",minSum));
        Optional.ofNullable(vo.maxSum()).ifPresent(maxSum -> insert("OverdraftBlockPage.maxSum",maxSum));
        Optional.ofNullable(vo.periodType()).ifPresent(type -> select("OverdraftBlockPage.periodType",type));
        Optional.ofNullable(vo.interestRateType()).ifPresent(type -> singleSearchByText("OverdraftBlockPage.interestRateType",type));
        Optional.ofNullable(vo.overdraftPeriod()).ifPresent(period -> insert("OverdraftBlockPage.period",period));
        Optional.ofNullable(vo.rate()).ifPresent(rate -> insert("OverdraftBlockPage.rate",rate));
        Optional.ofNullable(vo.gracePeriodDay()).ifPresent(period -> insert("OverdraftBlockPage.gracePeriod",period));
        Optional.ofNullable(vo.addInfo()).ifPresent(addInfo -> insertAddInfo("OverdraftBlockPage.addInfo",addInfo));
        Optional.ofNullable(vo.guarantee()).ifPresent(this::guarantee);
    }


    @Step("Начинаем создание карты")
    public void createCard(CardVO vo) {
        createService();
        Optional.ofNullable(vo.cardServiceInfo()).ifPresent(this::service);
        Optional.ofNullable(vo.feeCharges()).ifPresent(this::fee);
        Optional.ofNullable(vo.cashback()).ifPresent(this::moneyBack);
        Optional.ofNullable(vo.loyalty()).ifPresent(this::loyalty);
        Optional.ofNullable(vo.overdraft()).ifPresent(this::overdraft);
        save();
    }
}
