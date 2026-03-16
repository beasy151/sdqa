package helpers.directory.jewel;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum JewelMaterial implements Directory {

    PLATINUM("Platinum",1,"Платина"),
    SILVER("Silver",2,"Серебро"),
    GOLD("Gold",3,"Золото"),
    DIAMOND("Diamond",4,"Бриллиант"),
    PALLADIUM("Palladium",5,"Палладий");

    private final String code;
    private final Integer number;
    private final String description;

}
