package helpers.directory.currency;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ExchangeType implements Directory {

    ONLINE("Online",1,"Онлайн"),
    CASH("Cash",2,"Наличные"),
    ATM("ATM",3,"Банкомат с функцией выдачи и приема наличных денежных средств"),
    CASHLESS("Cashless",4,"Безналичный");

    private final String code;
    private final Integer number;
    private final String description;
}
