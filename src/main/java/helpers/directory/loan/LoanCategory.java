package helpers.directory.loan;

import helpers.directory.Directory;
import helpers.directory.jewel.JewelType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum LoanCategory implements Directory {
    REALTY(1,"Realty","На финансирование недвижимости"),
    CONSUMER(2,"Consumer","На потребительские нужды"),
    REFINANCING(3,"Refinancing","На рефинансирование"),
    CURRENT_ACTIVITY(4,"CurrentActivity","На финансирование текущей деятельности"),
    FINANCIAL_ACTIVITY(5,"FinancialActivity","На финансирование финансовой деятельности"),
    OVERDRAFT(8,"Overdraft","Овердрафтный кредит");

    private final Integer number;
    private final String code;
    private final String description;

}
