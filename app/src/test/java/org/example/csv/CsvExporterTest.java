package org.example.csv;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.example.func.MathFunction;
import org.example.trig.Sin;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class CsvExporterTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldExportCsvFile() throws Exception {
        MathFunction sin = new Sin();
        Path file = tempDir.resolve("sin.csv");

        CsvExporter.export(
                sin,
                new BigDecimal("0"),
                new BigDecimal("1"),
                new BigDecimal("0.5"),
                MathConfig.DEFAULT_EPS,
                file
        );

        assertTrue(Files.exists(file));

        List<String> lines = Files.readAllLines(file);
        assertEquals("x;result", lines.get(0));
        assertEquals(4, lines.size());
        assertTrue(lines.get(1).startsWith("0;"));
        assertTrue(lines.get(2).startsWith("0.5;"));
        assertTrue(lines.get(3).startsWith("1.0;") || lines.get(3).startsWith("1;"));
    }

    @Test
    void shouldThrowWhenStepIsNotPositive() {
        MathFunction sin = new Sin();
        Path file = tempDir.resolve("sin.csv");

        org.junit.jupiter.api.Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> CsvExporter.export(
                        sin,
                        new BigDecimal("0"),
                        new BigDecimal("1"),
                        BigDecimal.ZERO,
                        MathConfig.DEFAULT_EPS,
                        file
                )
        );
    }
}
