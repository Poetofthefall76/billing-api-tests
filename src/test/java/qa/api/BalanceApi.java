package qa.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import qa.config.Config;
import qa.dto.request.UpdateBalanceRequest;

public class BalanceApi extends BaseApi {

    public BalanceApi(RequestSpecification spec) {
        super(spec);
    }

    public Response getAll() {
        return get(Config.BALANCE_ALL);
    }

    public Response getById(Long id) {
        return get(Config.BALANCE_BY_ID + id);
    }

    public Response update(Long id, Double amount) {
        return put(Config.BALANCE_UPDATE + id, UpdateBalanceRequest.builder()
                .amount(amount)
                .build());
    }
}
