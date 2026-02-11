package co.com.template.automationapi.stepdefinitions;

import co.com.template.automationapi.support.RequestSignerAWS;
import io.cucumber.java.en.When;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import java.util.Collections;

public class AwsSteps {
    private Response response;

    @When("realizo una petición firmada a {string}")
    public void realizo_peticion_firmada(String endpoint) {
        RequestSignerAWS signer = new RequestSignerAWS(
                "https://tuapi.execute-api.us-east-1.amazonaws.com",
                endpoint,
                "POST",
                Collections.emptyMap(),
                new Headers(),
                "{\"message\":\"Hola AWS\"}"
        );
        response = signer.performAs();
        response.then().statusCode(200);
    }
}