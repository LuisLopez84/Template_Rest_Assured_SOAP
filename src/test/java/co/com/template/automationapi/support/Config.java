package co.com.template.automationapi.support;


public class Config {

    // URL base para las pruebas
    public static final String BASE_URL = EnvironmentValuesTask.getBaseUrl();

    // AWS
    public static final String AWS_ACCESS_KEY = EnvironmentValuesTask.getenv("AWS_ACCESS_KEY_ID");
    public static final String AWS_SECRET_KEY = EnvironmentValuesTask.getenv("AWS_SECRET_ACCESS_KEY");
    public static final String AWS_SESSION_TOKEN = EnvironmentValuesTask.getenv("AWS_SESSION_TOKEN");

    // Lambda
    public static final String ENDPOINT_LAMBDA = EnvironmentValuesTask.getenv("ENDPOINT_LAMBDA");

    // Ejemplo: otro servicio API
    public static final String SERVICE_USER = EnvironmentValuesTask.getenv("SERVICE_USER");
    public static final String SERVICE_PASSWORD = EnvironmentValuesTask.getenv("SERVICE_PASSWORD");
}