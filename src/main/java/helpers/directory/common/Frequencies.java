package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum Frequencies implements Directory {

    ONETIME("OneTime",1,"Единоразово"),
    DAILY("Daily",2,"Ежедневно"),
    WEEKLY("Weekly",3,"Еженедельно"),
    TEN_DAYS("TenDays",4,"Ежедекадно"),
    MONTHLY("Monthly",5,"Ежемесячно");

    private final String code;
    private final Integer number;
    private final String description;
}
