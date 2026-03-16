package helpers.directory.atm;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum AtmType implements Directory {
    ATM(1,"ATM","Банкомат с функцией приема и выдачи наличных денежных средств"),
    PST(2,"PST","Платежно-справочный терминал"),
    PST_CASHIN(3,"PST_CASHIN","Платежно-справочный терминал с функцией приема денег");

    private final Integer number;
    private final String code;
    private final String description;
}
