
> [!NOTE]
> Plantilla para proyectos de API Testing con Rest Assured

## Estructura del proyecto:

```
.github                                             |
  + workflows                                       | Github Actions workflows                         
.mvn                                                | Próximamente en implementación
  + wrapper                                         |
    + maven-wrapper.jar                             | Wrapper de maven
    + maven-wrapper.properties                      | Propiedades del wrapper de maven
src                                                 |
  + main                                            | Source main
    + java                                          |
        + co.com.template.automationapi             |

  + test                                            | Source test
    + java                                          | 
        + co.com.template.automationapi             |
            + runners                               |
                + CrudRunner.java                   | Clase ejecutable principal del proyecto
            + stepdefinitions                       | 
                + AwsSteps.java                     | Clase utilitaria que contiene el método Given para firmar la petición con AWS
                + CrudApiDefinition.java            | Clase donde se definen los métodos a partir del Gherkin                             
            + support                               |
                + Config.java                       | Clase para el llamado de variables globales AWS y Lambda
                + CustomRequestSpecification.java   | Clase para la configuracion de la peticion a nivel de los métodos de la API
                + EnvironmentValuesTask.java        | Clase para obtener las variables de entorno
                + RequestSignerAWS.java             | Clase para firmar la peticion con AWS Lambda URL

    + resources                                     |
        + data                                      |
            + productData.json                      | Archivo para el envío de datos a los requests de los métodos POST 
        + features
            + crud.feature                          | Archivo de definicion de los escenarios en Gherkin
        + schemas                                   |
            + allProductsSchema.json                | Esquema para validar el esquema/formato del json del GET all products
            + newProduct.json                       | Archivo para el envío de datos a los requests de los métodos POST
            + singleProductSchema.json              | Esquema para validar el esquema/formato del json del GET single, PUT y DELETE
            + updateProduct.json                    | Archivo para el envío de datos a los requests de los métodos PUT
        + junit-platform.properties                 | Configuracion de JUnit y Cucumber
.env.example                                        | Ejemplo de variables de entorno
.env                                                | Variables de entorno
.gitignore                                          | Archivos ignorados por git
mvnw                                                | Script de maven para sistemas Unix
mvnw.cmd                                            | Archivo de configuración mvn
pom.xml                                             | Archivo de configuración de plugins y dependencias propias del proyecto
README.md                                           | Documentacion del proyecto
settings.xml                                        | Configuracion de maven
sonar-project-custom.properties                     | Propiedades generales de Sonarcloud
```

## Requisitos:
- Java 23 o superior
- IDE Intellij IDEA
    * Plugins:
        - Cucumber
        - TestNG
        - Rest Assured
        - Allure
        - gson
        - cdimascio
        - amazonaws
        - json

## Comandos:
- Ejecución de los test: `./mvnw verify` ó `./mvnw clean test`
- Reporte en Allure: `./mvn allure:serve` y `./mvn allure:report`
- Para limpiar el proyecto: `./mvnw clean`
