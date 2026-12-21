package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class StationSummaryTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  private static CsvRow row(String header, String line) {
    return CsvRow.parse(CsvRow.parseHeader(header), line);
  }

  private static HaltesteigObject platform(String id, String height) {
    return new HaltesteigObject(row("ID;HST_DHID;Steighoehe_cm", id + ";de:1;" + height));
  }

  private static ToiletteObject toilet(String wheelchair) {
    return new ToiletteObject(row("ID;HST_DHID;rollstuhltauglich", "T;de:1;" + wheelchair));
  }

  @Test
  public void platformHeightsAreListedOnceAndSorted() {
    assertEquals("3 Bahnsteige, Höhe 55 und 76 cm", StationSummary.platformLine(
        List.of(platform("A", "76"), platform("B", "55"), platform("C", "76"))));
    assertEquals("1 Bahnsteig", StationSummary.platformLine(List.of(platform("A", ""))));
    assertEquals("Bahnsteige: keine Angaben", StationSummary.platformLine(List.of()));
  }

  @Test
  public void levelChangeCountsUseSingularAndPlural() {
    assertEquals("Höhe überwinden: 1 Aufzug, 2 Rampen, 3 Treppen",
        StationSummary.levelChangeLine(Map.of("Aufzug", 1, "Rampe", 2, "Treppe", 3, "Rolltreppe", 0)));
    assertEquals("Höhe überwinden: keine Aufzüge, Rampen oder Treppen erfasst",
        StationSummary.levelChangeLine(Map.of()));
  }

  @Test
  public void joinGerman() {
    assertEquals("38, 55 und 76", StationSummary.joinGerman(List.of("38", "55", "76")));
    assertEquals("55", StationSummary.joinGerman(List.of("55")));
  }

  @Test
  public void summaryOfStation() {
    HaltestelleObject station = new HaltestelleObject(row(
        "ID;HST_Name;Ansagen_vorhanden;Fahrplananzeigetafel_akustisch;InduktiveHöranlage",
        "de:1;Testbahnhof;ja;nein;nein"));
    List<String> lines = StationSummary.lines(station, List.of(platform("A", "55")),
        List.of(toilet("nein"), toilet("ja")), Map.of("Aufzug", 2));
    assertEquals(List.of(
        "1 Bahnsteig, Höhe 55 cm",
        "Höhe überwinden: 2 Aufzüge",
        "Toiletten: 2, davon rollstuhlgerecht",
        "Ansagen: ja  ·  Anzeigetafel akustisch: nein  ·  Induktive Höranlage: nein"), lines);
  }
}
