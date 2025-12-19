package tests;

import org.junit.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PostRequestTests extends BaseTest {

    @Test
    public void testCreatePost() {

        String body = "{\n" +
                "  \"title\": \"test\",\n" +
                "  \"body\": \"rest assured\",\n" +
                "  \"userId\": 1\n" +
                "}";

        given()
                .log().all()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(TestConstants.POSTS_ENDPOINT)
                .then()
                .log().all()
                .statusCode(201)
                .body("title", equalTo("test"))
                .time(lessThan(TestConstants.MAX_RESPONSE_TIME));
    }

}
