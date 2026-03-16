package helpers.directory.transfer;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum TransferSystem implements Directory {
    KORONA(1,"Korona","Золотая корона"),
    UNISTREAM(2,"Unistream","Юнистрим"),
    MONEYGRAM(3,"MoneyGram","MoneyGram"),
    CONTACT(4,"Contact","Contact"),
    SWIFT(5,"Swift","Swift");

    private final Integer number;
    private final String code;
    private final String description;

    public static TransferSystem getByName(String label) {
        for (TransferSystem system : values()) {
            if (system.code().equals(label)) {
                return system;
            }
        }
        return null;
    }
}
