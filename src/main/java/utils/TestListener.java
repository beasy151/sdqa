package utils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;

public class TestListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Object currentClass = result.getInstance();

        try {
            WebDriver driver = ((TestEngine) currentClass).driver;
            ScreenshotUtils.takeScreenshot(driver,"save_error");
            ScreenshotUtils.attachPageSource(driver);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
