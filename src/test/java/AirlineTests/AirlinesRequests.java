package AirlineTests;

import core.BaseAPI;
import io.restassured.response.Response;
import models.Vehicle;
import testdata.VehicleTestDataUsingFaker;
import testdata.VehicleTestDefaultDataBuilder;

import org.testng.Assert;
import org.testng.annotations.Test;

import clients.VehicleClient;

import static io.restassured.RestAssured.given;

public class AirlinesRequests {
	
	
//	public void CreateAirLine() {
//		
//		Response response =RestAssured.given().log().all()
//		.baseUri("https://fake.jsonmockapi.com/vehicles")
//		.contentType(ContentType.JSON)
//		.body("{\r\n"
//				+ "    \"manufacturer\": \"Land Rover\",\r\n"
//				+ "    \"model\": \"Expedition\",\r\n"
//				+ "    \"year\": 2016,\r\n"
//				+ "    \"vin\": \"MMKT6C48HJSX11163\",\r\n"
//				+ "    \"color\": \"orange\",\r\n"
//				+ "    \"price\": 498.46\r\n"
//				+ "}")
//		.post()
//		  .then()
//		  .log().all().extract().response();
//		
//		Assert.assertEquals(response.statusCode(), 201);
//		
//	
//		
//	}
	
	
	
	@Test
	public void CreateAirLineSpec() {
		
//		String payload = "{\"manufacturer\": \"Land Rover\",\r\n"
//				+ "    \"model\": \"Expedition\",\r\n"
//				+ "    \"year\": 2016,\r\n"
//				+ "    \"vin\": \"MMKT6C48HJSX11163\",\r\n"
//				+ "    \"color\": \"orange\",\r\n"
//				+ "    \"price\": 498.46}";
		
		
		
//using default values which helps in happy path validation, one or more values can be overridden for negative testing
		
		//Vehicle vehicle = new VehicleTestDefaultDataBuilder().build();	
		
		Vehicle vehicle = new VehicleTestDataUsingFaker().build(); // data layer - builds data		
		
		VehicleClient vehicleClient = new VehicleClient(); // client/api layer - executes test and returns response
		Response response = vehicleClient.createVehicle(vehicle);		
			
		Assert.assertEquals(response.statusCode(), 201); // test layer orchestrates 
		
	
		
	}
	
	


}
