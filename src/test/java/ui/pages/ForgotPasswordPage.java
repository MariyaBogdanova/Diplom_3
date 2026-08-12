package ui.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ForgotPasswordPage {

    public static final String URL = "https://stellarburgers.education-services.ru/forgot-password";

    private static final By LOGIN_LINK = By.linkText("Войти");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Step("Открыть страницу восстановления пароля")
    public ForgotPasswordPage open() {
        driver.get(URL);
        wait.until(ExpectedConditions.elementToBeClickable(LOGIN_LINK));
        return this;
    }

    @Step("Перейти по ссылке «Войти»")
    public void clickLoginLink() {
        Clicks.safeClick(driver, wait, LOGIN_LINK);
    }

}
