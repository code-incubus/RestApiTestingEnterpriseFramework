package api.tests;

import api.base.BaseRequest;
import api.base.AuthType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class MockTests extends BaseTest {

    @Test
    public void testGetUserFromMock() {
        Response response = given()
                .spec(BaseRequest.getRequestSpec(AuthType.BEARER))
                .get("/public/v2/users/1");

        response.then()
                .statusCode(200)
                .body("name", equalTo("Mock User 96"));
    }
}