package helpers.directory.loan;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum RepaymentType implements Directory {
    DIFFERENTIAL(1,"Differential","Дифференцированные платежи"),
    ANNUITY(2,"Annuity","Аннуитетные платежи"),
    EQUAL_MONTHLY(3,"EqualPaymentsMonthly","Платежи ежемесячно равными долями"),
    EQUAL_OTHER(4,"EqualPaymentsOtherTimes","Платежи равными долями в иные сроки"),
    SCHEDULE(5,"Schedule","Платежи по графику");

    private final Integer number;
    private final String code;
    private final String description;
}
