package stepDefination;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddPlace;
import pojo.Location;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

public class StepDefination extends Utils {
	RequestSpecification res;
	ResponseSpecification resspec;
	Response response;
	TestDataBuild data = new TestDataBuild();
	static String place_Id;
	

	@Given("Add Place payload with  {string} {string} {string}")
	public void add_place_payload_with(String address, String language, String name) throws IOException {

		

		resspec = new ResponseSpecBuilder().expectStatusCode(200).build();

		res = given().spec(requestspecification()).body(data.addPlacePayload(address,language,name));

	}

	@When("the user calls {string} with a {string} HTTP request")
	public void the_user_calls_with_a_post_http_request(String resources,String method) {
		// Write code here that turns the phrase above into concrete actions
		
		APIResources resourceAPI=APIResources.valueOf(resources);//constructor will be called with value of resource which you pass
		System.out.println(resourceAPI.getResource());
		 switch (method.toUpperCase()) {
		    case "POST":
		        response = res.when().post(resourceAPI.getResource());
		        break;
		    case "GET":
		        response = res.when().get(resourceAPI.getResource());
		        break;
		    case "DELETE":
		        response = res.when().post(resourceAPI.getResource());
		        break;
		    default:
		        throw new IllegalArgumentException("Invalid HTTP Method: " + method);
		    }
	
		
	}

	@Then("the API call is successful with status code {int}")
	public void the_api_call_is_successful_with_status_code(Integer int1) {
		// Write code here that turns the phrase above into concrete actions
		assertEquals(response.getStatusCode(), 200);
	}

	@Then("the {string} in the response body is {string}")
	public void the_in_the_response_body_is(String keyvalue, String expecetdvalue) {
		// Write code here that turns the phrase above into concrete actions
		
		assertEquals(getJsonpath(response,keyvalue),expecetdvalue);

	}
	@Then("verify place_Id created map to {string} using {string}")
	public void verify_place_id_created_map_to_using(String expectedname,String resources) throws IOException {
	   //scenario -hit get api call with created place id
		place_Id=getJsonpath(response,"place_id");
		res = given().spec(requestspecification()).queryParam("place_id", place_Id);
		the_user_calls_with_a_post_http_request(resources,"GET");
		String name=getJsonpath(response,"name");
		assertEquals(name,expectedname);
	}
	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {
	    // Write code here that turns the phrase above into concrete actions
		res = given().spec(requestspecification()).body(data.deletedataPayload(place_Id));
	}

}
