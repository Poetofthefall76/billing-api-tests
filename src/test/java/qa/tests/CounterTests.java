package qa.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import qa.config.Config;

import java.util.Map;

/**
 * Тесты для счетчиков абонентов.
 * Счетчики показывают использование минут, SMS, интернета.
 */
public class CounterTests extends BaseTest {

    @Test
    public void getAllCounters() {
        checkStatus(get(Config.COUNTER_ALL), 200);
    }

    @Test
    public void getAllActiveCounters() {
        checkStatusOneOf(get(Config.COUNTER_ALL_ACTIVE), 200, 204);
    }

    @Test
    public void getCounterById() {
        // Создаем профиль, чтобы убедиться, что счетчик существует
        int profileId = createProfileAndGetId();
        checkStatus(get(Config.COUNTER_BY_ID + profileId), 200);
    }

    /**
     * Вспомогательный метод для создания профиля и получения его ID.
     * @return ID созданного профиля
     */
    private int createProfileAndGetId() {
        Map<String, Object> body = json(newPhone());
        Response response = post(Config.PROFILE_CREATE, body);
        checkStatus(response, 201);
        return number(response, "content.id");
    }
}
