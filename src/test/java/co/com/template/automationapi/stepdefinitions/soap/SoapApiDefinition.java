package co.com.template.automationapi.stepdefinitions.soap;

import co.com.template.automationapi.support.CsvUtils;
import co.com.template.automationapi.support.XmlTemplateUtils;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.nio.file.Files;
import java.nio.file.Paths;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import co.com.template.automationapi.support.XmlSchemaValidatorUtil;
import co.com.template.automationapi.support.AllureAttachmentUtil;
import co.com.template.automationapi.support.AllureSteps;

public class SoapApiDefinition {

    private RequestSpecification request;
    private Response response;
    private String endpoint;
    private String xmlTemplate;

    @Given("el endpoint SOAP {string}")
    public void el_endpoint_soap(String endpoint) {
        this.endpoint = endpoint;
    }

    @And("el body SOAP desde el archivo {string}")
    public void el_body_soap_desde_el_archivo(String path) throws Exception {
        xmlTemplate = new String(
                Files.readAllBytes(Paths.get("src/test/resources/" + path))
        );
    }

    @And("los datos desde el archivo CSV {string} fila {int}")
    public void los_datos_desde_el_archivo_csv(String csvPath, int rowIndex) {
        var rows = CsvUtils.readCsv("src/test/resources/" + csvPath);
        var data = rows.get(rowIndex);
        String finalXml = XmlTemplateUtils.replaceVariables(xmlTemplate, data);
        System.out.println("===== XML ENVIADO (fila " + rowIndex + ") =====");
        System.out.println(finalXml);
        System.out.println("=======================");
        AllureSteps.endpoint(endpoint);
        AllureSteps.soapRequest(finalXml);
        request = given()
                .header("Content-Type", "text/xml; charset=UTF-8")
                .body(finalXml);
    }

    @When("ejecuto el servicio SOAP")
    public void ejecuto_el_servicio_soap() {
        response = request.when()
                .post(endpoint)
                .then()
                .extract().response();
        String responseXml = response.asString();
        System.out.println("===== RESPONSE XML =====");
        System.out.println(responseXml);

        AllureSteps.soapResponse(response.asString());
    }

    @Then("el código de estado debe ser {int}")
    public void el_codigo_de_estado_debe_ser(Integer status) {
        response.then().statusCode(status);
    }

    @And("la respuesta SOAP debe contener {string}")
    public void la_respuesta_soap_debe_contener(String texto) {
        assertThat(response.asString(), containsString(texto));
    }

    @And("la respuesta SOAP debe cumplir el esquema {string}")
    public void la_respuesta_soap_debe_cumplir_el_esquema(String xsdPath) {

        String responseXml = response.asString();

        XmlSchemaValidatorUtil.validateXml(
                responseXml,
                "src/test/resources/" + xsdPath
        );
    }
}

