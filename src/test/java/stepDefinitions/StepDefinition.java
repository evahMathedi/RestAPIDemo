package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
import resources.TestData;
import resources.Utils;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

public class StepDefinition extends Utils {
    RequestSpecification reqSpec;
    ResponseSpecification res;
    Response response;
    static String placeId; //if you make the variable static, all particular test cases will
                            // refer to the same variable

    TestData data = new TestData();

    @Given("Add Place Payload with {string} {string} {string}")
    public void add_place_payload_with(String name, String language, String address) throws IOException {

        reqSpec = given().spec(requestSpecification()).body(data.addPlacePayload(name, language, address));


    }
    @When("User calls {string} with {string} HTTP request")
    public void user_calls_with_http_request(String resource, String httpMethod) {
        // Write code here that turns the phrase above into concrete actions
        APIResources apiResource = APIResources.valueOf(resource);

        res = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON).build();

        if(httpMethod.equalsIgnoreCase("POST"))
            response = reqSpec.when().post(apiResource.getResource());
        else if(httpMethod.equalsIgnoreCase("GET")){
            response = reqSpec.when().post(apiResource.getResource());

        }
    }

    @Then("The API call is successful with a status code of {int}")
    public void the_api_call_is_successful_with_a_status_code_of(Integer int1) {
        // Write code here that turns the phrase above into concrete actions
        assertEquals(response.getStatusCode(), 200);

    }
    @Then("The {string} in the response body is {string}")
    public void the_is_the_response_body_is(String key, String value) {
        // Write code here that turns the phrase above into concrete actions

        assertEquals(getJsonPath(response, key), value);
    }

    @Then("verify placeId created maps to {string} using {string}")
    public void verify_place_id_created_maps_to_using(String expectedName, String resource) throws IOException {

        // Get the place_id from the json response
        placeId = getJsonPath(response, "place_id");

        // send a get request
        reqSpec = given().spec(requestSpecification()).queryParam("place_id", placeId);
        user_calls_with_http_request(resource, "GET");
        String name = getJsonPath(response, "name");
        assertEquals(name, expectedName);
    }

    @Given("DeletePlace Payload")
    public void delete_place_payload() throws IOException {
        // Write code here that turns the phrase above into concrete actions
        reqSpec = given().spec(requestSpecification()).body(data.deletePlacePayload(placeId));

    }



}
