package io.github.hkirn.bahnhofsblick.data;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Parses excerpts of the real NVBW datasets (src/test/resources) into the object classes. If NVBW
 * changes the CSV format again, these tests show which fields are affected.
 */
public class DatasetParsingTest {
  static {
    JUnitModuleAccess.ensureReadable();
  }

  private static final double DELTA = 1e-6;

  @BeforeEach
  public void resetPseudoIds() {
    StationManager.pseudoIdCounter = 1000;
  }

  private List<CsvRow> load(String fileName) throws IOException {
    try (InputStream in = getClass().getResourceAsStream(fileName)) {
      assertNotNull(in, "Testdatei fehlt: " + fileName);
      return StationManager.parseCsv(in);
    }
  }

  private static String info(List<InfoObject> infos, String type) {
    return infos.stream()
        .filter(i -> type.equals(i.getInfoType()))
        .findFirst()
        .orElseThrow(() -> new AssertionError("Info fehlt: " + type))
        .getInfo();
  }

  private static String link(List<LinkObject> links, String name) {
    return links.stream()
        .filter(l -> name.equals(l.getBezeichnung()))
        .findFirst()
        .orElseThrow(() -> new AssertionError("Link fehlt: " + name))
        .getLink();
  }

  @Test
  public void aufzugCurrentFormat() throws IOException {
    List<CsvRow> rows = load("Aufzug.csv");
    assertEquals(2, rows.size());

    AufzugObject aufzug = new AufzugObject(rows.get(0));
    assertEquals("INFRA-de:08125:31504-AUFZUG-1", aufzug.getID());
    assertEquals("de:08125:31504", aufzug.getHST_ID());
    assertEquals("Nord (Neckarsulm)", aufzug.getHST_Name());
    assertArrayEquals(new double[] {49.2021596, 9.2288334}, aufzug.getPos(), DELTA);
    assertEquals("Überführung mit Bahnsteig 1", aufzug.getDescription());

    List<InfoObject> infos = aufzug.getInfo();
    assertEquals("Validierte Daten", info(infos, "Datenstatus"));
    assertEquals("validierte-Position", info(infos, "Koordinatenquelle"));
    assertEquals("n8118248486", info(infos, "OSM-ID"));
    assertEquals("100", info(infos, "Türweite in cm"));
    assertEquals("93", info(infos, "Kabinenbreite in cm"));
    assertEquals("220", info(infos, "Kabinenlänge in cm"));

    List<LinkObject> links = aufzug.getLink();
    assertTrue(link(links, "Foto Aufzug").endsWith("267a590c-ea40-4505-98e0-28b5f0505612.jpg"));
    assertNull(link(links, "Foto Aufzug Ebene 3"));
    assertEquals("geo:49.2021596,9.2288334", link(links, "Objektposition OpenStreetMap"));
  }

  @Test
  public void objectWithoutPhotoShowsItsPosition() throws IOException {
    CsvRow row =
        CsvRow.parse(
            CsvRow.parseHeader("ID;HST_DHID;HST_Name;Longitude;Latitude"),
            "X-1;de:1;Test;9,5;48,25");
    assertEquals("geo:48.25,9.5", new AufzugObject(row).getFotoToShow());
  }

  @Test
  public void objectWithoutPhotoAndPositionHasNothingToShow() {
    CsvRow row = CsvRow.parse(CsvRow.parseHeader("ID;HST_DHID;HST_Name"), "X-1;de:1;Test");
    assertNull(new AufzugObject(row).getFotoToShow());
  }

  /** The dataset before the "Pseudoobjekt" column was added must give the same result. */
  @Test
  public void aufzugWithoutPseudoobjektColumnGivesSameValues() throws IOException {
    List<CsvRow> current = load("Aufzug.csv");
    List<CsvRow> old = load("Aufzug_ohne_Pseudoobjekt.csv");
    assertEquals(current.size(), old.size());

    for (int i = 0; i < current.size(); i++) {
      AufzugObject a = new AufzugObject(current.get(i));
      AufzugObject b = new AufzugObject(old.get(i));
      assertEquals(a.getID(), b.getID());
      assertArrayEquals(a.getPos(), b.getPos(), DELTA);
      List<InfoObject> infoA = a.getInfo();
      List<InfoObject> infoB = b.getInfo();
      for (int j = 0; j < infoA.size(); j++) {
        assertEquals(infoA.get(j).getInfo(), infoB.get(j).getInfo(), infoA.get(j).getInfoType());
      }
    }
  }

