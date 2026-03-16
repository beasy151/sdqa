package helpers.directory.card;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum CardDataEntryMode implements Directory {
    MAGNETIC_STRIPE("MagneticStripe",1,"БПК с магнитной полосой"),
    EMV("EMV",2,"БПК с чипом"),
    MAGNETIC_STRIPE_EMV("MagneticStripeEMV",3,"БПК с магнитной полосой и чипом"),
    PROXIMITY("Proximity",4,"Бесконтактная БПК"),
    PROXIMITY_EMV("ProximityEMV",5,"Бесконтактная БПК с чипом"),
    MAGNETIC_STRIPE_PROXIMITY_EMV("MagneticStripeProximityEMV",6,"Бесконтактная БПК с магнитной полосой и чипом"),
    VIRTUAL("Virtual",7,"Виртуальная БПК");

    private final String code;
    private final Integer number;
    private final String description;
}
