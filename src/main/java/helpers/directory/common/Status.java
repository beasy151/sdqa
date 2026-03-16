package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum Status implements Directory {
    ACTIVE("Active",1,"Доступно"),
    INACTICE("Inactive",2,"Недоступно"),
    ARCHIVED("Archived",3,"Архив");

    private final String code;
    private final Integer number;
    private final String description;
}
