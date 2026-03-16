package helpers.directory.loan;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum AdditionalServices implements Directory {
    INS_PROPERTY(1,"InsuranceProperty","Страхование приобретенного в кредит имущества"),
    INS_CREDITOR(2,"InsuranceCreditor","Добровольное страхование кредитополучателя"),
    OTHER(3,"Other","Иные"),
    NO(4,"No","Не предоставляются");


    private final Integer number;
    private final String code;
    private final String description;
}
