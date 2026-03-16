package helpers.directory.card;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PaymentCardSystem implements Directory {
    KORONA("Korona",1,"Золотая корона"),
    UNISTREAM("Unistream",2,"Юнистрим"),
    MONEYGRAM("MoneyGram",3,"MoneyGram"),
    VISA("Visa",9,"Visa"),
    MASTERCARD("MasterCard",10,"MasterCard"),
    BELKART("Belkart",11,"Белкарт, белорусская национальная платежная система");

    private final String code;
    private final Integer number;
    private final String description;
}
