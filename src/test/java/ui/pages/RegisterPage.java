package ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RegisterPage {

    public static final String URL = "https://stellarburgers.education-services.ru/register";

    private static final By TEXT_INPUTS = By.cssSelector("input[type='text']");
    private static final By PASSWORD_INPUT = By.cssSelector("input[type='password']");
    private static final By REGISTER_BUTTON = By.xpath("//button[text()='Зарегистрироваться']");
    private static final By LOGIN_LINK = By.linkText("Войти");
    private static final By ERROR_MESSAGE = By.cssSelector("p.input__error");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открыть страницу регистрации")
    public RegisterPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(TEXT_INPUTS));
        return this;
    }

    @Step("Заполнить и отправить форму регистрации: name={0}, email={1}")
    public void register(String name, String email, String password) {
        List<WebElement> textInputs = wait.until(
                ExpectedConditions.numberOfElementsToBe(TEXT_INPUTS, 2));
        textInputs.get(0).sendKeys(name);
        textInputs.get(1).sendKeys(email);
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
        Clicks.safeClick(driver, wait, REGISTER_BUTTON);
        wait.until(ExpectedConditions.or(
                ExpectedConditions.not(ExpectedConditions.urlToBe(URL)),
                ExpectedConditions.visibilityOfElementLocated(ERROR_MESSAGE)
        ));
    }

    @Step("Получить текст ошибки валидации")
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(ERROR_MESSAGE)).getText();
    }

    @Step("Перейти по ссылке «Войти»")
    public void clickLoginLink() {
        Clicks.safeClick(driver, wait, LOGIN_LINK);
    }

}
