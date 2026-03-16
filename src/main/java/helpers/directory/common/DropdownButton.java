package helpers.directory.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DropdownButton {
    SHOW("Просмотр",1),
    EDIT("Редактирование", 2),
    DELETE("Удалить", 3);

    private final String name;
    private final int number;
}
