package request;
import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import endPoints.endPoint_RickAndMory;


public class requests_Get_RickAndMorty {
    public static Response getAllEpisodes() {
        return given()
                .log().all()
                .when()
                .get(endPoint_RickAndMory.episode);
    }

    public static Response getEpisodeById(int id) {
        return given()
                .log().all()
                .when()
                .get(endPoint_RickAndMory.episode + "/" + id);
    }

    public static Response getCharacters (){
        return given()
                .log().all()
                .when()
                .get(endPoint_RickAndMory.characters);
    }
    public static Response getCharactersById(int id) {
        return given()
                .log().all()
                .when()
                .get(endPoint_RickAndMory.characters + "/" + id);
    }
}
