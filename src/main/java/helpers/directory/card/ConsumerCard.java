package helpers.directory.card;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ConsumerCard implements Directory {
    CHILD("ChildPaymentCard",1,"Детская БПК"),
    RETIREMENT("RetirementPaymentCard",2,"Пенсионная БПК"),
    STUDENT("StudentPaymentCard",3,"Студенческая БПК"),
    OTHER("OtherPaymentCard",4,"Иная БПК");

    private final String code;
    private final Integer number;
    private final String description;
}
