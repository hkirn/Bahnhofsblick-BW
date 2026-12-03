package com.prog.station.nvbwobjectcreator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * One data line of an NVBW CSV file. Values are looked up by the column name from the header
 * line, so additional or reordered columns in a new dataset version do not break parsing.
 */
public class CsvRow {
  private final Map<String, Integer> columnIndex;
  private final String[] values;

  private CsvRow(Map<String, Integer> columnIndex, String[] values) {
    this.columnIndex = columnIndex;
    this.values = values;
  }

  /**
   * Returns the value of the first of the given columns that exists in the dataset, or null if
   * none of them exists or the line has no value for it. Several names allow for columns that
   * were renamed between dataset versions.
   */
  public String get(String... columnNames) {
    for (String name : columnNames) {
      Integer index = columnIndex.get(name);
      if (index != null) {
        return index < values.length ? values[index] : null;
      }
    }
    return null;
  }

  public static Map<String, Integer> parseHeader(String headerLine) {
    Map<String, Integer> index = new HashMap<>();
    String[] names = split(headerLine);
    for (int i = 0; i < names.length; i++) {
      String name = names[i].replace("\uFEFF", "").trim();
      index.putIfAbsent(name, i);
    }
    return index;
  }

  public static CsvRow parse(Map<String, Integer> columnIndex, String line) {
    return new CsvRow(columnIndex, split(line));
  }

  /** Splits a line at ';', keeping separators inside double-quoted fields. */
  static String[] split(String line) {
    List<String> fields = new ArrayList<>();
    StringBuilder current = new StringBuilder();
    boolean inQuotes = false;
    for (int i = 0; i < line.length(); i++) {
      char c = line.charAt(i);
      if (c == '"') {
        if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
          current.append('"');
          i++;
        } else {
          inQuotes = !inQuotes;
        }
      } else if (c == ';' && !inQuotes) {
        fields.add(current.toString());
        current.setLength(0);
      } else if (c != '\r') {
        current.append(c);
      }
    }
    fields.add(current.toString());
    return fields.toArray(new String[0]);
  }
}
