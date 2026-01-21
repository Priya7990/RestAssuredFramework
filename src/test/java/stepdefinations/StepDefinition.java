package stepdefinations;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.junit.Assert;

import Resources.Payloads;
import Resources.ReusableMethods;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojoClasses.AddLocation;
import pojoClasses.LocationDetails;

public class StepDefinition {

    ResponseSpecification responseSpecification;
    RequestSpecification requestSpecification;
    String responseResult;
    JsonPath js;
    AddLocation location1;
    LocationDetails locationDetailsObj;
    Payloads payloadObj = new Payloads();
    ReusableMethods reusableMethods = new ReusableMethods();

    Response responseObject;

    public static String placeId;


    @Given("Create api request with {string} {string} {string} for adding a location")
    public void create_api_request_with_for_adding_a_location(String name, String phoneNumber, String address) throws IOException {
        // Write code here that turns the phrase above into concrete actions
        location1 =payloadObj.addLocationPayload(name,phoneNumber,address);
        requestSpecification = given().log().all().spec(reusableMethods.getRequestSpecification()).body(location1);
    }

    @When("perform {string} with {string} call with query parameters")
    public void performWithCallWithQueryParameters(String typeOfRequest, String httpMethod) {

        if(httpMethod.toUpperCase().contains("GET"))
            responseObject = requestSpecification.when().get("/maps/api/place/get/json");
        else if(httpMethod.toUpperCase().contains("POST")) {
            responseObject = requestSpecification.when().post("/maps/api/place/add/json");
            placeId = reusableMethods.getValueOfKeyInResponse(responseObject,"place_id");
        }
        else if(httpMethod.toUpperCase().contains("DELETE"))
            responseObject = requestSpecification.when().delete("/maps/api/place/delete/json");
        else
            responseObject = requestSpecification.when().put("/maps/api/place/update/json");

        System.out.println(responseObject.asString());

    }

    @Then("Verify {string} as {string}")
    public void verifyAs(String key, String expectedValue) {
       Assert.assertEquals(reusableMethods.getValueOfKeyInResponse(responseObject,key),expectedValue);
    }

    @Given("provide DeletePlace payload")
    public void createDeleteLocationPayload() throws IOException {
        // Write code here that turns the phrase above into concrete actions

        requestSpecification = given().log().all().spec(reusableMethods.getRequestSpecification()).body(payloadObj.DeleteLocationPayload(placeId));
    }

    @Then("Api response got success with status code 200")
    public void verifyStatus() {
        Assert.assertEquals(responseObject.getStatusCode(),200);
    }



}