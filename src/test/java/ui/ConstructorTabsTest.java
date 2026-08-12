package ui;

import io.qameta.allure.Description;
import org.junit.Test;
import ui.pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorTabsTest extends BaseUiTest {

    @Test
    @Description("Переход к вкладке «Булки» делает её активной")
    public void bunsTabBecomesActive() {
        MainPage mainPage = new MainPage(driver).open();

        mainPage.clickBunsTab();

        assertTrue(mainPage.isBunsTabActive());
    }

    @Test
    @Description("Переход к вкладке «Соусы» делает её активной")
    public void saucesTabBecomesActive() {
        MainPage mainPage = new MainPage(driver).open();

        mainPage.clickSaucesTab();

        assertTrue(mainPage.isSaucesTabActive());
    }

    @Test
    @Description("Переход к вкладке «Начинки» делает её активной")
    public void fillingsTabBecomesActive() {
        MainPage mainPage = new MainPage(driver).open();

        mainPage.clickFillingsTab();

        assertTrue(mainPage.isFillingsTabActive());
    }

}