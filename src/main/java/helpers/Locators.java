package helpers;

import helpers.directory.common.LocatorType;
import org.openqa.selenium.By;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public class Locators {
    private static Properties locators;

    static {
        locators = new Properties();
        try (InputStream is = Locators.class.getResourceAsStream("/locators.properties")) {
            locators.load(new InputStreamReader(is, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new RuntimeException("Error reading locators.properties", e);
        }
    }

    public static By getLocator(String locator) {
        String value = locators.getProperty(locator);
        String[] result = value.split("=", 2);
        LocatorType locatorType = LocatorType.valueOf(result[0]);
        String selector = result[1];
        switch (locatorType) {
            case id:
                return By.id(selector);
            case name:
                return By.name(selector);
            case className:
                return By.className(selector);
            case tagName:
                return By.tagName(selector);
            case linkText:
                return By.linkText(selector);
            case css:
                return By.cssSelector(selector);
            case xpath:
                return By.xpath(selector);
            default:
                throw new IllegalArgumentException(
                        "Unsupported locator type: " + locatorType
                );
        }

    }

    public static String getRawLocator(String locator) {
        return locators.getProperty(locator);
    }

    public static String getSelector(String locator) {
        String value = getRawLocator(locator);
        if (value == null) return null;

        String[] result = value.split("=", 2);
        return result.length == 2 ? result[1].trim() : null;
    }

    public static LocatorType getLocatorType(String locator) {
        String value = getRawLocator(locator);
        if (value == null) return null;

        String[] result = value.split("=", 2);
        return result.length == 2 ? LocatorType.fromString(result[0].trim()) : null;
    }
}