  @Test
  public void haltestelle() throws IOException {
    HaltestelleObject haltestelle = new HaltestelleObject(load("Haltestelle.csv").get(0));
    assertEquals("de:08126:11951", haltestelle.getID());
    assertEquals("Waldenburg Bahnhof", haltestelle.getHST_Name());
    assertArrayEquals(new double[] {49.2025622, 9.6585521}, haltestelle.getPos(), DELTA);
    // town from the dataset, district from the key in the id
    assertEquals("Waldenburg", haltestelle.getTown());
    assertEquals("Waldenburg (Württ)", haltestelle.getOrtsteil());
    assertEquals("Hohenlohekreis", haltestelle.getDistrict());

    List<InfoObject> infos = haltestelle.getInfo();
    assertEquals("Nein", info(infos, "Sitzplätze"));
    assertEquals("Nein", info(infos, "Defibrillator vorhanden"));
    assertEquals("Waldenburg", info(infos, "Gemeinde"));
    assertEquals("Waldenburg (Württ)", info(infos, "Ortsteil"));
    assertEquals("Hohenlohekreis", info(infos, "Landkreis"));
    assertTrue(
        link(haltestelle.getLink(), "Haltestelle Foto")
            .endsWith("2ef73185-1a2c-4ec5-9283-a8a133759bad.jpg"));
  }

  @Test
  public void haltesteig() throws IOException {
    HaltesteigObject steig = new HaltesteigObject(load("Haltesteig.csv").get(0));
    assertEquals("de:08126:11951:2:2", steig.getID());
    assertEquals("Waldenburg Bahnhof", steig.getDescription());

    List<InfoObject> infos = steig.getInfo();
    assertEquals("152.5", info(infos, "Steiglänge in m"));
    assertEquals("330", info(infos, "Steigbreite in cm"));
    assertEquals("0", info(infos, "Steighöhe in cm"));
    assertEquals("Ja", info(infos, "Fahrzielanzeiger"));
    assertNull(info(infos, "Position Fahrkartenautomat"));

    List<LinkObject> links = steig.getLink();
    assertTrue(
        link(links, "Foto Bahnsteig Richtung 1")
            .endsWith("b9b61c53-d24a-44ad-8769-1ac554ff64e6.jpg"));
    assertNull(link(links, "Foto Zuwegung 1"));
    assertNull(link(links, "Weiteres Foto 3"));
  }

  /** Toilette got a new column "SchluesselLokal_Foto" that must not shift the other photos. */
  @Test
  public void toilettePhotosAreNotShifted() throws IOException {
    ToiletteObject toilette = new ToiletteObject(load("Toilette.csv").get(0));
    assertEquals("Ja", info(toilette.getInfo(), "Eurokey"));

    List<LinkObject> links = toilette.getLink();
    assertTrue(link(links, "Foto Toilette").endsWith("042e2b00-fdef-4655-b771-b399896fd84f.jpg"));
    assertTrue(
        link(links, "Foto Öffnungszeiten").endsWith("902d8803-418f-4b86-8efa-f363a6f92e71.jpg"));
    assertTrue(
        link(links, "Foto Nutzungsbedingungen")
            .endsWith("17275c6d-63a3-432d-b664-6da061755760.jpg"));
    assertTrue(
        link(links, "Foto Umgebung 1").endsWith("1eece908-952c-4e63-9fb1-b17580f3ddb5.jpg"));
    assertTrue(
        link(links, "Foto Umgebung 2").endsWith("4a81bf57-4729-4d7e-b65f-3cfa168cd0f5.jpg"));
  }

