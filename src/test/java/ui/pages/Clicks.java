package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * SPA изредка держит в DOM невидимый (opacity: 0) оверлей модалки в момент маунта
 * страницы, и он перехватывает обычный клик Selenium. Обычный клик предпочтительнее
 * (это настоящее доверенное событие мыши), поэтому сначала пробуем его и только
 * при перехвате кликом оверлеем откатываемся на клик через JS.
 */
final class Clicks {

    private Clicks() {
    }

    static void safeClick(WebDriver driver, WebDriverWait wait, By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

}
