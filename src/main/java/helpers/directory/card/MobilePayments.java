package helpers.directory.card;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum MobilePayments implements Directory {
    APPLE("ApplePay",1,"ApplePay","dropdown_1"),
    SAMSUNG("SamsungPay",2,"SamsungPay","dropdown_2"),
    GOOGLE("BelkartPay",3,"БЕЛКАРТ PAY","dropdown_7");

    private final String code;
    private final Integer number;
    private final String description;
    private final String id;
}
