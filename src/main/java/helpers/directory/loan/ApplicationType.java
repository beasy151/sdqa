package helpers.directory.loan;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ApplicationType implements Directory {
    ONLINE(1,"Online","Онлайн-заявка на кредит"),
    REMOTE(2,"Remote","Удаленно через представителя банка"),
    BANK(3,"Bank","Лично в отделении банка"),
    OTHER(4,"Other","Иная");


    private final Integer number;
    private final String code;
    private final String description;
}
