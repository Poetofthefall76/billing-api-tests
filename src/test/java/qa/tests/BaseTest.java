package qa.tests;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import qa.config.Config;
import qa.helpers.AuthHelper;

import java.util.Map;

/**
 * Базовый класс для всех тестов.
 * Содержит общую спецификацию для запросов и удобные методы для работы с API.
 */
public class BaseTest {

    protected static RequestSpecification spec;

    @BeforeClass
    public void setup() {
        spec = new RequestSpecBuilder()
                .setBaseUri(Config.BASE_URL)
                .addHeader("Authorization", "Bearer " + AuthHelper.getToken())
                .setContentType("application/json")
                .build();
    }

    // ========== HTTP МЕТОДЫ ==========

    /** Отправить GET запрос */
    protected Response get(String path) {
        return RestAssured.given()
                .spec(spec)
                .get(path);
    }

    /** Отправить POST запрос с телом */
    protected Response post(String path, Object body) {
        return RestAssured.given()
                .spec(spec)
                .body(body)
                .post(path);
    }

    /** Отправить PUT запрос с телом */
    protected Response put(String path, Object body) {
        return RestAssured.given()
                .spec(spec)
                .body(body)
                .put(path);
    }

    /** Отправить DELETE запрос */
    protected Response delete(String path) {
        return RestAssured.given()
                .spec(spec)
                .delete(path);
    }

    // ========== ПРОВЕРКИ ==========

    /** Проверить что статус = ожидаемому */
    protected void checkStatus(Response response, int expected) {
        int actual = response.statusCode();
        Assert.assertEquals(actual, expected,
                String.format("Ожидался статус %d, получен %d", expected, actual));
    }

    /** Проверить что статус один из списка */
    protected void checkStatusOneOf(Response response, int... expected) {
        int actual = response.statusCode();
        for (int status : expected) {
            if (actual == status) return;
        }
        Assert.fail(String.format("Ожидался один из %s, получен %d",
                java.util.Arrays.toString(expected), actual));
    }

    // ========== ПОЛУЧЕНИЕ ДАННЫХ ИЗ JSON ==========

    /** Получить текст из JSON ответа */
    protected String text(Response response, String path) {
        return response.jsonPath().getString(path);
    }

    /** Получить число из JSON ответа */
    protected Integer number(Response response, String path) {
        return response.jsonPath().getInt(path);
    }

    /** Получить число с плавающей точкой из JSON ответа */
    protected Float decimal(Response response, String path) {
        return response.jsonPath().getFloat(path);
    }

    /** Получить первый ID из списка */
    protected Integer firstId(String path) {
        Response response = get(path);
        var list = response.jsonPath().getList("content");
        return list.isEmpty() ? null : number(response, "content[0].id");
    }

    // ========== СОЗДАНИЕ JSON ==========

    /** Создать JSON для профиля */
    protected Map<String, Object> json(String phone, int planId, int userId) {
        return Map.of(
                "msisdn", phone,
                "pricePlanId", planId,
                "userId", userId
        );
    }

    /** Создать JSON для профиля с дефолтными значениями */
    protected Map<String, Object> json(String phone) {
        return json(phone, Config.TEST_PRICE_PLAN, Config.TEST_USER_ID);
    }

    /** Создать уникальный номер телефона */
    protected String newPhone() {
        long time = System.currentTimeMillis() % 10000000L;
        return Config.PHONE_PREFIX + String.format("%07d", time);
    }
}
