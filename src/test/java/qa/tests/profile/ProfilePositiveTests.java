package qa.tests.profile;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import qa.config.Config;
import qa.dto.response.ProfileResponse;
import qa.tests.BaseTest;
import qa.utils.MsisdnGenerator;

import static org.testng.Assert.*;

public class ProfilePositiveTests extends BaseTest {

    @Test
    public void getAll_200() {
        Response response = profileApi.getAll();
        assertStatus(response, 200);
        assertNotNull(response.jsonPath().getList("content"));
    }

    @Test
    public void getAllRemoved_200() {
        Response response = profileApi.getAllRemoved();
        assertStatus(response, 200);
        assertNotNull(response.jsonPath().getList("content"));
    }

    @Test
    public void create_validData_201() {
        String msisdn = MsisdnGenerator.generateUniqueMsisdn();
        Response response = profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        assertStatus(response, 201);
        
        ProfileResponse profile = extract(response, ProfileResponse.class);
        assertNotNull(profile.getId());
        assertEquals(profile.getMsisdn(), msisdn);
        assertNotNull(profile.getUser());
        assertEquals(profile.getUser().getId(), Config.DEFAULT_USER_ID);
        assertNotNull(profile.getPricePlan());
        assertEquals(profile.getPricePlan().getId(), Config.DEFAULT_PRICE_PLAN_ID);
        assertNotNull(profile.getBalance());
        assertNotNull(profile.getCounter());
        assertNotNull(profile.getCreatedAt());
        assertNotNull(profile.getUpdatedAt());
    }

    @Test
    public void getById_existing_200() {
        Long profileId = createProfileAndReturnId();
        Response response = profileApi.getById(profileId);
        assertStatus(response, 200);
        assertEquals(extract(response, ProfileResponse.class).getId(), profileId);
    }

    @Test
    public void getByMsisdn_existing_200() {
        String msisdn = MsisdnGenerator.generateUniqueMsisdn();
        createProfile(msisdn);
        Response response = profileApi.getByMsisdn(msisdn);
        assertStatus(response, 200);
        assertEquals(extract(response, ProfileResponse.class).getMsisdn(), msisdn);
    }

    @Test
    public void update_validData_200() {
        String originalMsisdn = MsisdnGenerator.generateUniqueMsisdn();
        Long profileId = createProfileAndReturnId(originalMsisdn);
        
        String newMsisdn = MsisdnGenerator.generateUniqueMsisdn();
        Long newPricePlanId = 1L;
        
        assertStatus(profileApi.update(profileId, newMsisdn, newPricePlanId, Config.DEFAULT_USER_ID), 200);
        
        Response getResponse = profileApi.getById(profileId);
        ProfileResponse updated = extract(getResponse, ProfileResponse.class);
        
        assertEquals(updated.getMsisdn(), newMsisdn);
        assertNotNull(updated.getPricePlan());
        assertEquals(updated.getPricePlan().getId(), newPricePlanId);
    }

    @Test
    public void delete_existing_200() {
        Long profileId = createProfileAndReturnId();
        assertStatus(profileApi.delete(profileId), 200);
        assertStatus(profileApi.getById(profileId), 404);
    }

    @Test
    public void create_multipleForSameUser_201() {
        String msisdn1 = MsisdnGenerator.generateUniqueMsisdn();
        String msisdn2 = MsisdnGenerator.generateUniqueMsisdn();
        
        Response response1 = profileApi.create(msisdn1, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        Response response2 = profileApi.create(msisdn2, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
        
        assertStatus(response1, 201);
        assertStatus(response2, 201);
        
        ProfileResponse profile1 = extract(response1, ProfileResponse.class);
        ProfileResponse profile2 = extract(response2, ProfileResponse.class);
        
        assertNotEquals(profile1.getId(), profile2.getId());
        assertEquals(profile1.getMsisdn(), msisdn1);
        assertEquals(profile2.getMsisdn(), msisdn2);
    }

    private Long createProfileAndReturnId() {
        return createProfileAndReturnId(MsisdnGenerator.generateUniqueMsisdn());
    }

    private Long createProfileAndReturnId(String msisdn) {
        return extract(profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID), ProfileResponse.class).getId();
    }

    private void createProfile(String msisdn) {
        profileApi.create(msisdn, Config.DEFAULT_PRICE_PLAN_ID, Config.DEFAULT_USER_ID);
    }
}
