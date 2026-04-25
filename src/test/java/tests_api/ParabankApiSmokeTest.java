package tests_api;

import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

@Epic("Banking Application")
@Feature("API Smoke Tests")
public class ParabankApiSmokeTest {

    @Test
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verifica disponibilitatea documentatiei REST API Parabank")
    public void apiDocumentationShouldBeAvailable() {

        Allure.step("Trimitere request GET catre documentatia API");

        Response response = given()
                .relaxedHTTPSValidation()
                .redirects().follow(true)
                .when()
                .get(ConfigReader.get("api.docs.url"));

        System.out.println("API docs URL: " + ConfigReader.get("api.docs.url"));
        System.out.println("Status code API docs: " + response.statusCode());

        Allure.step("Verificare status code 200");

        Assert.assertEquals(
                response.statusCode(),
                200,
                "Documentatia API nu este disponibila!"
        );

        String responseBody = response.asString();

        Allure.step("Verificare continut documentatie API");

        Assert.assertTrue(
                responseBody.contains("Swagger") ||
                        responseBody.contains("swagger") ||
                        responseBody.contains("ParaBank") ||
                        responseBody.contains("api-docs"),
                "Raspunsul nu contine elemente specifice documentatiei API!"
        );

        System.out.println("API smoke test finalizat cu succes");
    }
}