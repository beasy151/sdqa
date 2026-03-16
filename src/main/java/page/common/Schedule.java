package page.common;

import builder.common.ScheduleVO;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

import java.util.Optional;

public class Schedule extends BasePage {
    public WebDriver driver;

    public Schedule(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    private void nonStandardDaysOfWeek(ScheduleVO.NonStandardModeVO.NonStandardDaysVO vo) {
        click("SchedulePage.nonStandard.days");
        new Popups(driver).workDays(vo);
    }

    private void standard(ScheduleVO.StandardModeVO vo) {
        click("SchedulePage.openStandard");
        Optional.ofNullable(vo.daysOfWeek()).ifPresent(days -> radioDays("SchedulePage.standard.day",days));
        Optional.ofNullable(vo.openingTime()).ifPresent(time -> insertTime("SchedulePage.standard.openingTime",time));
        Optional.ofNullable(vo.closingTime()).ifPresent(time -> insertTime("SchedulePage.standard.closingTime",time));
        Optional.ofNullable(vo.breakTime()).ifPresent(breakVO -> {
            click("SchedulePage.standard.openBreak");
            new Popups(driver).breaks(breakVO);
        });
    }

    private void nonStandard(ScheduleVO.NonStandardModeVO vo) {
        click("SchedulePage.openNonStandard");
        Optional.ofNullable(vo.nonStandardName()).ifPresent(name -> insert("SchedulePage.nonStandard.name",name));
        Optional.ofNullable(vo.nonStandardStart()).ifPresent(date -> insertDate("SchedulePage.nonStandard.start",date));
        Optional.ofNullable(vo.nonStandardEnd()).ifPresent(date -> insertDate("SchedulePage.nonStandard.end",date));
        Optional.ofNullable(vo.nonStandardAddText()).ifPresent(text -> insertAddInfo("SchedulePage.nonStandard.addInfo",text));
        Optional.ofNullable(vo.nonStandardDays()).ifPresent(this::nonStandardDaysOfWeek);
    }


    @Step("Заполняем блок 'Режим работы'")
    public void fill(ScheduleVO vo) {
        Optional.ofNullable(vo.objectAccessing()).ifPresent(value -> radio("SchedulePage.objectAccess",value ? 1 : 2));
        Optional.ofNullable(vo.isAddictive()).ifPresent(value -> radio("SchedulePage.addiction",value ? 1 : 2));
        Optional.ofNullable(vo.isFullTime()).ifPresent(value -> radio("SchedulePage.fullTimeMode",value ? 1 : 2));
        Optional.ofNullable(vo.addInfo()).ifPresent(text -> insertAddInfo("SchedulePage.addInfo",text));
        Optional.ofNullable(vo.standardMode()).ifPresent(this::standard);
        Optional.ofNullable(vo.nonStandardMode()).ifPresent(this::nonStandard);
    }
}
