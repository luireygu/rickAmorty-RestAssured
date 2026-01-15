package test;
import assertions.commonAssertions;
import core_configuration.BaseTest;
import core_configuration.RestConfig_RickAndMorty;
import endPoints.endPoint_RickAndMory;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import request.requests_Get_RickAndMorty;

public class Test_Characters extends BaseTest {
    @Test
    public void testtoCharactersGeneral(){
        Response response = requests_Get_RickAndMorty.getCharacters();
        commonAssertions.assertStatus200(response);
        commonAssertions.assertJson(response);
        commonAssertions.assertResponseTime(response);
        response.body().prettyPrint();
    }

    @Test
    public void testtoCharactersGeneralWithEndPoint(){
    given()

    .when()
            .get(endPoint_RickAndMory.characters )
    .then()
            .log().all();
    }
    @Test
    public void testEndPointACharacter(){
       Response response = requests_Get_RickAndMorty.getCharactersById(1);
        commonAssertions.assertStatus200(response);
        commonAssertions.assertJson(response);
        commonAssertions.assertResponseTime(response);
        response.body().prettyPrint();
    }


}
