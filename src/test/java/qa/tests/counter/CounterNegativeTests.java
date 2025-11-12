package qa.tests.counter;

import org.testng.annotations.Test;
import qa.tests.BaseTest;

public class CounterNegativeTests extends BaseTest {

    @Test
    public void getById_notFound_404() {
        assertStatus(counterApi.getById(999999L), 404);
    }

    @Test
    public void getById_invalidId_404() {
        assertStatus(counterApi.getById(0L), 404);
    }

    @Test
    public void getById_negativeId_404() {
        assertStatus(counterApi.getById(-1L), 404);
    }
}
