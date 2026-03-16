package helpers.directory.deposit;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum WithdrawalType implements Directory {
    DAY(1,"WithoutLosses","Предусмотрена без потери процентов"),
    WEEK(2,"WithLosses","Предусмотрена с пересчетом процентов по пониженной процентной ставке"),
    NO(3,"No ","Не предусмотрена");

    private final Integer number;
    private final String code;
    private final String description;
}
