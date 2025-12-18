package com.qa.automation;

import org.testng.annotations.Test;

import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;

// STATIC IMPORTS are crucial for Rest Assured readability
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class BasicInterviewTests {

	/*
	 * String BaseURL = "https://reqres.in/api";
	 * 
	 * @Test(priority = 1) public void testStatudCode() { given().baseUri(BaseURL)
	 * .when().get("/users/2") .then().statusCode(403).log().status(); }
	 */
	String BaseURL = "https://jsonplaceholder.typicode.com";
	@Test(priority = 0)
	public void createUser() {
		String payload = "{\n" +
                "  \"title\": \"foo\",\n" +
                "  \"body\": \"bar\",\n" +
                "  \"userId\": 1\n" +
                "}";		
		given()
        .baseUri(BaseURL)
        .contentType("application/json")
        .body(payload)
    
    .when()
        .post("/posts") // This endpoint never blocks
    
    .then()
        .statusCode(201) // 201 Created
        .body("title", equalTo("foo"))
        .body("id", notNullValue()) // It will return an ID like 101
        .log().all();

	}
	@Test(priority = 1) 
	public void testStatudCode() 
	{ 
		given().baseUri(BaseURL)
		 .when().get("/posts/1") 
		 .then().statusCode(200)
		 .body("id", equalTo(1))
		 .log().status(); 
		}
	@Test(priority = 2) 
	public void delete() {
		given()
		.baseUri(BaseURL)
		.when().delete("/posts/1")
		.then().statusCode(200).log().all();
	}

	
	}
	

