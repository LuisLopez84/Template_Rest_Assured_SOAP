package co.com.template.automationapi.support;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

public class CsvUtils {

    public static List<Map<String, String>> readCsv(String path) {

        List<Map<String, String>> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String[] headers = br.readLine().split(",");
            String line;

            while ((line = br.readLine()) != null) {

                String[] values = line.split(",");
                Map<String, String> row = new HashMap<>();

                for (int i = 0; i < headers.length; i++) {
                    row.put(headers[i], values[i]);
                }

                data.add(row);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo CSV: " + e.getMessage(), e);
        }

        return data;
    }
}
