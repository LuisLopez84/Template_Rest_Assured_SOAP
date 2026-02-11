package co.com.template.automationapi.support;

import com.amazonaws.DefaultRequest;
import com.amazonaws.Request;
import com.amazonaws.auth.AWS4Signer;
import com.amazonaws.auth.AWSSessionCredentials;
import com.amazonaws.http.HttpMethodName;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

import static io.restassured.RestAssured.given;

public class RequestSignerAWS {


    private static final Gson gson = new GsonBuilder().disableHtmlEscaping().create();

    private final String baseUrl;
    private final String path;
    private final String method;
    private final Map<String, String> parameters;
    private final Headers headers;
    private final String body;

    // ---------- Constructor que inicializa todo ----------
    public RequestSignerAWS(String baseUrl,
                            String endPoint,
                            String method,
                            Map<String, String> parameters,
                            Headers headers,
                            String request) {
        this.baseUrl = baseUrl;
        this.path = endPoint;
        this.method = method;
        this.parameters = (parameters != null) ? parameters : Collections.emptyMap();
        this.headers = (headers != null) ? headers : new Headers(new ArrayList<>());
        this.body = request;
    }

    // ---------- Ejecución firmada ----------
    public Response performAs() {

        // 1) Endpoint desde Config (ya no usamos EnvironmentValuesTask aquí)
        final String endpointLambda = Config.ENDPOINT_LAMBDA;

        // 2) Armado del payload que tu Lambda espera
        String jsonHeaders = gson.toJson(
                this.headers.asList().stream().collect(Collectors.toMap(Header::getName, Header::getValue))
        );
        String jsonParameters = gson.toJson(this.parameters);

        Map<String, Object> jsonMapLambda = new HashMap<>();
        jsonMapLambda.put("method", this.method);
        jsonMapLambda.put("url", this.baseUrl + this.path);
        jsonMapLambda.put("params", jsonParameters);
        jsonMapLambda.put("headers", jsonHeaders);
        if (this.body != null) {
            jsonMapLambda.put("data", this.body);
        }

        String jsonLambda = gson.toJson(jsonMapLambda)
                .replace("\\\"", "\"")
                .replace("\"{", "{")
                .replace("}\"", "}")
                .replace("\\", "");

        // 3) Crear request AWS y firmarla
        Request<Void> request = new DefaultRequest<>("lambda");
        request.setHttpMethod(HttpMethodName.POST);
        request.setEndpoint(URI.create(endpointLambda));
        InputStream str = new ByteArrayInputStream(jsonLambda.getBytes(StandardCharsets.UTF_8));
        request.setContent(str);

        AWSSessionCredentials credentials = new AWSSessionCredentials() {
            @Override public String getSessionToken() { return Config.AWS_SESSION_TOKEN; }
            @Override public String getAWSAccessKeyId() { return Config.AWS_ACCESS_KEY; }
            @Override public String getAWSSecretKey() { return Config.AWS_SECRET_KEY; }
        };

        AWS4Signer signer = new AWS4Signer();
        signer.setRegionName("us-east-1");
        signer.setServiceName(request.getServiceName());
        signer.sign(request, credentials);

        request.addHeader("Content-Type", "application/json");

        // 4) Enviar con Rest Assured (evitamos depender del orden de los headers)
        Response response = given()
                .headers(request.getHeaders())   // pasa el Map<String, String> firmado
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(jsonLambda)
                .when()
                .post(endpointLambda);

        return response;
    }
}