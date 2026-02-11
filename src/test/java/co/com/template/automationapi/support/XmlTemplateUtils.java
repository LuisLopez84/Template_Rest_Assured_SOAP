package co.com.template.automationapi.support;

import java.util.Map;

public class XmlTemplateUtils {

    public static String replaceVariables(String xmlTemplate,
                                          Map<String, String> data) {

        String xml = xmlTemplate;

        for (Map.Entry<String, String> entry : data.entrySet()) {
            xml = xml.replace("${" + entry.getKey() + "}", entry.getValue());
        }

        return xml;
    }
}