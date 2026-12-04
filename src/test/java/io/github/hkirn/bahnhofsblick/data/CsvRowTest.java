package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Map;
import org.junit.jupiter.api.Test;

public class CsvRowTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  private static CsvRow row(String header, String line) {
    return CsvRow.parse(CsvRow.parseHeader(header), line);
  }

  @Test
  public void looksUpValuesByColumnName() {
    CsvRow row = row("ID;Name;Wert", "1;Aufzug;42");
    assertEquals("1", row.get("ID"));
    assertEquals("Aufzug", row.get("Name"));
    assertEquals("42", row.get("Wert"));
  }

  @Test
  public void unknownColumnReturnsNull() {
    assertNull(row("ID;Name", "1;Aufzug").get("GibtEsNicht"));
  }

  @Test
  public void missingTrailingValuesReturnNull() {
    CsvRow row = row("A;B;C", "1");
    assertEquals("1", row.get("A"));
    assertNull(row.get("B"));
    assertNull(row.get("C"));
  }

  @Test
  public void emptyTrailingFieldsAreKept() {
    CsvRow row = row("A;B;C", "1;;");
    assertEquals("", row.get("B"));
    assertEquals("", row.get("C"));
  }

  @Test
  public void firstExistingAlternativeNameWins() {
    CsvRow row = row("ID;Koordinatenquelle", "1;OSM");
    assertEquals("OSM", row.get("Koordinatenqualität", "Koordinatenquelle"));
  }

  @Test
  public void stripsByteOrderMarkAndWhitespaceFromHeader() {
    Map<String, Integer> header = CsvRow.parseHeader("\uFEFFID; Name \r");
    assertEquals(0, header.get("ID"));
    assertEquals(1, header.get("Name"));
  }

  @Test
  public void semicolonInsideQuotesDoesNotSplit() {
    assertArrayEquals(
        new String[] {"1", "Mo-Fr 06:00-18:00; Sa 06:00-13:00", "x"},
        CsvRow.split("1;\"Mo-Fr 06:00-18:00; Sa 06:00-13:00\";x"));
  }

  @Test
  public void doubledQuotesInsideQuotedFieldBecomeOneQuote() {
    assertArrayEquals(
        new String[] {"Bahnhof \"Nord\"", "2"}, CsvRow.split("\"Bahnhof \"\"Nord\"\"\";2"));
  }

  @Test
  public void carriageReturnIsRemoved() {
    assertArrayEquals(new String[] {"1", "2"}, CsvRow.split("1;2\r"));
  }
}
