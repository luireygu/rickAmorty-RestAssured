package test;

import assertions.commonAssertions;
import core_configuration.BaseTest;
import core_configuration.RestConfig_RickAndMorty;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import request.requests_Get_RickAndMorty;

public class Test_episode extends BaseTest {

    @Test
    public void testEpisodeendPoint() {
        Response response = requests_Get_RickAndMorty.getEpisodeById(1);
        commonAssertions.assertStatus200(response);
        commonAssertions.assertJson(response);
        commonAssertions.assertResponseTime(response);
        response.body().prettyPrint();
    }

}
