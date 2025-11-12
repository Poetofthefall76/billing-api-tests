package qa.tests.balance;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import qa.config.Config;
import qa.dto.response.BalanceResponse;
import qa.dto.response.ProfileResponse;
import qa.tests.BaseTest;
import qa.utils.MsisdnGenerator;

import static org.testng.Assert.*;

public class BalancePositiveTests extends BaseTest {

    @Test
    public void getAll_200() {
        Response response = balanceApi.getAll();
        assertStatus(response, 200);
        assertNotNull(response.jsonPath().getList("content"));
    }

    @Test
    public void getById_existing_200() {
        Long profileId = createProfileAndReturnId();
        Response response = balanceApi.getById(profileId);
        assertStatus(response, 200);
        BalanceResponse balance = extract(response, BalanceResponse.class);
        assertNotNull(balance.getId());
        assertNotNull(balance.getUpdatedAt());
    }

    @Test
    public void update_newAmount_200() {
        Long profileId = createProfileAndReturnId();
        Double newAmount = 500.75;
        
        assertStatus(balanceApi.update(profileId, newAmount), 200);
        
        BalanceResponse balance = extract(balanceApi.getById(profileId), BalanceResponse.class);
        assertEquals(balance.getAmount(), newAmount, 0.001);
    }

    @Test
    public void update_toZero_200() {
        Long profileId = createProfileAndReturnId();
        assertStatus(balanceApi.update(profileId, 0.0), 200);
        
        BalanceResponse balance = extract(balanceApi.getById(profileId), BalanceResponse.class);
        assertEquals(balance.getAmount(), 0.0, 0.001);
    }

    @Test
    public void update_multipleTimes_200() {
        Long profileId = createProfileAndReturnId();
        balanceApi.update(profileId, 100.0);
        balanceApi.update(profileId, 250.50);
        assertStatus(balanceApi.update(profileId, 999.99), 200);
        
        BalanceResponse balance = extract(balanceApi.getById(profileId), BalanceResponse.class);
        assertEquals(balance.getAmount(), 999.99, 0.001);
    }

    private Long createProfileAndReturnId() {
        String msisdn = MsisdnGenerator.generateUniqueMsisdn();
        return extract(profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID), ProfileResponse.class).getId();
    }
}
