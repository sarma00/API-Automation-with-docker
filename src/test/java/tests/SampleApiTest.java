package tests;
import io.restassured.RestAssured;
import org.testng.annotations.Test;
import io.qameta.allure.Description;
import io.qameta.allure.Step;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class SampleApiTest {
    @Test(description = "Verify GET users API returns correct response")
    @Description("This test calls the reqres.in API and verifies the user list.")
    public void testGetUsers() {
        RestAssured.baseURI = "https://reqres.in";

        given()
                .when()
                .get("/api/users?page=2")
                .then()
                .statusCode(200)
                .body("data[0].id", equalTo(7));

        logResponse("Checked user id equals 7");
    }

    @Step("Logging response step: {0}")
    public void logResponse(String step) {
        // This step shows up in Allure report
    }
}
