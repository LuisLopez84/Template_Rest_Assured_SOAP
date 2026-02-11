package co.com.template.automationapi.support;

import io.qameta.allure.Step;

public class AllureSteps {

    @Step("SOAP Request")
    public static void soapRequest(String xml) {
        AllureAttachmentUtil.attachSoapRequest(xml);
    }

    @Step("SOAP Response")
    public static void soapResponse(String xml) {
        AllureAttachmentUtil.attachSoapResponse(xml);
    }

    @Step("Endpoint")
    public static void endpoint(String endpoint) {
        AllureAttachmentUtil.attachEndpoint(endpoint);
    }
}