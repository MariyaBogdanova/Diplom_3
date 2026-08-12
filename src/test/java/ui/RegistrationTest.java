package ui;

import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import support.User;
import support.UserApiClient;
import support.UserCredentials;
import support.UserGenerator;
import ui.pages.LoginPage;
import ui.pages.RegisterPage;

import static org.junit.Assert.assertEquals;

public class RegistrationTest extends BaseUiTest {

    private final UserApiClient userApiClient = new UserApiClient();
    private User user;

    @Before
    public void generateTestUser() {
        user = UserGenerator.randomUser();
    }

    @After
    public void deleteCreatedUser() {
        String accessToken = userApiClient.login(UserCredentials.from(user))
                .then().extract().path("accessToken");
        if (accessToken != null) {
            userApiClient.delete(accessToken);
        }
    }

    @Test
    @Description("Успешная регистрация переводит пользователя на страницу входа")
    public void successfulRegistrationRedirectsToLogin() {
        RegisterPage registerPage = new RegisterPage(driver).open();

        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        assertEquals(LoginPage.URL, driver.getCurrentUrl());
    }

    @Test
    @Description("Регистрация с паролем короче 6 символов показывает ошибку валидации")
    public void registrationWithTooShortPasswordShowsError() {
        RegisterPage registerPage = new RegisterPage(driver).open();

        registerPage.register(user.getName(), user.getEmail(), "12345");

        assertEquals("Некорректный пароль", registerPage.getErrorMessage());
        assertEquals(RegisterPage.URL, driver.getCurrentUrl());
    }

}
