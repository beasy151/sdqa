package builder.common;

import helpers.directory.common.DaysOfWeek;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@Builder
@Accessors(fluent = true,chain = true)
@AllArgsConstructor
public class ScheduleVO {
    @Builder.Default
    private Boolean objectAccessing = true;
    @Builder.Default
    private Boolean isAddictive = true;
    @Builder.Default
    private Boolean isFullTime = true;
    @Builder.Default
    private String addInfo = "Дополнительная информация о расписании";
    @Builder.Default
    private StandardModeVO standardMode = StandardModeVO.builder().build();
    @Builder.Default
    private NonStandardModeVO nonStandardMode = NonStandardModeVO.builder().build();


    @Data
    @Builder
    @AllArgsConstructor
    public static class StandardModeVO {
        @Builder.Default
        private List<DaysOfWeek> daysOfWeek = List.of(DaysOfWeek.MONDAY,DaysOfWeek.FRIDAY);
        @Builder.Default
        private LocalTime openingTime = LocalTime.of(8, 0);
        @Builder.Default
        private LocalTime closingTime = LocalTime.of(17,00);
        private BreakVO breakTime;
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class NonStandardModeVO {
        @Builder.Default
        private String nonStandardName = "Наименование";
        @Builder.Default
        private LocalDate nonStandardStart = LocalDate.now();
        @Builder.Default
        private LocalDate nonStandardEnd = LocalDate.now();
        @Builder.Default
        private String nonStandardAddText = "Дополнительный текст о нестандартном рабочем дне";
        private NonStandardDaysVO nonStandardDays;

        @Data
        @Builder
        @AllArgsConstructor
        public static class NonStandardDaysVO {
            @Builder.Default
            private List<DaysOfWeek> dayOfWeek = List.of(DaysOfWeek.MONDAY);
            @Builder.Default
            private LocalTime openingTime = LocalTime.of(00,00);
            @Builder.Default
            private LocalTime closingTime = LocalTime.of(23,59);
            private BreakVO breakTime;
        }
    }

    @Data
    @Builder
    @AllArgsConstructor
    public static class BreakVO {
        @Builder.Default
        private LocalTime breakFromTime = LocalTime.of(10,00);
        @Builder.Default
        private LocalTime breakToTime = LocalTime.of(11,00);
    }
}
