package org.example.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;

import org.example.func.MathFunction;
import org.example.func.PositiveBranchFunction;
import org.example.log.Ln;
import org.example.log.Log10;
import org.example.log.Log2;
import org.example.log.Log3;
import org.example.log.Log5;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class LogSystemIntegrationTest {

    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void lnShouldMatchCsvTable() {
        MathFunction ln = new Ln();
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/ln.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), ln.calc(row.x(), eps).doubleValue(), 1e-7);
        }
    }

    @Test
    void log2ShouldMatchCsvTable() {
        MathFunction log2 = new Log2(new Ln());
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/log2.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), log2.calc(row.x(), eps).doubleValue(), 1e-7);
        }
    }

    @Test
    void log3ShouldMatchCsvTable() {
        MathFunction log3 = new Log3(new Ln());
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/log3.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), log3.calc(row.x(), eps).doubleValue(), 1e-7);
        }
    }

    @Test
    void log5ShouldMatchCsvTable() {
        MathFunction log5 = new Log5(new Ln());
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/log5.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), log5.calc(row.x(), eps).doubleValue(), 1e-7);
        }
    }

    @Test
    void log10ShouldMatchCsvTable() {
        MathFunction log10 = new Log10(new Ln());
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/log10.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), log10.calc(row.x(), eps).doubleValue(), 1e-7);
        }
    }

    @Test
    void positiveBranchShouldMatchCsvTable() {
        MathFunction ln = new Ln();
        MathFunction log2 = new Log2(ln);
        MathFunction log3 = new Log3(ln);
        MathFunction log5 = new Log5(ln);
        MathFunction log10 = new Log10(ln);

        MathFunction positiveBranch = new PositiveBranchFunction(log2, log3, log5, log10);

        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/positive_branch.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), positiveBranch.calc(row.x(), eps).doubleValue(), 1e-6);
        }
    }
}
