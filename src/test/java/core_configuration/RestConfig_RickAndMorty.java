package core_configuration;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import org.junit.jupiter.api.BeforeAll;

import static org.hamcrest.Matchers.lessThan;

public class RestConfig_RickAndMorty {

    @BeforeAll
    public static void setup(){
        RestAssured.requestSpecification = new RequestSpecBuilder()
                .setBaseUri("https://rickandmortyapi.com")
                .setBasePath("/api")
                .setContentType("application/Json")
                .addHeader("Accept", "application/json")
                .build();
        /*
        RestAssured.responseSpecification = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType("application/json")
                .expectResponseTime(lessThan(30000L))
                .build();
        */
    }

}
