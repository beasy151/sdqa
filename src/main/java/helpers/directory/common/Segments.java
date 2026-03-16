package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum Segments implements Directory {
    OTHER("Other",1,"Иные"),
    BUSINESS("Business",2,"Для юридических лиц/индивидуальных предпринимателей"),
    INDIVIDUAL("Individual",3,"Для физических лиц");

    private final String code;
    private final Integer number;
    private final String description;
}
