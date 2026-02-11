@soap
Feature: Consumo WS Calculator

  Scenario Outline: Consumo servicio SOAP Calculadora
    Given el endpoint SOAP "http://www.dneonline.com/calculator.asmx"
    And el body SOAP desde el archivo "soap/addCalculator.xml"
    And los datos desde el archivo CSV "data/calculatorData.csv" fila <row>
    When ejecuto el servicio SOAP
    Then el código de estado debe ser 200
    And la respuesta SOAP debe contener "Add"
  Examples:
    | row |
    | 0   |
    | 1   |
    | 2   |

#    And la respuesta SOAP debe cumplir el esquema "schemas/xml/addCalculator.xsd"