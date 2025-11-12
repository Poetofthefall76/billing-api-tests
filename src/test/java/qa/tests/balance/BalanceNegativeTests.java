package qa.tests.balance;

import org.testng.annotations.Test;
import qa.tests.BaseTest;

public class BalanceNegativeTests extends BaseTest {

    @Test
    public void getById_notFound_404() {
        assertStatus(balanceApi.getById(999999L), 404);
    }

    @Test
    public void update_negativeAmount_400() {
        assertStatus(balanceApi.update(1L, -100.0), 400);
    }

    @Test
    public void update_nullAmount_400() {
        assertStatus(balanceApi.update(1L, (Double) null), 400);
    }

    @Test
    public void update_nonExistent_400() {
        assertStatus(balanceApi.update(999999L, 100.0), 400);
    }

    @Test
    public void getById_invalidId_404() {
        assertStatus(balanceApi.getById(0L), 404);
    }
}
