package stepdefinations;

import io.cucumber.java.Before;
import io.restassured.response.Response;
import utils.TestContext;
import Resources.Payloads;
import Resources.ReusableMethods;
import static io.restassured.RestAssured.given;
import java.io.IOException;

public class Hooks {

    private TestContext testContext;
    ReusableMethods reusableMethods = new ReusableMethods();
    Payloads payloads = new Payloads();

    public Hooks(TestContext testContext) {
        this.testContext = testContext;
    }

    @Before("@DeleteLocation")
    public void before_delete_scenario() throws IOException {

        if (testContext.getPlaceId() == null) {

            Response response = given()
                    .spec(reusableMethods.getRequestSpecification())
                    .body(payloads.addLocationPayload(
                            "Priya","8309097506","Chennai"))
                    .when()
                    .post("/maps/api/place/add/json");

            testContext.setPlaceId(
                    reusableMethods.getValueOfKeyInResponse(response,"place_id")
            );
        }
    }
}
