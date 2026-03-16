package helpers.directory.loan;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum RateType implements Directory {
    REFINANCE(1,"Refinance","Ставка привязана к ставке рефинансирования"),
    OVERNIGHT(2,"Overnight","Ставка привязана к ставке овернайт"),
    FIX(3,"FixRate","Фиксированная ставка"),
    OTHER(12,"Other","Иные");

    private final Integer number;
    private final String code;
    private final String description;
}
