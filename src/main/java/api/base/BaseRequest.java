package api.base;

import api.utils.ConfigReader;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseRequest {

    private static final ThreadLocal<RequestSpecification> requestSpecThreadLocal = new ThreadLocal<>();

    public static RequestSpecification getRequestSpec(AuthType authType) {
        LogConfig logConfig = new LogConfig().blacklistHeader("Authorization");

        // 1. Inicijalizacija buildera sa zajedničkim filterima (Allure i Maskiranje)
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getPropertyOrEnv("base.url", "BASE_URL"))
                .setContentType(ContentType.JSON)
                .setConfig(io.restassured.RestAssured.config().logConfig(logConfig))
                .addFilter(new AllureRestAssured());

        // 2. Primena specifične autentifikacije
        switch (authType) {
            case BEARER:
                // Koristimo TokenManager koji si napravio, ne ConfigReader!
                //builder.addHeader("Authorization", "Bearer " + TokenManager.getToken()); kada se ima OAuth server
                builder.addHeader("Authorization", "Bearer " + ConfigReader.getPropertyOrEnv("api.token", "API_TOKEN"));
                break;
            case BASIC:
                String user = ConfigReader.getPropertyOrEnv("basic.user", "BASIC_USER");
                String pass = ConfigReader.getPropertyOrEnv("basic.pass", "BASIC_PASS");
                builder.setAuth(io.restassured.RestAssured.preemptive().basic(user, pass));
                break;
            case API_KEY:
                builder.addHeader("X-API-KEY", ConfigReader.getPropertyOrEnv("api.key.value", "API_KEY"));
                break;
            case NO_AUTH:
                break;
        }

        requestSpecThreadLocal.set(builder.build());
        return requestSpecThreadLocal.get();
    }

    public static void clear() {
        requestSpecThreadLocal.remove();
    }
}