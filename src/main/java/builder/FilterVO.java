package builder;

import helpers.directory.card.CardCategory;
import helpers.directory.card.PaymentCardSystem;
import helpers.directory.common.Currency;
import helpers.directory.common.Segments;
import helpers.directory.common.Status;
import helpers.directory.currency.ExchangeDirection;
import helpers.directory.currency.ExchangeType;
import helpers.directory.deposit.DepositType;
import helpers.directory.jewel.JewelType;
import helpers.directory.loan.LoanCategory;
import helpers.directory.transfer.TransferSystem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class FilterVO {
    private Integer id;
    private Segments segment;
    private String name;
    private Currency currency;
    private Status status;
    private DepositType depositType;
    private LoanCategory loanCategory;
    private PaymentCardSystem paymentCardSystem;
    private CardCategory cardCategory;
    private JewelType jewelType;
    private TransferSystem transferSystem;
    private ExchangeDirection direction;
    private ExchangeType type;
    private String district;
    private String street;
    private String building;
}
