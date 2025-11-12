package qa.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public abstract class BaseApi {

    protected final RequestSpecification spec;

    protected BaseApi(RequestSpecification spec) {
        this.spec = spec;
    }

    protected Response get(String path) {
        return given().spec(spec).get(path);
    }

    protected Response post(String path, Object body) {
        return given().spec(spec).body(body).post(path);
    }

    protected Response put(String path, Object body) {
        return given().spec(spec).body(body).put(path);
    }

    protected Response delete(String path) {
        return given().spec(spec).delete(path);
    }
}
