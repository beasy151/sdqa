import builder.DepartmentVO;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.log4testng.Logger;
import page.DepartmentPage;
import page.LoginPage;
import utils.TestEngine;

@Epic("Вкладка \"Подразделения\" (UI)")
public class DepartmentTest extends TestEngine {
    Logger logger = Logger.getLogger(CardTest.class);
    private DepartmentPage departmentPage;

    @BeforeMethod
    public void goToDepartment() {
        departmentPage = new DepartmentPage(driver);
    }

    @Test
    @Feature("Создание услуги")
    @Story("Успешное создание услуги")
    public void createDepartment() {
        departmentPage.createDepartment(DepartmentVO.builder()
                .info(DepartmentVO.DepartmentInfoVO.builder().build())
                .build());
    }
}
