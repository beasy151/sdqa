package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum MonthEnum implements Directory {
    JAN(1,"January","Январь"),
    FEB(2,"February","Февраль"),
    MAR(3,"MARCH","Март"),
    APR(4,"APRIL","Апрель"),
    MAY(5,"May","Май"),
    JUN(6,"June","Июнь"),
    JUL(7,"July","Июль"),
    AUG(8,"August","Август"),
    SEP(9,"September","Сентябрь"),
    OCT(10,"October","Октябрь"),
    NOV(11,"November","Ноябрь"),
    DEC(12,"December","Декабрь");

    private final Integer number;
    private final String code;
    private final String description;

    public static MonthEnum getByName(String label) {
        for (MonthEnum monthEnum : values()) {
            if (monthEnum.description().equals(label)) {
                return monthEnum;
            }
        }
        return null;
    }

}
