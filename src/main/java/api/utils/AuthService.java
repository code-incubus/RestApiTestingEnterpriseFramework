package api.utils;

import io.restassured.RestAssured;

public class AuthService {

    public TokenResponse fetchToken() {
        return RestAssured
                .given()
                .formParam("client_id", ConfigReader.getPropertyOrEnv("client_id", "CLIENT_ID"))
                .formParam("client_secret", ConfigReader.getPropertyOrEnv("client_secret", "CLIENT_SECRET"))
                .formParam("grant_type", "client_credentials")
                //.post(ConfigReader.getProperty("auth.url")) - use when we have Oauth service up
                .post(ConfigReader.getPropertyOrEnv("auth.url", "AUTH_URL"))
                .as(TokenResponse.class);
    }
}
