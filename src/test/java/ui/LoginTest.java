package ui;

import io.qameta.allure.Description;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import support.User;
import support.UserApiClient;
import support.UserGenerator;
import ui.pages.ForgotPasswordPage;
import ui.pages.LoginPage;
import ui.pages.MainPage;
import ui.pages.RegisterPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class LoginTest extends BaseUiTest {

    private final UserApiClient userApiClient = new UserApiClient();
    private User user;
    private String accessToken;

    @Before
    public void createTestUser() {
        user = UserGenerator.randomUser();
        Response response = userApiClient.create(user);
        accessToken = response.then().extract().path("accessToken");
    }

    @After
    public void deleteTestUser() {
        if (accessToken != null) {
            userApiClient.delete(accessToken);
        }
    }

    private void assertLoggedInOnMainPage(MainPage mainPage) {
        mainPage.waitUntilLoggedIn();
        assertEquals(MainPage.URL, driver.getCurrentUrl());
        assertFalse("После входа кнопка «Войти в аккаунт» должна исчезнуть",
                mainPage.isLoginButtonVisible());
    }

    @Test
    @Description("Вход по кнопке «Войти в аккаунт» на главной")
    public void loginViaMainPageButton() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.clickLoginButton();

        new LoginPage(driver).login(user.getEmail(), user.getPassword());

        assertLoggedInOnMainPage(mainPage);
    }

    @Test
    @Description("Вход через кнопку «Личный кабинет»")
    public void loginViaPersonalAccountLink() {
        MainPage mainPage = new MainPage(driver).open();
        mainPage.clickPersonalAccountLink();

        new LoginPage(driver).login(user.getEmail(), user.getPassword());

        assertLoggedInOnMainPage(mainPage);
    }

    @Test
    @Description("Вход через кнопку в форме регистрации")
    public void loginViaRegisterFormLink() {
        new RegisterPage(driver).open().clickLoginLink();

        new LoginPage(driver).login(user.getEmail(), user.getPassword());

        assertLoggedInOnMainPage(new MainPage(driver));
    }

    @Test
    @Description("Вход через кнопку в форме восстановления пароля")
    public void loginViaForgotPasswordFormLink() {
        new ForgotPasswordPage(driver).open().clickLoginLink();

        new LoginPage(driver).login(user.getEmail(), user.getPassword());

        assertLoggedInOnMainPage(new MainPage(driver));
    }

}