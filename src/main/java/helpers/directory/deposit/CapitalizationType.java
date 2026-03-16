package helpers.directory.deposit;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CapitalizationType implements Directory {
    DAY(1,"Daily ","Ежедневная"),
    WEEK(2,"Weekly","Еженедельная"),
    TEN_DAYS(3,"EachTenDays ","Ежедекадная"),
    MONTH(4,"Monthly ","Ежемесячная"),
    ANNUAL(5,"Annual","Ежегодная");

    private final Integer number;
    private final String code;
    private final String description;
}
