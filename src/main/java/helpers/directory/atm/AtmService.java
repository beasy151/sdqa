package helpers.directory.atm;

import helpers.directory.DirectoryPopup;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum AtmService implements DirectoryPopup {
    CASH(1,"CashWithdrawal","Снятие наличных денежных средств","service_1"),
    PST_CHG(2,"PINChange","Смена ПИН-кода","service_2"),
    PIN_UNBL(3,"PINUnblock","Разблокировка ПИН-кода","service_3"),
    PIN_ACT(4,"PINActivation","Активация ПИН-кода","service_4"),
    BAL(5,"Balance","Просмотр остатка денежных средств на счете","service_5"),
    MIN_STAT(6,"MiniStatement","Выписка","service_6"),
    OTHER(1,"Other","Другие","service_15");

    private final Integer number;
    private final String code;
    private final String description;
    private final String formId;
}