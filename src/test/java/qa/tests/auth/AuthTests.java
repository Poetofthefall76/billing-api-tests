package qa.tests.auth;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import qa.config.Config;
import qa.dto.LoginRequestDto;
import qa.dto.SignUpRequestDto;
import qa.tests.BaseTest;

import static org.hamcrest.Matchers.equalTo;

/**
 * Тесты для регистрации и аутентификации пользователей.
 */
public class AuthTests extends BaseTest {

    /**
     * Генерирует уникальное имя пользователя, чтобы тесты не конфликтовали.
     */
    private String generateUniqueUsername() {
        return "testuser_" + System.currentTimeMillis();
    }

    @Test
    public void successfulSignUpAndSignIn() {
        // 1. Регистрация нового пользователя
        String username = generateUniqueUsername();
        String password = "password123";
        SignUpRequestDto signUpRequest = new SignUpRequestDto(
                username, password, "Test", "User", "-1"
        );

        RestAssured.given()
                .baseUri(Config.BASE_URL)
                .contentType("application/json")
                .body(signUpRequest)
                .when()
                .post(Config.AUTH_SIGNUP)
                .then()
                .statusCode(200)
                .body("code", equalTo("OK"));

        // 2. Вход с данными нового пользователя
        LoginRequestDto loginRequest = new LoginRequestDto(username, password);

        RestAssured.given()
                .baseUri(Config.BASE_URL)
                .contentType("application/json")
                .body(loginRequest)
                .when()
                .post(Config.AUTH_LOGIN)
                .then()
                .statusCode(200)
                .body("code", equalTo("OK"));
    }

    @Test
    public void signUpWithExistingUsernameShouldFail() {
        // 1. Создаем пользователя
        String username = generateUniqueUsername();
        SignUpRequestDto signUpRequest = new SignUpRequestDto(
                username, "password123", "Test", "User", "-1"
        );

        RestAssured.given()
                .baseUri(Config.BASE_URL)
                .contentType("application/json")
                .body(signUpRequest)
                .when()
                .post(Config.AUTH_SIGNUP)
                .then()
                .statusCode(200);

        // 2. Пытаемся создать пользователя с тем же именем
        RestAssured.given()
                .baseUri(Config.BASE_URL)
                .contentType("application/json")
                .body(signUpRequest)
                .when()
                .post(Config.AUTH_SIGNUP)
                .then()
                .statusCode(400) // Ожидаем ошибку "Bad Request"
                .body("status", equalTo("BAD_REQUEST")); // ИСПРАВЛЕНО: Проверяем поле "status"
    }

    @Test
    public void signInWithWrongPasswordShouldFail() {
        // 1. Создаем пользователя
        String username = generateUniqueUsername();
        String password = "password123";
        SignUpRequestDto signUpRequest = new SignUpRequestDto(
                username, password, "Test", "User", "-1"
        );

        RestAssured.given()
                .baseUri(Config.BASE_URL)
                .contentType("application/json")
                .body(signUpRequest)
                .post(Config.AUTH_SIGNUP)
                .then()
                .statusCode(200);

        // 2. Пытаемся войти с неверным паролем
        LoginRequestDto loginRequest = new LoginRequestDto(username, "wrong_password");

        RestAssured.given()
                .baseUri(Config.BASE_URL)
                .contentType("application/json")
                .body(loginRequest)
                .when()
                .post(Config.AUTH_LOGIN)
                .then()
                .statusCode(401); // Ожидаем ошибку "Unauthorized" и пустое тело
    }

    @Test
    public void signInWithNonExistentUserShouldFail() {
        String username = generateUniqueUsername();
        LoginRequestDto loginRequest = new LoginRequestDto(username, "any_password");

        RestAssured.given()
                .baseUri(Config.BASE_URL)
                .contentType("application/json")
                .body(loginRequest)
                .when()
                .post(Config.AUTH_LOGIN)
                .then()
                .statusCode(401); // Ожидаем ошибку "Unauthorized" и пустое тело
    }
}
