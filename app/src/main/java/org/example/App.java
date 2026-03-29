package org.example;

import org.example.csv.CsvExporter;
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

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;

public class App {

  public static void main(String[] args) {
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
    MathFunction systemFunction = new SystemFunction(negativeBranch, positiveBranch);

    BigDecimal eps = MathConfig.DEFAULT_EPS;

    System.out.println("=== Lab 2 demo ===");

    printValue("sin(-1)", sin, "-1", eps);
    printValue("cos(-1)", cos, "-1", eps);
    printValue("tan(-1)", tan, "-1", eps);
    printValue("sec(-1)", sec, "-1", eps);
    printValue("csc(-1)", csc, "-1", eps);

    printValue("ln(2)", ln, "2", eps);
    printValue("log2(8)", log2, "8", eps);
    printValue("log3(9)", log3, "9", eps);
    printValue("log5(25)", log5, "25", eps);
    printValue("log10(100)", log10, "100", eps);

    printValue("negativeBranch(-1)", negativeBranch, "-1", eps);
    printValue("positiveBranch(2)", positiveBranch, "2", eps);
    printValue("system(-1)", systemFunction, "-1", eps);
    printValue("system(2)", systemFunction, "2", eps);

    Path exportDir = Path.of("csv");

    try {
      Files.createDirectories(exportDir);

      exportFunction("sin", sin, new BigDecimal("-3"), BigDecimal.ZERO, new BigDecimal("0.25"), eps, exportDir);
      exportFunction("cos", cos, new BigDecimal("-3"), BigDecimal.ZERO, new BigDecimal("0.25"), eps, exportDir);
      exportFunction("tan", tan, new BigDecimal("-3"), BigDecimal.ZERO, new BigDecimal("0.25"), eps, exportDir);
      exportFunction("sec", sec, new BigDecimal("-3"), BigDecimal.ZERO, new BigDecimal("0.25"), eps, exportDir);
      exportFunction("csc", csc, new BigDecimal("-3"), BigDecimal.ZERO, new BigDecimal("0.25"), eps, exportDir);

      exportFunction("ln", ln, new BigDecimal("0.25"), new BigDecimal("3"), new BigDecimal("0.25"), eps, exportDir);
      exportFunction("log2", log2, new BigDecimal("0.25"), new BigDecimal("3"), new BigDecimal("0.25"), eps, exportDir);
      exportFunction("log3", log3, new BigDecimal("0.25"), new BigDecimal("3"), new BigDecimal("0.25"), eps, exportDir);
      exportFunction("log5", log5, new BigDecimal("0.25"), new BigDecimal("3"), new BigDecimal("0.25"), eps, exportDir);
      exportFunction("log10", log10, new BigDecimal("0.25"), new BigDecimal("3"), new BigDecimal("0.25"), eps,
          exportDir);

      exportFunction("negative_branch", negativeBranch, new BigDecimal("-3"), new BigDecimal("-0.25"),
          new BigDecimal("0.25"), eps, exportDir);
      exportFunction("positive_branch", positiveBranch, new BigDecimal("0.25"), new BigDecimal("3"),
          new BigDecimal("0.25"), eps, exportDir);
      exportFunction("system", systemFunction, new BigDecimal("-3"), new BigDecimal("3"), new BigDecimal("0.25"), eps,
          exportDir);

      System.out.println("CSV export completed. Files are in: " + exportDir.toAbsolutePath());
    } catch (Exception e) {
      System.out.println("CSV export error: " + e.getMessage());
    }
  }

  private static void exportFunction(
      String fileName,
      MathFunction function,
      BigDecimal from,
      BigDecimal to,
      BigDecimal step,
      BigDecimal eps,
      Path exportDir) throws Exception {
    Path file = exportDir.resolve(fileName + ".csv");
    CsvExporter.export(function, from, to, step, eps, file);
    System.out.println("Exported: " + file);
  }

  private static void printValue(String label, MathFunction function, String x, BigDecimal eps) {
    try {
      BigDecimal result = function.calc(new BigDecimal(x), eps);
      System.out.println(label + " = " + result.toPlainString());
    } catch (Exception e) {
      System.out.println(label + " -> error: " + e.getMessage());
    }
  }
}
