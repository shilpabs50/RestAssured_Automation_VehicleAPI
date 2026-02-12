package core;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class BaseAPI {

    protected static RequestSpecification requestSpec;

    static {

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("base.url"))
                .setContentType("application/json")
                .build();

        // Optional: Enable logging globally
        enableLoggingOfRequestAndResponseIfValidationFails();
    }
}
