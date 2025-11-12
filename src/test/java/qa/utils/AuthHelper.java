package qa.utils;

import io.restassured.RestAssured;
import qa.config.Config;
import qa.dto.request.ApiResponseDto;
import qa.dto.request.LoginRequestDto;

public class AuthHelper {

    private static String token;

    public static String getToken() {
        if (token == null) {
            login();
        }
        return token;
    }

    private static void login() {
        LoginRequestDto loginRequest = new LoginRequestDto(Config.ADMIN_USERNAME, Config.ADMIN_PASSWORD);

        ApiResponseDto response = RestAssured.given()
            .contentType("application/json")
            .baseUri(Config.BASE_URL)
            .body(loginRequest)
            .post(Config.AUTH_LOGIN)
            .as(ApiResponseDto.class);

        token = response.getToken();
    }

    public static void resetToken() {
        token = null;
    }
}
