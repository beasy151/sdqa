package helpers.directory.common;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum SocialNetwork implements Directory {
    VK(1,"VK","В контакте"),
    FACEBOOK(2,"Facebook","Facebook"),
    OK(3,"OK","Одноклассники"),
    INSTAGRAM(4,"Instagram","Instagram");

    private final Integer number;
    private final String code;
    private final String description;

}
