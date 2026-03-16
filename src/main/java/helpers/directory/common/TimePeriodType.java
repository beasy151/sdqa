package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum TimePeriodType implements Directory {
    SECOND("Second",1,"Секунда"),
    MINUTE("Minute",2,"Минута"),
    HOUR("Hour",3,"Час"),
    DAY("Day",4,"Сутки");


    private final String code;
    private final Integer number;
    private final String description;
}
