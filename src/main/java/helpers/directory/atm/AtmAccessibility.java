package helpers.directory.atm;

import helpers.directory.Directory;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.Accessors;

@Getter
@Accessors(fluent = true)
@AllArgsConstructor
public enum AtmAccessibility implements Directory {
    BRAILLE(1,"Braille","Шрифт Брайля","service_1"),
    AUDIO(2,"AudioCashMachine","Голосовое озвучивание","service_2"),
    AUTO_DOORS(3,"AutomaticDoors","Автоматические двери","service_3"),
    WHEEL(4,"WheelchairAccess","Доступность для инвалидных колясок","service_4"),
    EXT_RAMP(5,"ExternalRamp","Внешний пандус","service_5"),
    INT_RAMP(6,"InternalRamp","Внутренний пандус","service_6"),
    OTHER(7,"Other","Другие","service_7");

    private final Integer number;
    private final String code;
    private final String description;
    private final String formId;
}
