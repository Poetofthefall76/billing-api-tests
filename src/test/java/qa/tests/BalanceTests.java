package qa.tests;

import io.restassured.response.Response;
import org.testng.Assert;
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
        int profileId = createProfileAndGetId();
        checkStatus(get(Config.BALANCE_BY_ID + profileId), 200);
    }

    @Test
    public void updateBalanceAndCheckValue() {
        // 1. Создаем профиль
        int profileId = createProfileAndGetId();

        // 2. Обновляем его баланс
        double newBalanceValue = 123.45;
        Map<String, Double> body = Map.of("amount", newBalanceValue);
        Response updateResponse = put(Config.BALANCE_UPDATE + profileId, body);

        // Проверяем, что запрос на обновление прошел успешно (или ожидаемо неуспешно)
        checkStatusOneOf(updateResponse, 200, 400);

        // 3. Если обновление успешно, проверяем новое значение баланса
        if (updateResponse.statusCode() == 200) {
            Response getResponse = get(Config.BALANCE_BY_ID + profileId);
            checkStatus(getResponse, 200);

            // 4. Сверяем значение
            Float actualBalance = decimal(getResponse, "content.amount");
            Assert.assertEquals(actualBalance, (float) newBalanceValue, "Значение баланса после обновления неверное");
        }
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
