package support;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    private static final String BASE_URI = "https://stellarburgers.education-services.ru/api";
    private static final String REGISTER = BASE_URI + "/auth/register";
    private static final String LOGIN = BASE_URI + "/auth/login";
    private static final String USER = BASE_URI + "/auth/user";

    @Step("Создать пользователя через API")
    public Response create(User user) {
        return given()
                .header("Content-Type", "application/json")
                .body(user)
                .when()
                .post(REGISTER);
    }

    @Step("Войти под пользователем через API")
    public Response login(UserCredentials credentials) {
        return given()
                .header("Content-Type", "application/json")
                .body(credentials)
                .when()
                .post(LOGIN);
    }

    @Step("Удалить пользователя через API")
    public Response delete(String accessToken) {
        return given()
                .header("Authorization", accessToken)
                .when()
                .delete(USER);
    }

}
