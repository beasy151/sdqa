package helpers.directory.transfer;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum Country implements Directory {
    AD(1,"AD","Андорра"),
    AE(2,"AE","Объединенные Арабские Эмираты"),
    AF(3,"AF","Афганистан"),
    AG(4,"AG","Антигуа и Барбуда"),
    AI(5,"AI","Ангилья");

    private final Integer number;
    private final String code;
    private final String description;

    public static Country getByName(String label) {
        for (Country country : values()) {
            if (country.code().equals(label)) {
                return country;
            }
        }
        return null;
    }
}
