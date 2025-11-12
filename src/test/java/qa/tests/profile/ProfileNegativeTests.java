package qa.tests.profile;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import qa.config.Config;
import qa.dto.response.ProfileResponse;
import qa.tests.BaseTest;
import qa.utils.MsisdnGenerator;

public class ProfileNegativeTests extends BaseTest {

    @Test
    public void create_invalidMsisdn_400() {
        Response response = profileApi.create("123456", Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        assertStatus(response, 400);
    }

    @Test
    public void create_wrongPrefix_400() {
        Response response = profileApi.create("996801234567", Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        assertStatus(response, 400);
    }

    @Test
    public void create_tooShortMsisdn_400() {
        Response response = profileApi.create("99680123456", Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        assertStatus(response, 400);
    }

    @Test
    public void create_tooLongMsisdn_400() {
        Response response = profileApi.create("9968012345678", Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        assertStatus(response, 400);
    }

    @Test
    public void create_duplicate_400() {
        String msisdn = MsisdnGenerator.generateUniqueMsisdn();
        assertStatus(profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID), 201);
        assertStatus(profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID), 400);
    }

    @Test
    public void create_nullMsisdn_400() {
        Response response = profileApi.create(null, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        assertStatus(response, 400);
    }

    @Test
    public void create_invalidPricePlanId_404() {
        Response response = profileApi.create(MsisdnGenerator.generateUniqueMsisdn(), 999999L, Config.DEFAULT_USER_ID);
        assertStatus(response, 404);
    }

    @Test
    public void create_invalidUserId_404() {
        Response response = profileApi.create(MsisdnGenerator.generateUniqueMsisdn(), Config.DEFAULT_PRICE_PLAN_ID, 999999L);
        assertStatus(response, 404);
    }

    @Test
    public void getById_nonExistent_404() {
        assertStatus(profileApi.getById(999999L), 404);
    }

    @Test
    public void getByMsisdn_nonExistent_200() {
        assertStatus(profileApi.getByMsisdn("996801111111"), 200);
    }

    @Test
    public void update_nonExistent_404() {
        Response response = profileApi.update(999999L, MsisdnGenerator.generateUniqueMsisdn(), 
                Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        assertStatus(response, 404);
    }

    @Test
    public void update_invalidMsisdn_400() {
        String msisdn = MsisdnGenerator.generateUniqueMsisdn();
        Response createResponse = profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        Long profileId = extract(createResponse, ProfileResponse.class).getId();
        assertStatus(profileApi.update(profileId, "123", Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID), 400);
    }

    @Test
    public void delete_nonExistent_204() {
        assertStatus(profileApi.delete(999999L), 204);
    }

    @Test
    public void delete_alreadyDeleted_204() {
        String msisdn = MsisdnGenerator.generateUniqueMsisdn();
        Response createResponse = profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        Long profileId = extract(createResponse, ProfileResponse.class).getId();
        profileApi.delete(profileId);
        assertStatus(profileApi.delete(profileId), 204);
    }
}
