package org.example.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;

import org.example.func.MathFunction;
import org.example.func.NegativeBranchFunction;
import org.example.trig.Cos;
import org.example.trig.Csc;
import org.example.trig.Sec;
import org.example.trig.Sin;
import org.example.trig.Tan;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class TrigSystemIntegrationTest {

    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void sinShouldMatchCsvTable() {
        MathFunction sin = new Sin();
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/sin.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), sin.calc(row.x(), eps).doubleValue(), 1e-7);
        }
    }

    @Test
    void cosShouldMatchCsvTable() {
        MathFunction sin = new Sin();
        MathFunction cos = new Cos(sin);
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/cos.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), cos.calc(row.x(), eps).doubleValue(), 1e-7);
        }
    }

    @Test
    void tanShouldMatchCsvTable() {
        MathFunction sin = new Sin();
        MathFunction cos = new Cos(sin);
        MathFunction tan = new Tan(sin, cos);
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/tan.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), tan.calc(row.x(), eps).doubleValue(), 1e-6);
        }
    }

    @Test
    void secShouldMatchCsvTable() {
        MathFunction sin = new Sin();
        MathFunction cos = new Cos(sin);
        MathFunction sec = new Sec(cos);
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/sec.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), sec.calc(row.x(), eps).doubleValue(), 1e-6);
        }
    }

    @Test
    void cscShouldMatchCsvTable() {
        MathFunction sin = new Sin();
        MathFunction csc = new Csc(sin);
        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/csc.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), csc.calc(row.x(), eps).doubleValue(), 1e-6);
        }
    }

    @Test
    void negativeBranchShouldMatchCsvTable() {
        MathFunction sin = new Sin();
        MathFunction cos = new Cos(sin);
        MathFunction tan = new Tan(sin, cos);
        MathFunction sec = new Sec(cos);
        MathFunction csc = new Csc(sin);

        MathFunction negativeBranch = new NegativeBranchFunction(csc, sec, tan);

        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/negative_branch.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), negativeBranch.calc(row.x(), eps).doubleValue(), 1e-6);
        }
    }
}
