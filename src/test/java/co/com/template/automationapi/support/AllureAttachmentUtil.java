package co.com.template.automationapi.support;

import io.qameta.allure.Allure;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public class AllureAttachmentUtil {

    public static void attachSoapRequest(String xml) {
        Allure.addAttachment(
                "SOAP Request",
                "text/xml",
                new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)),
                ".xml"
        );
    }

    public static void attachSoapResponse(String xml) {
        Allure.addAttachment(
                "SOAP Response",
                "text/xml",
                new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)),
                ".xml"
        );
    }

    public static void attachEndpoint(String endpoint) {
        Allure.addAttachment(
                "Endpoint",
                "text/plain",
                endpoint
        );
    }
}