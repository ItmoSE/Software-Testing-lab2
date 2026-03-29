package org.example.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;

import org.example.func.MathFunction;
import org.example.func.NegativeBranchFunction;
import org.example.func.PositiveBranchFunction;
import org.example.func.SystemFunction;
import org.example.log.Ln;
import org.example.log.Log10;
import org.example.log.Log2;
import org.example.log.Log3;
import org.example.log.Log5;
import org.example.trig.Cos;
import org.example.trig.Csc;
import org.example.trig.Sec;
import org.example.trig.Sin;
import org.example.trig.Tan;
import org.example.util.MathConfig;
import org.junit.jupiter.api.Test;

class FullSystemIntegrationTest {

    private final BigDecimal eps = MathConfig.DEFAULT_EPS;

    @Test
    void systemShouldMatchCsvTable() {
        MathFunction sin = new Sin();
        MathFunction cos = new Cos(sin);
        MathFunction tan = new Tan(sin, cos);
        MathFunction sec = new Sec(cos);
        MathFunction csc = new Csc(sin);

        MathFunction ln = new Ln();
        MathFunction log2 = new Log2(ln);
        MathFunction log3 = new Log3(ln);
        MathFunction log5 = new Log5(ln);
        MathFunction log10 = new Log10(ln);

        MathFunction negativeBranch = new NegativeBranchFunction(csc, sec, tan);
        MathFunction positiveBranch = new PositiveBranchFunction(log2, log3, log5, log10);
        MathFunction system = new SystemFunction(negativeBranch, positiveBranch);

        List<CsvTableSource.Row> rows = CsvTableSource.load("/tables/system.csv");

        for (CsvTableSource.Row row : rows) {
            assertEquals(row.expected().doubleValue(), system.calc(row.x(), eps).doubleValue(), 1e-6);
        }
    }
}
