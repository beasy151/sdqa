package helpers.directory.atm;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum AtmStatus implements Directory {
    ON(1,"On","Доступно"),
    TEMP_OFF(2,"TempOff","Временно недоступен"),
    OFF(3,"Off","Недоступно");

    private final Integer number;
    private final String code;
    private final String description;
}
