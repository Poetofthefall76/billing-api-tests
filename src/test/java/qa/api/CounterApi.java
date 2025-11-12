package qa.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import qa.config.Config;

public class CounterApi extends BaseApi {

    public CounterApi(RequestSpecification spec) {
        super(spec);
    }

    public Response getAll() {
        return get(Config.COUNTER_ALL);
    }

    public Response getAllActive() {
        return get(Config.COUNTER_ALL_ACTIVE);
    }

    public Response getById(Long id) {
        return get(Config.COUNTER_BY_ID + id);
    }
}
