package qa.tests.counter;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import qa.config.Config;
import qa.dto.response.CounterResponse;
import qa.dto.response.ProfileResponse;
import qa.tests.BaseTest;
import qa.utils.MsisdnGenerator;

import static org.testng.Assert.*;

public class CounterPositiveTests extends BaseTest {

    @Test
    public void getAll_200() {
        Response response = counterApi.getAll();
        assertStatus(response, 200);
        assertNotNull(response.jsonPath().getList("content"));
    }

    @Test
    public void getAllActive_200or204() {
        Response response = counterApi.getAllActive();
        assertTrue(response.statusCode() == 200 || response.statusCode() == 204);
        if (response.statusCode() == 200) {
            assertNotNull(response.jsonPath().getList("content"));
        }
    }

    @Test
    public void getById_existing_200() {
        Long profileId = createProfileAndReturnId();
        Response response = counterApi.getById(profileId);
        assertStatus(response, 200);
        
        CounterResponse counter = extract(response, CounterResponse.class);
        assertNotNull(counter.getId());
        assertNotNull(counter.getState());
        assertNotNull(counter.getStartDate());
        assertNotNull(counter.getEndDate());
    }

    @Test
    public void create_withProfile_200() {
        Long profileId = createProfileAndReturnId();
        Response response = counterApi.getById(profileId);
        assertStatus(response, 200);
        
        CounterResponse counter = extract(response, CounterResponse.class);
        assertNotNull(counter.getMegabyteCount());
        assertNotNull(counter.getSecondsCount());
        assertNotNull(counter.getSmsCount());
    }

    @Test
    public void create_initialValues_valid() {
        Long profileId = createProfileAndReturnId();
        CounterResponse counter = extract(counterApi.getById(profileId), CounterResponse.class);
        
        assertTrue(counter.getMegabyteCount() >= 0);
        assertTrue(counter.getSecondsCount() >= 0);
        assertTrue(counter.getSmsCount() >= 0);
    }

    private Long createProfileAndReturnId() {
        String msisdn = MsisdnGenerator.generateUniqueMsisdn();
        return extract(profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID), ProfileResponse.class).getId();
    }
}
