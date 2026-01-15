package test;
import core_configuration.BaseTest;
import core_configuration.RestConfig_RickAndMorty;
import org.junit.jupiter.api.Test;
import endPoints.endPoint_RickAndMory;
import static io.restassured.RestAssured.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class Test_location extends BaseTest {

    @Test
    public void testlocationRickAndMortyAll(){
        given()

        .when()
                .get(endPoint_RickAndMory.location)
        .then()
                .log().all();
    }
    @Test
    public void testlocationRickAndMortyOne(){
        String idLocation = "10";
        given()

        .when()
                .get(endPoint_RickAndMory.location +"/" +idLocation)
        .then()
                .log().all();

    }
    @Test
    public void testValidationRickAndMortyOne(){
        String idLocation = "10";
        given()

                .when()
                    .get(endPoint_RickAndMory.location +"/" +idLocation)
                .then()
                    .log().all()
                    .body("type",equalTo("Planet"))
                    .body("name",equalTo("Venzenulon 7"))
                ;

    }

}
