package helpers.directory.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum Msg {
    FILL("Не заполнены обязательные поля"),
    EDIT("Изменен справочник"),
    MINMAX_EXCHANGE("Поле \"Максимальная сумма для обмена\" должно быть больше или равно \"Минимальная сумма для обмена\".");


    private final String message;
}