  /** This line contains ';' inside quoted fields. */
  @Test
  public void parkplatzWithQuotedSemicolons() throws IOException {
    List<CsvRow> rows = load("Parkplatz.csv");
    assertEquals(1, rows.size());
    assertEquals("Mo-Fr 06:00-18:00; Sa 06:00-13:00", rows.get(0).get("OeffnungszeitenOSM"));

    ParkplatzObject parkplatz = new ParkplatzObject(rows.get(0));
    assertEquals("INFRA-de:08125:620-PARKPLATZ-2", parkplatz.getID());
    List<InfoObject> infos = parkplatz.getInfo();
    assertEquals("Park-and-Ride Parkplatz", info(infos, "Art"));
    assertEquals("103", info(infos, "Anzahl Stellplätze"));
    assertEquals("6", info(infos, "Anzahl Behindertenparkplätze"));
  }

  @Test
  public void invalidNumbersAndBooleansDoNotThrow() {
    CsvRow row =
        CsvRow.parse(
            CsvRow.parseHeader(
                "ID;HST_DHID;HST_Name;Datenquelle;Datenstatus;Longitude;Latitude;Tuerweite_cm"),
            "X-1;de:1;Test;NVBW;Validierte Daten;keine Zahl;;abc");
    AufzugObject aufzug = assertDoesNotThrow(() -> new AufzugObject(row));
    assertArrayEquals(new double[] {0, 0}, aufzug.getPos());
    assertEquals("0", info(aufzug.getInfo(), "Türweite in cm"));
    assertEquals("0", info(aufzug.getInfo(), "Kabinenbreite in cm"));
  }

  @Test
  public void bahnsteigelement() throws IOException {
    List<CsvRow> rows = load("Bahnsteigelement.csv");
    BahnsteigelementObject stairs = new BahnsteigelementObject(rows.get(3));
    // the station id is in column HST_ID here, not HST_DHID
    assertEquals("de:08125:1438", stairs.getHST_ID());
    assertEquals("de:08125:1438:3:2", stairs.getSteigId());
    assertEquals(4, stairs.getNummer());
    assertEquals("Treppenzugang (227,7 m)", stairs.getDescription());
    assertEquals("Am Bahnsteig, Nr. 4", stairs.getPlatformInfo().getInfoType());
    assertEquals("Treppenzugang (227,7 m)", stairs.getPlatformInfo().getInfo());
    assertEquals("Foto Nr. 4: Treppenzugang", stairs.getPlatformPhoto().getBezeichnung());
    assertTrue(stairs.getPlatformPhoto().getLink().endsWith(".jpg"));

    BahnsteigelementObject start = new BahnsteigelementObject(rows.get(0));
    assertEquals("Bahnsteiganfang (0 m)", start.getDescription());
  }


  @Test
  public void stationSearchWithSeveralWords() throws IOException {
    HaltestelleObject station = new HaltestelleObject(load("Haltestelle.csv").get(0));
    assertTrue(StationManager.matchesAllWords(station, "waldenburg bahnhof",
        new String[] {"waldenburg", "bahnhof"}));
    // words in different fields: name and district
    assertTrue(StationManager.matchesAllWords(station, "bahnhof hohenlohe",
        new String[] {"bahnhof", "hohenlohe"}));
    assertTrue(!StationManager.matchesAllWords(station, "bahnhof heilbronn",
        new String[] {"bahnhof", "heilbronn"}));
  }

  @Test
  public void platformLinksUseTheWordsOfTheDataset() throws IOException {
    HaltesteigObject steig = new HaltesteigObject(load("Haltesteig.csv").get(0));
    List<String> rail = steig.getLink(Dataset.BAHNHOEFE).stream()
        .map(LinkObject::getBezeichnung).toList();
    List<String> bus = steig.getLink(Dataset.HALTESTELLEN).stream()
        .map(LinkObject::getBezeichnung).toList();
    assertTrue(rail.contains("Bahnsteigposition OpenStreetMap"));
    assertTrue(rail.contains("Foto Bahnsteig Richtung 1"));
    assertTrue(bus.contains("Steigposition OpenStreetMap"));
    assertTrue(bus.contains("Foto Steig Richtung 1"));
    assertTrue(bus.contains("Foto Haltestellenmast (H-Schild)"));
  }
}
