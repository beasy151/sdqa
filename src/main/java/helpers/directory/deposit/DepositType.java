package helpers.directory.deposit;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum DepositType implements Directory {
    ON_DEMAND(1,"OnDemand","До востребования"),
    UR_REV(2,"UrgentRevocable","Срочный отзывный"),
    UR_IRREV(3,"UrgentIrrevocable ","Срочный безотзывный"),
    NOM_REV(4,"NominalRevocable","Условный отзывный"),
    NOM_IRREV(5,"NominalIrrevocable","Условный безотзывный");

    private final Integer number;
    private final String code;
    private final String description;
}