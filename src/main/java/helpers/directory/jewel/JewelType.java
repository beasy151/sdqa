package helpers.directory.jewel;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum JewelType implements Directory {

    STONE("Stones",1,"Камень"),
    METAL("PreciousMetals",2,"Металл"),
    COIN("Coins",3,"Монета"),
    METAL_ACCOUNT("ImpersonalMetalAccounts",4,"Обезличенный металлический счет");

    private final String code;
    private final Integer number;
    private final String description;
}
