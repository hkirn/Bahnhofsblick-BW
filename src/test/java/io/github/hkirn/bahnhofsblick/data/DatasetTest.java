package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

public class DatasetTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  @Test
  public void urlsAndFiles() {
    assertTrue(Dataset.BAHNHOEFE.zipUrl().endsWith("/BFRK-Barrierefreiheit_an_BW_Bahnhoefen.zip"));
    assertTrue(Dataset.HALTESTELLEN.zipUrl().endsWith("/BFRK_Barrierefreiheit_an_BW-Haltestellen.zip"));
    assertTrue(Dataset.HALTESTELLEN.csvBaseUrl().endsWith("/OEPNV/"));
    assertTrue(Dataset.BAHNHOEFE.hasFile("BFRK_Rolltreppe.csv"));
    assertFalse(Dataset.HALTESTELLEN.hasFile("BFRK_Rolltreppe.csv"));
    assertTrue(Dataset.HALTESTELLEN.hasFile("BFRK_Aufzug.csv"));
  }

  @Test
  public void namesForSettings() {
    assertEquals(Dataset.HALTESTELLEN, Dataset.fromName("HALTESTELLEN"));
    assertEquals(Dataset.BAHNHOEFE, Dataset.fromName("unbekannt"));
    assertEquals(Dataset.BAHNHOEFE, Dataset.fromName(null));
  }

  @Test
  public void summaryUsesTheWordsOfTheDataset() {
    assertEquals("Steige: keine Angaben",
        StationSummary.platformLine(Dataset.HALTESTELLEN, List.of()));
    assertEquals("Bahnsteige: keine Angaben",
        StationSummary.platformLine(Dataset.BAHNHOEFE, List.of()));
  }
}
