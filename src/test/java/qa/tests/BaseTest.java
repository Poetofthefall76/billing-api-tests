package qa.tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import qa.api.BalanceApi;
import qa.api.CounterApi;
import qa.api.ProfileApi;
import qa.config.Config;
import qa.utils.AuthHelper;

import static org.testng.Assert.*;

public abstract class BaseTest {

    protected ProfileApi profileApi;
    protected BalanceApi balanceApi;
    protected CounterApi counterApi;

    @BeforeClass
    public void setup() {
        RequestSpecification spec = new RequestSpecBuilder()
                .setBaseUri(Config.BASE_URL)
                .addHeader("Authorization", "Bearer " + AuthHelper.getToken())
                .setContentType(ContentType.JSON)
                .build();
        
        profileApi = new ProfileApi(spec);
        balanceApi = new BalanceApi(spec);
        counterApi = new CounterApi(spec);
    }

    protected <T> T extract(Response response, Class<T> clazz) {
        return response.jsonPath().getObject("content", clazz);
    }

    protected void assertStatus(Response response, int expected) {
        assertEquals(response.statusCode(), expected, "Status code mismatch");
    }
}
