package assertions;

import io.restassured.response.Response;

import static org.hamcrest.Matchers.*;

public class commonAssertions {

    public static void assertStatus200(Response response) {
        response.then().statusCode(200);
    }

    public static void assertJson(Response response) {
        response.then().contentType("application/json");
    }

    public static void assertResponseTime(Response response) {
        response.then().time(lessThan(3000L));
    }
}
