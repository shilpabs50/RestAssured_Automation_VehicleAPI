package clients;


import core.BaseAPI;
import io.restassured.response.Response;
import models.Vehicle;

import static io.restassured.RestAssured.given;

public class VehicleClient extends BaseAPI {

    public Response createVehicle(Vehicle vehicle) {

        return given()
        		.log().all()
                .spec(requestSpec)
                .body(vehicle)
                .when()
                .post("/vehicles")
                .then()
                .log().all()
                .extract()
                .response();
    }
}

