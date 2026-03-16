package helpers.directory.jewel;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum StoneQuality implements Directory {

    PERFECT("А",1,"Отличное"),
    GOOD("Б",2,"Хорошее"),
    NORMAL("В",3,"Удовлетворительное"),
    POOR("Г",4,"Неудовлетворительное");

    private final String code;
    private final Integer number;
    private final String description;

}
