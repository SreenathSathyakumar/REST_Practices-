package com.qa.automation;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class RealDeleteTest {
	String baseURL = "https://restful-booker.herokuapp.com";
    int bookingId; // To store the ID of the created booking
    String token;  // To store the Auth Token
	@Test(priority = 1)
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

        bookingId = given()
            .baseUri(baseURL)
            .contentType("application/json")
            .body(payload)
        .when()
            .post("/booking")
        .then()
            .statusCode(200)
            .extract().path("bookingid"); // Save ID for later
            
        System.out.println("Created Booking ID: " + bookingId);
    }
	
	@Test(priority = 2)
    public void generateToken() {
        String creds = "{\"username\": \"admin\", \"password\": \"password123\"}";

        token = given()
            .baseUri(baseURL)
            .contentType(ContentType.JSON)
            .body(creds)
        .when()
            .post("/auth")
        .then()
            .statusCode(200)
            .extract().path("token"); // Save Token for later
            
        System.out.println("Generated Token: " + token);
    }
	
	@Test(priority = 3)
    public void deleteBooking() {
        given()
            .baseUri(baseURL)
            .contentType(ContentType.JSON)
            .header("Cookie", "token=" + token) // Pass token in Cookie header
        .when()
            .delete("/booking/" + bookingId)
        .then()
            .statusCode(201); // Restful Booker returns 201 Created on delete
            
        System.out.println("Deleted Booking ID: " + bookingId);
    }
	
	
	
	
	
	
	
}
