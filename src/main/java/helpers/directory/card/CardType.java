package helpers.directory.card;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CardType implements Directory {
    DEBET("DebetCard",1,"Дебетовая БПК"),
    DEBET_OVERDRAFT("DebetOverdraftCard",2,"Дебетовая БПК, с возможностью получения овердрафтного кредита"),
    CREDIT("CreditCard",3,"Кредитная БПК");

    private final String code;
    private final Integer number;
    private final String description;
}
