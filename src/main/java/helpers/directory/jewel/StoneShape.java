package helpers.directory.jewel;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum StoneShape implements Directory {
    EMERALD(1,"I","Изумруд"),
    MARQUIS(2,"M","Маркиз"),
    USHER(3,"Аш","Ашер"),
    BAGUETTE(4,"Б","Багет"),
    PEAR(5,"Г","Груша");

    private final Integer number;
    private final String code;
    private final String description;
}
