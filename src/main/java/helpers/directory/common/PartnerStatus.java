package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PartnerStatus implements Directory {
    INB("INB",1,"Банк, НКФО"),
    INN("INN",2,"Юридическое лицо"),
    INP("INP",3,"Физическое лицо"),
    INI("INI",4,"Индивидуальный предприниматель/самозанятый"),
    INU("INU",5,"Нотариус"),
    INZ("INZ",6,"Иной");


    private final String code;
    private final Integer number;
    private final String description;
}
