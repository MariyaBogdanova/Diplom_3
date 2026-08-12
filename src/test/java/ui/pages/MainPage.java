package ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    public static final String URL = "https://stellarburgers.education-services.ru/";

    private static final By LOGIN_BUTTON = By.xpath("//button[text()='Войти в аккаунт']");
    private static final By ORDER_BUTTON = By.xpath("//button[text()='Оформить заказ']");
    private static final By PERSONAL_ACCOUNT_LINK = By.cssSelector("a[href='/account']");
    private static final By BUNS_TAB = By.xpath("//div[contains(@class,'tab_tab__') and .='Булки']");
    private static final By SAUCES_TAB = By.xpath("//div[contains(@class,'tab_tab__') and .='Соусы']");
    private static final By FILLINGS_TAB = By.xpath("//div[contains(@class,'tab_tab__') and .='Начинки']");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открыть главную страницу")
    public MainPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(LOGIN_BUTTON),
                ExpectedConditions.visibilityOfElementLocated(ORDER_BUTTON)
        ));
        return this;
    }

    @Step("Кликнуть «Войти в аккаунт»")
    public void clickLoginButton() {
        Clicks.safeClick(driver, wait, LOGIN_BUTTON);
    }

    @Step("Кликнуть «Личный Кабинет»")
    public void clickPersonalAccountLink() {
        Clicks.safeClick(driver, wait, PERSONAL_ACCOUNT_LINK);
    }

    @Step("Кликнуть на вкладку «Булки»")
    public void clickBunsTab() {
        Clicks.safeClick(driver, wait, BUNS_TAB);
    }

    @Step("Кликнуть на вкладку «Соусы»")
    public void clickSaucesTab() {
        Clicks.safeClick(driver, wait, SAUCES_TAB);
    }

    @Step("Кликнуть на вкладку «Начинки»")
    public void clickFillingsTab() {
        Clicks.safeClick(driver, wait, FILLINGS_TAB);
    }

    public boolean isBunsTabActive() {
        return isTabActive(BUNS_TAB);
    }

    public boolean isSaucesTabActive() {
        return isTabActive(SAUCES_TAB);
    }

    public boolean isFillingsTabActive() {
        return isTabActive(FILLINGS_TAB);
    }

    @Step("Дождаться признаков авторизованного состояния (кнопка «Оформить заказ»)")
    public MainPage waitUntilLoggedIn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ORDER_BUTTON));
        return this;
    }

    public boolean isOrderButtonVisible() {
        return !driver.findElements(ORDER_BUTTON).isEmpty();
    }

    public boolean isLoginButtonVisible() {
        return !driver.findElements(LOGIN_BUTTON).isEmpty();
    }

    private boolean isTabActive(By tabLocator) {
        String classAttribute = driver.findElement(tabLocator).getAttribute("class");
        return classAttribute != null && classAttribute.contains("tab_tab_type_current");
    }

}