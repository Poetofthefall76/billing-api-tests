package qa.helpers;

import io.restassured.RestAssured;
import qa.config.Config;
import qa.dto.ApiResponseDto;
import qa.dto.LoginRequestDto;

/**
 * Помощник для авторизации в API.
 * Получает и кэширует JWT токен для всех тестов.
 */
public class AuthHelper {

    private static String token;

    /**
     * Получить токен авторизации.
     * Токен получается один раз и используется во всех тестах.
     */
    public static String getToken() {
        if (token == null) {
            token = login();
        }
        return token;
    }

    /**
     * Выполнить вход в систему и получить токен.
     */
    private static String login() {
        LoginRequestDto loginRequest = new LoginRequestDto(Config.ADMIN_USERNAME, Config.ADMIN_PASSWORD);

        ApiResponseDto response = RestAssured.given()
            .contentType("application/json")
            .body(loginRequest)
            .post(Config.BASE_URL + "/api/auth/sign_in")
            .as(ApiResponseDto.class);

        return response.getContent().getToken();
    }

    /**
     * Сбросить токен (для повторного входа).
     */
    public static void resetToken() {
        token = null;
    }
}
