package qa.helpers;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import qa.config.Config;
import qa.dto.ApiResponseDto;
import qa.dto.LoginRequestDto;

import java.io.IOException;
import java.util.Base64;
import java.util.Map;

/**
 * Помощник для авторизации в API.
 * Получает и кэширует JWT токен для всех тестов, управляя его жизненным циклом.
 */
public class AuthHelper {

    private static String token;
    private static long tokenExpirationTime; // Время истечения токена в миллисекундах

    // Буфер в секундах, чтобы обновить токен заранее, а не в момент, когда он уже истек
    private static final long EXPIRATION_BUFFER_SECONDS = 30;

    /**
     * Получить токен авторизации.
     * Если токен отсутствует или истек, он будет получен заново.
     */
    public static String getToken() {
        if (token == null || isTokenExpired()) {
            login();
        }
        return token;
    }

    /**
     * Проверяет, истек ли срок действия токена.
     * @return true, если токен истек или скоро истечет.
     */
    private static boolean isTokenExpired() {
        long bufferMillis = EXPIRATION_BUFFER_SECONDS * 1000;
        return System.currentTimeMillis() > (tokenExpirationTime - bufferMillis);
    }

    /**
     * Выполнить вход в систему, получить и сохранить токен и время его истечения.
     */
    private static void login() {
        LoginRequestDto loginRequest = new LoginRequestDto(Config.ADMIN_USERNAME, Config.ADMIN_PASSWORD);

        ApiResponseDto response = RestAssured.given()
            .contentType("application/json")
            .baseUri(Config.BASE_URL)
            .body(loginRequest)
            .post(Config.AUTH_LOGIN)
            .as(ApiResponseDto.class);

        String receivedToken = response.getContent().getToken();
        AuthHelper.token = receivedToken;
        AuthHelper.tokenExpirationTime = getExpirationTimeFromToken(receivedToken);
    }

    /**
     * Декодирует JWT и извлекает из него время истечения.
     * @param jwtToken токен
     * @return время истечения в миллисекундах
     */
    private static long getExpirationTimeFromToken(String jwtToken) {
        try {
            String[] chunks = jwtToken.split("\\.");
            Base64.Decoder decoder = Base64.getUrlDecoder();
            String payload = new String(decoder.decode(chunks[1]));

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> payloadMap = mapper.readValue(payload, new TypeReference<>() {});

            // 'exp' claim в JWT — это секунды, конвертируем в миллисекунды
            long expSeconds = ((Number) payloadMap.get("exp")).longValue();
            return expSeconds * 1000;
        } catch (IOException e) {
            throw new RuntimeException("Не удалось расшифровать JWT токен", e);
        }
    }

    /**
     * Сбросить токен (для повторного входа).
     */
    public static void resetToken() {
        token = null;
        tokenExpirationTime = 0;
    }
}
