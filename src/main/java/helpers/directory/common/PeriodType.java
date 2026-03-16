package helpers.directory.common;

import helpers.directory.Directory;
import helpers.directory.card.CardCategory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PeriodType implements Directory {

    DAY("Day",1,"День"),
    MONTH("Month",2,"Месяц"),
    QUARTER("Quarter",3,"Квартал"),
    SEMI_ANNUAL("SemiAnnual",4,"Полугодие"),
    ANNUAL("Annual",5,"Год"),
    OTHER("Other",6,"Иной");


    private final String code;
    private final Integer number;
    private final String description;

}
