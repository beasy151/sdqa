package helpers.directory.loan;

import helpers.directory.DirectoryPopup;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum GuaranteeType implements DirectoryPopup {
    PERSON(1,"PersonGuarantee","Поручительство","guarantee_1"),
    COLLATERAL(2,"Collateral","Залог","guarantee_2"),
    PENALTY(3,"Penalty","Неустойка","guarantee_3"),
    DEPOSIT(4,"Deposit","Гарантийный депозит денег","guarantee_4");

    private final Integer number;
    private final String code;
    private final String description;
    private final String formId;
}
