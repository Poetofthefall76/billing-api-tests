package qa.tests;

import org.testng.annotations.Test;
import qa.config.Config;

/**
 *
 * @author salikhgareevicloud.com
 */
public class BalanceTests extends BaseTest {
    @Test
    public void getAll() {
        // Получить все балансы
        checkStatus(get(Config.BALANCE_ALL), 200);
    }
    
    @Test
    public void getById() {
        // Получить баланс по ID
        Integer id = firstId(Config.BALANCE_ALL);
        if (id != null) {
            checkStatus(get(Config.BALANCE_BY_ID + id), 200);
        }
    }
    
    @Test
    public void update() {
        // Обновить баланс
        Integer id = firstId(Config.BALANCE_ALL);
        if (id != null) {
            checkStatusOneOf(
                put(Config.BALANCE_UPDATE + id, "{\"amount\":100.0}"), 
                200, 400
            );
        }
    }
}
