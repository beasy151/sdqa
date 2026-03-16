package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum SalesChannel implements Directory {

    NONE("None",1,"Полугодие"),
    BRANCH("Branch",2,"День"),
    DIGITAL_BANKING("DigitalBanking",3,"Месяц"),
    OTHER("Other",4,"Квартал");


    private final String code;
    private final Integer number;
    private final String description;
}
