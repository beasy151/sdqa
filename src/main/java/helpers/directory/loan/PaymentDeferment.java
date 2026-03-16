package helpers.directory.loan;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum PaymentDeferment implements Directory {
    PAYMENT(1,"InterestPayments","Платеж по уплате процентов"),
    PRINCIPAL(2,"PrincipalAmount","Платеж по кредиту"),
    PAYMENT_PRINCIPAL(3,"InterestPaymentsAndPrincipalAmount","Платеж по уплате процентов и по кредиту"),
    OTHER(4,"Other","Другое");

    private final Integer number;
    private final String code;
    private final String description;
}
