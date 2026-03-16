package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum Currency implements Directory {
    BYN("BYN",933,"Белорусский рубль"),
    USD("USD",840,"Доллар США"),
    EUR("EUR",978,"Евро"),
    RUB("RUB",643,"Российский рубль");

    private final String code;
    private final Integer number;
    private final String description;

    public static Currency getByName(String label) {
        for (Currency currency : values()) {
            if (currency.description().equals(label)) {
                return currency;
            }
        }
        return null;
    }

}
