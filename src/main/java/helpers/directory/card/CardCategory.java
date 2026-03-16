package helpers.directory.card;

import helpers.directory.Directory;
import helpers.directory.jewel.JewelMaterial;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CardCategory implements Directory {

    OTHER("Other",1,"Иная категория"),
    MASTERCARD_STANDARD("Mastercard Standard",2,"БПК платежной системы Mastercard"),
    MASTERCARD_GOLD("Mastercard Gold",3,"БПК премиальной категории платежной системы Mastercard"),
    MASTERCARD_PLATINUM("Mastercard Platinum",4,"БПК премиальной категории с уникальными преимуществами платежной системы Mastercard"),
    VISA_CLASSIC("Visa Classic",12,"БПК платежной системы Visa");

    private final String code;
    private final Integer number;
    private final String description;
}
