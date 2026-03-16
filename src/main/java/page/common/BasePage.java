package page.common;

import helpers.directory.DirectoryPopup;
import helpers.Locators;
import helpers.directory.Directory;
import helpers.directory.common.*;
import io.qameta.allure.Step;
import org.apache.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;

import static utils.ScreenshotUtils.takeScreenshot;

public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected JavascriptExecutor js;
    protected Actions actions;
    protected Logger logger;

    // Конфигурация таймаутов
    protected static final int DEFAULT_TIMEOUT = 15;
    protected static final int POLLING_INTERVAL = 500;
    protected static final int PAGE_LOAD_TIMEOUT = 30;
    protected static final int SCRIPT_TIMEOUT = 10;
    private static final String SELECT_DIV  = " div.radio-btn-item:nth-child(%d)";
    private static final String PRESS_ADD = " .add";
    private static final String PRESS_ADD_XPATH = "//app-icon";
    private static final String SET_ADD = " app-text-area textarea";
    private static final String SET_ADD_XPATH = "/ancestor::div[contains(@class,'add-field')]//textarea";
    private static final String SELECT_DAY = ":nth-child(%d)";
    private static final String SELECT_LIST = ":nth-child(%d) div";
    private static final String SELECT_OVERLAY  = "li:nth-child(%d)";
    private static final String XPATH_FOR_FILTER_INPUT = "/ancestor::app-grid-filter//app-text-box//input";
    private static final String XPATH_FOR_FILTER_NUMB_INPUT = "/ancestor::app-grid-filter//app-number-box//input";
    private static final String XPATH_FOR_OPEN_FILTER_LIST = "/ancestor::app-grid-filter//app-list";
    private static final String XPATH_FOR_SELECT_FILTER_LIST = XPATH_FOR_OPEN_FILTER_LIST + "//*[@id='dropdown_%d']";



    static By overlayBlock = By.cssSelector("app-drop-overlay");
    static By searchInput = By.cssSelector("app-drop-overlay input[type='text']");
    private static final By datePicker = By.cssSelector("app-date-picker");
    public static By todayDate = By.cssSelector("app-grid-drawer .grid-item.today");

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_TIMEOUT));
        this.js = (JavascriptExecutor) driver;
        this.actions = new Actions(driver);
        this.logger = Logger.getLogger(this.getClass());

        // Настройка таймаутов драйвера
        driver.manage().timeouts()
                .pageLoadTimeout(Duration.ofSeconds(PAGE_LOAD_TIMEOUT))
                .scriptTimeout(Duration.ofSeconds(SCRIPT_TIMEOUT));
    }

    // ============ ОЖИДАНИЯ ============

    @Step("Ожидание видимости элемента: {locator}")
    protected WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    @Step("Ожидание кликабельности элемента: {locator}")
    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    @Step("Ожидание исчезновения элемента: {locator}")
    protected boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    @Step("Ожидание появления текста: {text}")
    protected boolean waitForTextPresent(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    protected boolean waitForCondition(Function<WebDriver, Boolean> condition) {
        return wait.until(condition);
    }

    /*Ожидаем пока старая версия элемента удалится, то есть убеждаемся, что после действия отображается реально
     * актуальная информация*/
    protected static void waitStaleElement(WebDriver driver,By by, int secondsToWait) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(secondsToWait));
        wait.until(ExpectedConditions.stalenessOf(driver.findElement(by)));
    }

    public void waitForAngular() {
        new WebDriverWait(driver, Duration.ofSeconds(20)).until(driver -> {
            JavascriptExecutor js = (JavascriptExecutor) driver;

            return (Boolean) js.executeScript(
                    "return (window.getAllAngularTestabilities && " +
                            "window.getAllAngularTestabilities().every(x=>x.isStable()))");
        });
    }

    public void waitForPageLoad() {

        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(webDriver ->
                        ((JavascriptExecutor) webDriver)
                                .executeScript("return document.readyState")
                                .equals("complete"));
    }


    // ============ ФИЛЬТРЫ ============

    public void filterText(String locator, String text) {
        click(locator);
        driver.findElement(modify(locator,XPATH_FOR_FILTER_INPUT)).sendKeys(text);
        waitStaleElement(driver,Locators.getLocator("Filter.firstRow"),3);
    }

    public void filterId(String locator, Integer id) {
        click("Filter.id");
        driver.findElement(modify("Filter.id",XPATH_FOR_FILTER_NUMB_INPUT)).sendKeys(Integer.toString(id));
        waitStaleElement(driver,Locators.getLocator("Filter.firstRow"),3);
    }

    public void filterCurrency(String locator, Currency currency) {
        click(locator);
        driver.findElement(modify(locator,XPATH_FOR_OPEN_FILTER_LIST + "//input")).sendKeys(currency.code());
        driver.findElement(modify(locator,XPATH_FOR_OPEN_FILTER_LIST + "//li[1]")).click();
        waitStaleElement(driver,Locators.getLocator("Filter.firstRow"),3);
    }

    public void filterSelect(String locator,Directory directory) {
        click(locator);
        driver.findElement(modify(locator,XPATH_FOR_SELECT_FILTER_LIST,directory.number())).click();
        waitStaleElement(driver,Locators.getLocator("Filter.firstRow"),3);
    }

    public int filterCount() {
        waitForVisibility(Locators.getLocator("Filter.count"));
        return Integer.valueOf(driver.findElement(Locators.getLocator("Filter.count")).getText().replace("Всего записей: ","")) ;
    }

    public String firstRowName() {
        logger.info("We got to firstrowname");
        System.out.println("URL = " + driver.getCurrentUrl());

        System.out.println("TABLES = " + driver.findElements(By.cssSelector("table")).size());

        System.out.println("ROWS = " + driver.findElements(By.cssSelector("table tbody tr")).size());


        return getText(Locators.getLocator("Filter.firstRowName"));
    }

    public void selectDropDownButton(DropdownButton button) {
        click("Filter.dropdown.icon");
        driver.findElement(modify("Filter.firstRow"," td:last-child li:nth-child(%d)",button.getNumber())).click();
    }

    public int getFirstId() {
        return Integer.parseInt(getText(Locators.getLocator("Filter.firstRowID")));
    }


    // ============ СКРОЛЛ ============

    public static void scrollDiv(By locator,WebDriver driver) {
        /*Добавил прокрутку вниз*/
        WebElement nonStandardModeBlock = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(false);", // false = прокрутка к нижней границе элемента
                nonStandardModeBlock
        );
    }


    // ============ ОСНОВНЫЕ ДЕЙСТВИЯ ============

    /**
     * Метод для закрытия выпадающего списка кнопкой Escape
     */
    public void closeByEscape() {
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ESCAPE).perform();
    }



    @Step("Нажимаем кнопку 'Создать' ")
    public void createService() {
        try {
            click("BasePage.createButton");
        } catch (StaleElementReferenceException e) {
            // Перепоиск элемента и повторное выполнение операции
            click("BasePage.createButton");
        }
    }

    @Step("Нажимаем - Создать")
    public void save() {
        try {
            logger.info("Before click save");
            click("ServiceInfoPage.createButton");
            logger.info("click save");
        } catch (Exception e) {
            takeScreenshot(driver,"save_error");
            throw e;
        }


    }

    @Step("")
    public void cancel() {
        click("ServiceInfoPage.closeButton");
    }


    @Step("Клик по элементу: {locator}")
    public void click(String locator) {
        safeClick(Locators.getLocator(locator));
        /*WebElement element = waitForClickable(Locators.getLocator(locator));
        element.click();
        logger.info("Кликнут элемент: " + locator);*/

    }

    public void safeClick(By locator) {

        WebElement element = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(locator));

        try {
            element.click();
        } catch (Exception e) {

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].scrollIntoView(true);", element);

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", element);
        }
    }

    @Step("Ввод текста '{text}' в элемент: {locator}")
    protected void insert(String locator, String text) {
        WebElement element = waitForVisibility(Locators.getLocator(locator));
        element.clear();
        element.sendKeys(text);
        logger.info("Введен текст '" + text + "' в элемент: " + locator);
    }

    @Step("Ввод текста '{text}' в элемент: {locator}")
    protected void insert(String locator, Double amount) {
        WebElement element = waitForVisibility(Locators.getLocator(locator));
        element.clear();
        element.sendKeys(Double.toString(amount));
        logger.info("Введен текст '" + amount + "' в элемент: " + locator);
    }

    @Step("Ввод текста '{text}' в элемент: {locator}")
    protected void insert(String locator, Integer number) {
        WebElement element = waitForVisibility(Locators.getLocator(locator));
        element.clear();
        element.sendKeys(Integer.toString(number));
        logger.info("Введен текст '" + number + "' в элемент: " + locator);
    }

    /**
     * Устанавливаем дату, если = LocalDate.now() - нажимаем кнопку "Сегодня", если не равно, то смотрим месяц
     * если месяц и год не текущий - выдаем ошибку, если текущие ты выбираем нужную дату
     */
    public void insertDate(String locator, LocalDate date) {
        LocalDate now = LocalDate.now();
        if (date.equals(now)) {
            driver.findElement(Locators.getLocator(locator)).click();
            scrollDiv(datePicker,driver);
            driver.findElement(todayDate).click();
        } else {
            if ((date.getYear() != now.getYear()) && date.getMonth() != now.getMonth()) {
                throw new IllegalArgumentException("Дата не соответствует текущему месяцу и году. Необходимо поменять дату в тест-кейсе");
            } else {
                String dayOfMonth = " " + date.getDayOfMonth() + " ";
                String xpath = String.format("//app-grid-drawer//li/div[text()='%s']", dayOfMonth);
                driver.findElement(Locators.getLocator(locator)).click();
                scrollDiv(datePicker,driver);
                driver.findElement(By.xpath(xpath)).click();
            }
        }
    }

    /**
     * Устанавливаем время, просто переводим ее в String и заполняем
     */
    public void insertTime(String locator, LocalTime time) {
        driver.findElement(Locators.getLocator(locator)).sendKeys(time.format(DateTimeFormatter.ofPattern("HH:mm")));
    }

    /**
     * Метод используется для добавления текста в поле "Дополнительная информация",
     * метод сам раскрывает поле и заполняет
     */
    public void insertAddInfo(String locator, String text) {
        LocatorType type = Locators.getLocatorType(locator);
        if (type == LocatorType.css) {
            driver.findElement(modify(locator,PRESS_ADD)).click();
            driver.findElement(modify(locator,SET_ADD)).sendKeys(text);
        } else if (type == LocatorType.xpath) {
            driver.findElement(By.xpath(String.format("%s %s", Locators.getSelector(locator),PRESS_ADD_XPATH))).click();
            driver.findElement(By.xpath(String.format("%s %s", Locators.getSelector(locator),"//textarea"))).sendKeys(text);
        }
    }

    /**
     * Метод используется для добавления текста в поле "Дополнительная информация" !!! Для блока партнеров,
     * ибо там добавляем префикс к селектору. Метод сам раскрывает поле и заполняет
     */
    public void insertAddInfo(String locator, String prefix, String text) {
        LocatorType type = Locators.getLocatorType(locator);
        if (type == LocatorType.css) {
            driver.findElement(modify(locator,PRESS_ADD)).click();
            driver.findElement(modify(locator,SET_ADD)).sendKeys(text);
        } else if (type == LocatorType.xpath) {
            String newSelector = String.format("%s %s",prefix,Locators.getSelector(locator));
            driver.findElement(By.xpath(String.format("%s %s",newSelector,PRESS_ADD_XPATH))).click();
            driver.findElement(By.xpath(String.format("%s %s",newSelector,SET_ADD_XPATH))).sendKeys(text);
        }
    }


    public void radio(String locator, Integer... arguments) {
        LocatorType type = Locators.getLocatorType(locator);
        if (type == LocatorType.css) {
            driver.findElement(By.cssSelector(String.format(String.format("%s %s",Locators.getSelector(locator),SELECT_DIV),arguments))).click();
        } else if (type == LocatorType.xpath) {
            driver.findElement(By.xpath(String.format(String.format("%s %s",Locators.getSelector(locator),"/div[%d]"),arguments))).click();
        }
    }

    // ============ MODIFY !!!!!! Посмотреть что тут ============
    public void radioDays(String locator, List<DaysOfWeek> days) {
        for (DaysOfWeek day : days) {
            driver.findElement(By.cssSelector(String.format(String.format("%s%s",Locators.getSelector(locator),SELECT_DAY),day.getNumber()))).click();
        }
    }

    @Step("Заполняем подразделения")
    public void addDepartments(List<String> departments) {
        click("ServiceInfoPage.searchDepartment");
        new Popups(driver).addDepartments(departments);
    }

    @Step("Переходим на необходимую вкладку")
    public void goToMenuItem(MenuItem menuItem) {
        waitForPageLoad();
        safeClick(By.cssSelector(String.format(Locators.getSelector("LoginPage.menuItem"),menuItem.getNumber())));
        /*driver.findElement(By.cssSelector(
                String.format(Locators.getSelector("LoginPage.menuItem"),menuItem.getNumber()))).click();*/
        logger.info("Переходим на необходимую вкладку");
    }



    // ============ МЕТОДЫ, ИЗМЕНЯЮЩИЕ СЕЛЕКТОРЫ И ЛОКАТОРЫ ============

    /**
     *Integer... - означает, что-то метод может принимать любое количество аргументов типа Integer (в том числе ни одного)
     * */
    public static By modify(String locator, String modification, Integer... arguments) {
        LocatorType type = Locators.getLocatorType(locator);

        if (type == LocatorType.xpath) {
            return By.xpath(String.format(String.format("%s %s",Locators.getSelector(locator),modification),arguments));
        } else if (type == LocatorType.css) {
            return By.cssSelector(String.format(String.format("%s %s",Locators.getSelector(locator),modification),arguments));
        } else {
            throw new IllegalArgumentException("Данный тип локатора не поддерживается для преобразования");
        }
    }

    public static By modifyList(String locator, Integer... arguments) {
        return modify(locator,SELECT_OVERLAY,arguments);
    }




    // ============ ВЫПАДАЮЩИЕ СПИСКИ ============
    /**
     * Данный метод используется для выпадающих списков с одиночным выбором и без строки "Поиска"
     * @param locator - Локатор поля, где находится выпадающий список
     * @param directory  - Номер значения из справочника
     */
    public void select(String locator, Directory directory) {
        WebElement element = waitForVisibility(Locators.getLocator(locator));
        element.click();
        driver.findElement(modifyList("BasePage.overlay",directory.number())).click();
    }

    /**
     * Данный метод используется для выпадающих списков с одиночным выбором валюты, и где есть строка поиска
     * @param locator  - Локатор поля, где находится выпадающий список
     * @param currency - Iso валюты (будет вводиться в поле поиска)
     */
    public void selectCurrency(String locator, Currency currency) {
        WebElement element = waitForVisibility(Locators.getLocator(locator));
        element.click();
        driver.findElement(Locators.getLocator("BasePage.searchInput")).sendKeys(currency.code());

        By overlay = modifyList("BasePage.overlay",1);

        safeClick(overlay);
        logger.info("Выбрана валюта '" + currency.code() + "' в элемент: " + locator);
    }

    /**
     * Метод используется для множественного выбора из списка, где есть строка поиска
     * @param locator - Локатор поля, где находится выпадающий список
     * @param list  - Список значений справочника, которые будем искать в поле поиска (поочередно)
     */
    public void multiSearchByText(String locator, List<? extends Directory> list) {
        driver.findElement(Locators.getLocator(locator)).click();

        WebElement search = driver.findElement(Locators.getLocator("BasePage.searchInput"));
        for (Directory value : list) {
            search.clear();
            search.sendKeys(value.description());
            //driver.findElement(Locators.getLocator("BasePage.searchInput")).sendKeys(Keys.chord(Keys.CONTROL,"a") + Keys.DELETE);
            //driver.findElement(Locators.getLocator("BasePage.searchInput")).sendKeys(value.description());
            driver.findElement(modifyList("BasePage.overlay",2)).click();
        }
        closeByEscape();
    }

    /**
     * Метод используется для множественного выбора из списка, где нет строки поиска
     * @param locator - Локатор поля, где находится выпадающий список
     * @param list  - Список значений справочника, которые будем кликать по их номеру в справочнике
     */
    public void multiSearchByNumber(String locator, List<? extends Directory> list) {
        By selector = Locators.getLocator(locator);
        driver.findElement(selector).click();
        for (Directory value : list) {
            driver.findElement(modifyList("BasePage.overlay",value.number() + 2)).click();
        }
        closeByEscape();
    }

    /**
     * Данный метод используется для выпадающих списков с одиночным выбором,и где есть строка поиска
     * Но здесь мы не используем строку поиска, а выбираем конкретное значение по его номеру в справочнике
     * @param locator - Локатор поля, где находится выпадающий список
     * @param number  - Номер значения в справочнике
     */
    public void singleSearchByNumber(String locator, Integer number ) {
        driver.findElement(Locators.getLocator(locator)).click();
        driver.findElement(modifyList("BasePage.overlay",number + 1)).click();
    }


    /**
     * Данный метод используется для выпадающих списков с одиночным выбором,и где есть строка поиска
     * Поиск идет через описание в строке поиска
     * @param locator - Локатор поля, где находится выпадающий список
     * @param directory  - Значение в справочнике
     */
    public void singleSearchByText(String locator, Directory directory) {
        driver.findElement(Locators.getLocator(locator)).click();
        driver.findElement(searchInput).sendKeys(directory.code());
        driver.findElement(modifyList("BasePage.overlay",1)).click();
    }


    public void selectPopup(List<? extends DirectoryPopup> list) {
        for (DirectoryPopup row : list) {
            WebElement parent = driver.findElement(By.id(row.formId()));
            parent.findElement(By.tagName("app-check-box")).click();
        }
    }

    public void selectList(String locator, List<? extends Directory> list) {
        for (Directory row : list) {
            driver.findElement(By.cssSelector(String.format(String.format("%s%s",Locators.getSelector(locator),SELECT_LIST),row.number()))).click();
        }
    }





    // ============ МЕТОДЫ, КОТОРЫЕ НЕ ИСПОЛЬЗУЮТСЯ ============


    @Step("Получение текста элемента: {locator}")
    public String getText(By locator) {
        WebElement element = waitForVisibility(locator);

        return element.getText().trim();
    }

    @Step("Получение значения атрибута '{attribute}' элемента: {locator}")
    protected String getAttribute(By locator, String attribute) {
        WebElement element = waitForVisibility(locator);
        return element.getAttribute(attribute);
    }


    @Step("Проверка видимости элемента: {locator}")
    public boolean isDisplayed(By locator) {
        try {
            WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    @Step("Проверка активности элемента: {locator}")
    protected boolean isEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

}
