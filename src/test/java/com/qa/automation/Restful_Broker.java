package com.qa.automation;

import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class Restful_Broker {

	String BaseURI = "https://restful-booker.herokuapp.com";
	String authToken= "";
	String bookingId="";
	@Test
	public void authToken() {
		String cred = "{\"username\": \"admin\", \"password\" : \"password123\"}";
		authToken = given().
			baseUri(BaseURI)
				//.header("User-Agent", "PostmanRuntime/7.29.0")
				.contentType(ContentType.JSON)
				.body(cred)
				.when()
				.post("/auth")
				.then()
				.log().all()
				 .statusCode(200)
				 .extract().path("token");
		System.out.println("Step 1 - Token Generated: " + authToken);
	}
	
	@Test(priority = 2)
	public void createBooking() {
		String payload = "{\n" +
                "    \"firstname\" : \"Sreenath\",\n" +
                "    \"lastname\" : \"QA\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2024-01-01\",\n" +
                "        \"checkout\" : \"2024-01-02\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}";
		
		bookingId =	given()
		  .baseUri(BaseURI)
		  .contentType(ContentType.JSON)
		  .body(payload)
		.when()
		   .post("/booking")
		.then()
		    .log().all()
		    .statusCode(200)
		    .extract().path("bookingid");
		   
		System.out.println("Step 2 - Booking ID Generated: " + bookingId);
	}
	
	
}
