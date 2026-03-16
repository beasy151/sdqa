package helpers.directory.transfer;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ChargeBearer implements Directory {
    NONE(1,"none",""),
    DEBT(2,"borneByDebtor","Все вознаграждения (платы) по распоряжениям оплачиваются плательщиком (отправителем)"),
    CRED(3,"borneByCreditor","Все вознаграждения (платы) по распоряжениям оплачиваются бенефициаром (получателем) средств"),
    OTHR(4,"Other","Иное");

    private final Integer number;
    private final String code;
    private final String description;



}
