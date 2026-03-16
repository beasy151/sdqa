package helpers.directory.jewel;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum StoneColor implements Directory {
    BLUE_WITH_LIGHT_PURPLE("1",1,"Синие, синие со слабым фиолетовым оттенком"),
    BLUE_WITH_STRONG_PURPLE("2",2,"Синие со средним и сильным фиолетовым оттенком"),
    BLUE_WITH_GREEN("3",3,"Синие с зеленым оттенком"),
    RED_WITH_ORANGE("4",4,"Красные, красные со слабым фиолетовым и оранжевым оттенком"),
    RED_WITH_PURPLE("5",5,"Красные со средним или сильным фиолетовым оттенком"),
    GREEN("6",6,"Зеленый"),
    WITHOUT("7",7,"Бесцветные");


    private final String code;
    private final Integer number;
    private final String description;
}
