package org.example.integration;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public final class CsvTableSource {

    private CsvTableSource() {
    }

    public record Row(BigDecimal x, BigDecimal expected) {
    }

    public static List<Row> load(String resourcePath) {
        InputStream inputStream = CsvTableSource.class.getResourceAsStream(resourcePath);
        if (inputStream == null) {
            throw new IllegalArgumentException("Resource not found: " + resourcePath);
        }

        List<Row> rows = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            boolean headerSkipped = false;

            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                if (!headerSkipped) {
                    headerSkipped = true;
                    continue;
                }

                String[] parts = line.split("[;,]");
                if (parts.length < 2) {
                    continue;
                }

                BigDecimal x = new BigDecimal(parts[0].trim());
                BigDecimal expected = new BigDecimal(parts[1].trim());

                rows.add(new Row(x, expected));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read CSV resource: " + resourcePath, e);
        }

        return rows;
    }
}
