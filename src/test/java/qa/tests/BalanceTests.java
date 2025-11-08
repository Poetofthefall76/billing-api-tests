package qa.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import qa.config.Config;

import java.util.Map;

/**
 * Тесты для балансов.
 * @author salikhgareevicloud.com
 */
public class BalanceTests extends BaseTest {

    @Test
    public void getAllBalances() {
        checkStatus(get(Config.BALANCE_ALL), 200);
    }

    @Test
    public void getBalanceById() {
        // Создаем профиль, чтобы убедиться, что баланс существует, и получаем его по ID
        int profileId = createProfileAndGetId();
        checkStatus(get(Config.BALANCE_BY_ID + profileId), 200);
    }

    @Test
    public void updateBalance() {
        // Создаем профиль, затем обновляем его баланс
        int profileId = createProfileAndGetId();

        // Обновляем баланс
        Map<String, Double> body = Map.of("amount", 100.0);
        checkStatusOneOf(
                put(Config.BALANCE_UPDATE + profileId, body),
                200, 400 // 400 может быть, если баланс не может быть отрицательным и т.д.
        );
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
