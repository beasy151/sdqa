package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum InterestRateType implements Directory {

    REFINANCE("Refinance",1,"Ставка привязана к ставке рефинансирования"),
    OVERNIGHT("Overnight",2,"Ставка привязана к ставке овернайт"),
    FIX("FixRate",3,"Фиксированная ставка"),
    REFINANCE_COEFF("RefinanceCoeff",4,"Ставка привязана к ставке рефинансирования (с коэффициентом)"),
    OVERNIGHT_COEFF("OvernightCoeff",5,"Ставка привязана к ставке овернайт (с коэффициентом)"),
    STANDARD_RISK("StandardRisk",6,"Ставка привязана к расчетной величине стандартного риска");


    private final String code;
    private final Integer number;
    private final String description;
}
