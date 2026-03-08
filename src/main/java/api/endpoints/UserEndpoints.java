package api.endpoints;

import api.base.AuthType;
import api.base.BaseRequest;
import api.models.User;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserEndpoints {

    public static Response createUser(User payload) {
        return given()
                .spec(BaseRequest.getRequestSpec(AuthType.BEARER))
                .body(payload)
                .when()
                .post(Routes.USERS);
    }

    public static Response getUserById(int userId) {
        return given()
                .spec(BaseRequest.getRequestSpec(AuthType.BEARER))
                .when()
                .get(Routes.USER_BY_ID, userId);  // {id} se zamenjuje sa userId
    }

    public static Response updateUser(int userId, User payload) {
        return given()
                .spec(BaseRequest.getRequestSpec(AuthType.BEARER))
                .body(payload)
                .when()
                .put(Routes.USER_BY_ID, userId);
    }

    public static Response deleteUser(int userId) {
        return given()
                .spec(BaseRequest.getRequestSpec(AuthType.BEARER))
                .when()
                .delete(Routes.USER_BY_ID, userId);
    }

    public static Response getPosts() {
        return given()
                .spec(BaseRequest.getRequestSpec(AuthType.NO_AUTH))
                .when()
                .get(Routes.POSTS);
    }
}