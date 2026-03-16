package helpers.directory.currency;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ExchangeDirection implements Directory {

    SELL("sell",1,"Продажа"),
    BUY("buy",2,"Покупка");

    private final String code;
    private final Integer number;
    private final String description;
}
