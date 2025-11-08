package qa.tests;

import org.testng.annotations.Test;
import qa.config.Config;

/**
 * Тесты для счетчиков абонентов.
 * Счетчики показывают использование минут, SMS, интернета.
 */
public class CounterTests extends BaseTest {

    @Test
    public void getAll() {
        // Получить все счетчики
        checkStatus(get(Config.COUNTER_ALL), 200);
    }
    
    @Test
    public void getAllActive() {
        // Получить только активные счетчики
        checkStatusOneOf(get(Config.COUNTER_ALL_ACTIVE), 200, 204);
    }
    
    @Test
    public void getById() {
        // Получить счетчик по ID
        Integer id = firstId(Config.COUNTER_ALL);
        if (id != null) {
            checkStatus(get(Config.COUNTER_BY_ID + id), 200);
        }
    }
}
