package helpers.directory.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MenuItem {
    DEPOSIT(1),
    LOAN(2),
    CARD(3),
    JEWEL(4),
    TRANSFER(5),
    RATE(6),
    ATM(7);

    private final int number;


}
