package org.example.csv;

import java.io.BufferedWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;

import org.example.func.MathFunction;

public final class CsvExporter {

  private CsvExporter() {
  }

  public static void export(
      MathFunction function,
      BigDecimal from,
      BigDecimal to,
      BigDecimal step,
      BigDecimal eps,
      Path file) throws IOException {

    if (step.compareTo(BigDecimal.ZERO) <= 0) {
      throw new IllegalArgumentException("Step must be > 0");
    }

    try (BufferedWriter writer = Files.newBufferedWriter(file)) {
      writer.write("x;result");
      writer.newLine();

      for (BigDecimal x = from; x.compareTo(to) <= 0; x = x.add(step)) {
        writer.write(x.toPlainString());
        writer.write(";");

        try {
          BigDecimal result = function.calc(x, eps);
          writer.write(result.toPlainString());
        } catch (Exception e) {
          writer.write("ERROR: " + e.getMessage());
        }

        writer.newLine();
      }
    }
  }
}
