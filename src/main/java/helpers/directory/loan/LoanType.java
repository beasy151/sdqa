package helpers.directory.loan;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum LoanType implements Directory {
    REALTY_BUY(1,"RealtyBuy","На приобретение жилья"),
    BUILDING(2,"Building","На строительство и реконструкцию жилья"),
    OTHER_BUILDING(3,"BuildingOther","На строительство и реконструкцию коммерческой  недвижимости"),
    OTHER_REALTY(4,"OtherRealtyBuy","На приобретение коммерческой недвижимости"),
    CAR(5,"CarBuy","На приобретение коммерческой недвижимости"),
    CAPITAL(6,"CapitalAssetsWithoutOther","На приобретение автотранспортного средства"),
    GOODS(7,"GoodsBuy","На приобретение основных средств за исключением автотранспортных средств и недвижимости"),
    EDUCATION(8,"Education","На приобретение товаров (работ, услуг)"),
    FRANCHISE(9,"Franchise","На обучение"),
    SALARY(10,"SalaryPayment","На приобретение франшизы (франчайзинга)");

    private final Integer number;
    private final String code;
    private final String description;
}
