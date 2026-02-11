package co.com.template.automationapi.support;


import io.github.cdimascio.dotenv.Dotenv;

public class EnvironmentValuesTask {
    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing() // no explota si falta el archivo .env
            .load();

    // Permite obtener cualquier variable de entorno
    public static String getenv(String key) {
        String value = System.getenv(key); // primero busca en variables del sistema
        if (value == null) {
            value = dotenv.get(key); // si no, busca en .env
        }
        return value;
    }

    // Método específico para la baseUrl
    public static String getBaseUrl() {
        return getenv("BASE_URL");
    }
}