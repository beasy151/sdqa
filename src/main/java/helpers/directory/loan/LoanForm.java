package helpers.directory.loan;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum LoanForm implements Directory {
    CASHLESS(1,"Cashless","Безналичная"),
    CASH(2,"Cash","Наличная"),
    CASH_CASHLESS(3,"CashCashless","Безналичная и наличная");

    private final Integer number;
    private final String code;
    private final String description;
}
