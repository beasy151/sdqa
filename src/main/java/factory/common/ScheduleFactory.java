package factory.common;

import builder.common.ScheduleVO;
import builder.common.ScheduleVO.*;
import builder.common.ScheduleVO.NonStandardModeVO.NonStandardDaysVO;

public class ScheduleFactory {
    public final static BreakVO BREAK_VO = BreakVO.builder().build();

    public final static StandardModeVO STANDARD_MODE_VO = StandardModeVO.builder()
            .breakTime(ScheduleFactory.BREAK_VO)
            .build();

    public final static NonStandardDaysVO NON_STANDARD_DAYS_VO = NonStandardDaysVO.builder()
            .breakTime(ScheduleFactory.BREAK_VO)
            .build();

    public final static NonStandardModeVO NON_STANDARD_MODE_VO = NonStandardModeVO.builder()
            .nonStandardDays(ScheduleFactory.NON_STANDARD_DAYS_VO)
            .build();

    public final static ScheduleVO FULL = ScheduleVO.builder()
            .standardMode(ScheduleFactory.STANDARD_MODE_VO)
            .nonStandardMode(ScheduleFactory.NON_STANDARD_MODE_VO)
            .build();
}
