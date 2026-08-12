package ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    public static final String URL = "https://stellarburgers.education-services.ru/login";

    private static final By EMAIL_INPUT = By.cssSelector("input[type='text']");
    private static final By PASSWORD_INPUT = By.cssSelector("input[type='password']");
    private static final By LOGIN_BUTTON = By.xpath("//button[text()='Войти']");
    private static final By REGISTER_LINK = By.linkText("Зарегистрироваться");
    private static final By FORGOT_PASSWORD_LINK = By.linkText("Восстановить пароль");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открыть страницу входа")
    public LoginPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_INPUT));
        return this;
    }

    @Step("Выполнить вход с email={0}")
    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(EMAIL_INPUT)).sendKeys(email);
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
        Clicks.safeClick(driver, wait, LOGIN_BUTTON);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(URL)));
    }

    @Step("Перейти по ссылке «Зарегистрироваться»")
    public void clickRegisterLink() {
        Clicks.safeClick(driver, wait, REGISTER_LINK);
    }

    @Step("Перейти по ссылке «Восстановить пароль»")
    public void clickForgotPasswordLink() {
        Clicks.safeClick(driver, wait, FORGOT_PASSWORD_LINK);
    }

}
