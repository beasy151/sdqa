package utils;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class ScreenshotUtils {

    public static void takeScreenshot(WebDriver driver, String name) {
        try {
            // Папка и имя файла
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String filename = "screenshots/" + name + "_" + timestamp + ".png";

            File dir = new File("screenshots");
            if (!dir.exists()) dir.mkdirs();

            // Делаем скриншот
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(filename);
            FileHandler.copy(srcFile, destFile);

            System.out.println("Screenshot saved: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Attachment(value = "Page source", type = "text/html")
    public static byte[] attachPageSource(WebDriver driver) {
        return driver.getPageSource().getBytes();
    }
}
