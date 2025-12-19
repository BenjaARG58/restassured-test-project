package tests;

import org.junit.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetRequestTests extends BaseTest {

    @Test
    public void testGetSinglePost() {

        given()
                .log().all()
                .when()
                .get(TestConstants.POSTS_ENDPOINT + "/" + TestConstants.VALID_POST_ID)
                .then()
                .log().all()
                .statusCode(200)
                .body("id", equalTo(TestConstants.VALID_POST_ID))
                .body("title", notNullValue())
                .body("body", notNullValue())
                .time(lessThan(TestConstants.MAX_RESPONSE_TIME));
    }

}
