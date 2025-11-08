package qa.tests;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import qa.config.Config;

import java.util.Map;

//  Тесты для профилей абонентов.
//  Каждый тест независим от других.
public class ProfileTests extends BaseTest {

    @Test
    public void getAllProfiles() {
        checkStatus(get(Config.PROFILE_ALL), 200);
    }

    @Test
    public void getAllRemovedProfiles() {
        checkStatus(get(Config.PROFILE_ALL_REMOVED), 200);
    }

    @Test
    public void createProfile() {
        String phone = newPhone();
        Map<String, Object> body = json(phone);

        Response response = post(Config.PROFILE_CREATE, body);
        checkStatus(response, 201);
    }

    @Test
    public void getProfileById() {
        // Создаем профиль и получаем его по ID
        int profileId = createProfileAndGetId();
        checkStatus(get(Config.PROFILE_BY_ID + profileId), 200);
    }

    @Test
    public void getProfileByMsisdn() {
        // Создаем профиль и получаем его по номеру телефона
        String phone = newPhone();
        createProfileAndGetId(phone);
        checkStatus(get(Config.PROFILE_BY_MSISDN + phone), 200);
    }

    @Test
    public void updateProfile() {
        // Создаем профиль, затем обновляем его
        String phone = newPhone();
        int profileId = createProfileAndGetId(phone);

        // Обновляем тарифный план
        Map<String, Object> updatedBody = json(phone, 1, 1);
        checkStatus(put(Config.PROFILE_UPDATE + profileId, updatedBody), 200);
    }

    @Test
    public void deleteProfile() {
        // Создаем профиль, затем удаляем его
        int profileId = createProfileAndGetId();
        checkStatusOneOf(delete(Config.PROFILE_DELETE + profileId), 200, 204);
    }

    /**
     * Вспомогательный метод для создания профиля и получения его ID.
     * @return ID созданного профиля
     */
    private int createProfileAndGetId() {
        return createProfileAndGetId(newPhone());
    }

    /**
     * Вспомогательный метод для создания профиля с указанным телефоном и получения его ID.
     * @param phone номер телефона
     * @return ID созданного профиля
     */
    private int createProfileAndGetId(String phone) {
        Map<String, Object> body = json(phone);
        Response response = post(Config.PROFILE_CREATE, body);
        checkStatus(response, 201);
        return number(response, "content.id");
    }
}
