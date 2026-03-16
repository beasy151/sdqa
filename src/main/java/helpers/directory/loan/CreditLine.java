package helpers.directory.loan;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CreditLine implements Directory {
    REVOLVING(1,"Revolving","Возобновляемая кредитная линия"),
    NON_REVOLVING(2,"NonRevolving","Невозобновляемая кредитная линия"),
    OTHER(3,"Other","Другое");

    private final Integer number;
    private final String code;
    private final String description;
}
