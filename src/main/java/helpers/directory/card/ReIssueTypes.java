package helpers.directory.card;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum ReIssueTypes implements Directory {

    CHANGE_DATA_FEE("changeDataFee ",1,"В связи с изменениями данных документа, удостоверяющего личность"),
    VOID_FEE("VOIdFee",2,"В связи с повреждением"),
    LOSS_FEE("lossFee",3,"В связи с утерей (хищением)"),
    COMPROMISE_FEE("compromiseFee",4,"В связи с компроментацией"),
    OTHER_FEE("otherFee",5,"Иная причина");

    private final String code;
    private final Integer number;
    private final String description;
}
