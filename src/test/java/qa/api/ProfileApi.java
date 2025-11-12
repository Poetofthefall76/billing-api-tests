package qa.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import qa.config.Config;
import qa.dto.request.CreateProfileRequest;

public class ProfileApi extends BaseApi {

    public ProfileApi(RequestSpecification spec) {
        super(spec);
    }

    public Response getAll() {
        return get(Config.PROFILE_ALL);
    }

    public Response getAllRemoved() {
        return get(Config.PROFILE_ALL_REMOVED);
    }

    public Response getById(Long id) {
        return get(Config.PROFILE_BY_ID + id);
    }

    public Response getByMsisdn(String msisdn) {
        return get(Config.PROFILE_BY_MSISDN + msisdn);
    }

    public Response create(String msisdn, Long pricePlanId, Long userId) {
        return post(Config.PROFILE_CREATE, CreateProfileRequest.builder()
                .msisdn(msisdn)
                .pricePlanId(pricePlanId)
                .userId(userId)
                .build());
    }

    public Response update(Long id, String msisdn, Long pricePlanId, Long userId) {
        return put(Config.PROFILE_UPDATE + id, CreateProfileRequest.builder()
                .msisdn(msisdn)
                .pricePlanId(pricePlanId)
                .userId(userId)
                .build());
    }

    public Response delete(Long id) {
        return delete(Config.PROFILE_DELETE + id);
    }
}
