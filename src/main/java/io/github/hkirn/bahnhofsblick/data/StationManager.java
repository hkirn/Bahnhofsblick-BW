package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.Instant;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

public class StationManager {
  private final ArrayList<HaltestelleObject> haltestelleList = new ArrayList<>();
  private final ArrayList<HaltesteigObject> haltesteigList = new ArrayList<>();
  private final ArrayList<AufzugObject> aufzugObjectList = new ArrayList<>();
  private final ArrayList<EngstelleObject> engstelleObjectList = new ArrayList<>();
  private final ArrayList<FahrkartenautomatObject> fahrkartenautomatObjects = new ArrayList<>();
  private final ArrayList<FahrradanlageObject> fahrradanlageObjects = new ArrayList<>();
  private final ArrayList<GleisquerungObject> gleisquerungObjects = new ArrayList<>();
  private final ArrayList<InformationsstelleObject> informationsstelleObjects = new ArrayList<>();
  private final ArrayList<LeihradanlageObject> leihradanlageObjects = new ArrayList<>();
  private final ArrayList<ParkplatzObject> parkplatzObjects = new ArrayList<>();
  private final ArrayList<RampeObject> rampeObjects = new ArrayList<>();
  private final ArrayList<RolltreppeObject> rolltreppeObjects = new ArrayList<>();
  private final ArrayList<StationsplanObject> stationsplanObjects = new ArrayList<>();
  private final ArrayList<TaxiObject> taxiObjects = new ArrayList<>();
  private final ArrayList<ToiletteObject> toiletteObjects = new ArrayList<>();
  private final ArrayList<BahnsteigelementObject> bahnsteigelementObjects = new ArrayList<>();
  private final ArrayList<TreppeObject> treppeObjects = new ArrayList<>();
  private final ArrayList<TuerObject> tuerObjects = new ArrayList<>();
  private final ArrayList<VerkaufsstelleObject> verkaufsstelleObjects = new ArrayList<>();
  private final ArrayList<WegObject> wegObjects = new ArrayList<>();
  private final Dataset kind;
  // all CSV files in one ZIP file; the single files are the fallback
  private final NvbwDataset dataset;
  public static int pseudoIdCounter;
  // newest Last-Modified date of the CSV files loaded so far (0 = unknown)
  private volatile long dataLastModified;
  // true if at least one file came from the local copy because the download failed
  private volatile boolean offline;

  /** Railway stations. */
  public StationManager() {
    this(Dataset.BAHNHOEFE);
  }

  /** Loads the stations of the dataset; the other files are loaded on first use. */
  public StationManager(Dataset kind) {
    this.kind = kind;
    this.dataset = new NvbwDataset(DatasetCache.createDefault(), kind.zipUrl(), kind.csvBaseUrl());
    pseudoIdCounter = 1000;
    createHaltestellen(readCsv("BFRK_Haltestelle.csv"));
  }

  public Dataset getDataset() {
    return kind;
  }

  public HaltestelleObject searchById(String id) {
    for (HaltestelleObject haltestelleObject : haltestelleList) {
      if (id.equals(haltestelleObject.getID())) {
        //System.out.println("Haltestelle found");
        return haltestelleObject;
      }
    }
    throw new NoSuchElementException("Haltestelle: " + id + " not found");
  }

  public HaltesteigObject searchHaltesteigById(String id) {
    for (HaltesteigObject haltesteigObject : haltesteigList) {
      if (id.equals(haltesteigObject.getID())) {
        return haltesteigObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public AufzugObject searchAufzugById(String id) {
    for (AufzugObject aufzugObject : aufzugObjectList) {
      if (id.equals(aufzugObject.getID())) {
        return aufzugObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public EngstelleObject searchEngstelleById(String id) {
    for (EngstelleObject engstelleObject : engstelleObjectList) {
      if (id.equals(engstelleObject.getID())) {
        return engstelleObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public FahrkartenautomatObject searchFahrkartenautomatById(String id) {
    for (FahrkartenautomatObject foundObject : fahrkartenautomatObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public FahrradanlageObject searchFahrradanlageById(String id) {
    for (FahrradanlageObject foundObject : fahrradanlageObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public GleisquerungObject searchGleisquerungById(String id) {
    for (GleisquerungObject foundObject : gleisquerungObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public InformationsstelleObject searchInformationsstelleById(String id) {
    for (InformationsstelleObject foundObject : informationsstelleObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public LeihradanlageObject searchLeihradanlageById(String id) {
    for (LeihradanlageObject foundObject : leihradanlageObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public ParkplatzObject searchParkplatzById(String id) {
    for (ParkplatzObject foundObject : parkplatzObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public RampeObject searchRampeById(String id) {
    for (RampeObject foundObject : rampeObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public RolltreppeObject searchRolltreppeById(String id) {
    for (RolltreppeObject foundObject : rolltreppeObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public StationsplanObject searchStationsplanById(String id) {
    for (StationsplanObject foundObject : stationsplanObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public TaxiObject searchTaxiById(String id) {
    for (TaxiObject foundObject : taxiObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public ToiletteObject searchToiletteById(String id) {
    for (ToiletteObject foundObject : toiletteObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public TreppeObject searchTreppeById(String id) {
    for (TreppeObject foundObject : treppeObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + " not found");
  }

  public TuerObject searchTuerById(String id) {
    for (TuerObject foundObject : tuerObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public VerkaufsstelleObject searchVerkaufsstelleById(String id) {
    for (VerkaufsstelleObject foundObject : verkaufsstelleObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public WegObject searchWegById(String id) {
    for (WegObject foundObject : wegObjects) {
      if (id.equals(foundObject.getID())) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  private void createHaltestellen(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      HaltestelleObject haltestelleObject = new HaltestelleObject(row);
      this.haltestelleList.add(haltestelleObject);
    }
  }

  private void createHaltesteig(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      HaltesteigObject haltesteigObject = new HaltesteigObject(row);
      this.haltesteigList.add(haltesteigObject);
    }
  }

  private void createAufzug(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      AufzugObject aufzugObject = new AufzugObject(row);
      this.aufzugObjectList.add(aufzugObject);
    }
  }

  private void createEngstelle(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      EngstelleObject engstelleObject = new EngstelleObject(row);
      this.engstelleObjectList.add(engstelleObject);
    }
  }

  private void createFahrkartenautomat(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      FahrkartenautomatObject createdObject = new FahrkartenautomatObject(row);
      this.fahrkartenautomatObjects.add(createdObject);
    }
  }

  private void createFahrradanlage(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      FahrradanlageObject createdObject = new FahrradanlageObject(row);
      this.fahrradanlageObjects.add(createdObject);
    }
  }

  private void createGleisquerung(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      GleisquerungObject createdObject = new GleisquerungObject(row);
      this.gleisquerungObjects.add(createdObject);
    }
  }

  private void createInformationsstelle(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      InformationsstelleObject createdObject = new InformationsstelleObject(row);
      this.informationsstelleObjects.add(createdObject);
    }
  }

  private void createLeihradanlage(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      LeihradanlageObject createdObject = new LeihradanlageObject(row);
      this.leihradanlageObjects.add(createdObject);
    }
  }

  private void createParkplatz(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      ParkplatzObject createdObject = new ParkplatzObject(row);
      this.parkplatzObjects.add(createdObject);
    }
  }

  private void createRampe(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      RampeObject createdObject = new RampeObject(row);
      this.rampeObjects.add(createdObject);
    }
  }

  private void createRollteppe(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      RolltreppeObject createdObject = new RolltreppeObject(row);
      this.rolltreppeObjects.add(createdObject);
    }
  }

  private void createStationsplan(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      StationsplanObject createdObject = new StationsplanObject(row);
      this.stationsplanObjects.add(createdObject);
    }
  }

  private void createTaxi(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      TaxiObject createdObject = new TaxiObject(row);
      this.taxiObjects.add(createdObject);
    }
  }

  private void createBahnsteigelement(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      this.bahnsteigelementObjects.add(new BahnsteigelementObject(row));
    }
  }

  private void createToilette(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      ToiletteObject createdObject = new ToiletteObject(row);
      this.toiletteObjects.add(createdObject);
    }
  }

  private void createTreppe(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      TreppeObject createdObject = new TreppeObject(row);
      this.treppeObjects.add(createdObject);
    }
  }

  private void createTuer(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      TuerObject createdObject = new TuerObject(row);
      this.tuerObjects.add(createdObject);
    }
  }

  private void createVerkaufsstelle(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      VerkaufsstelleObject createdObject = new VerkaufsstelleObject(row);
      this.verkaufsstelleObjects.add(createdObject);
    }
  }

  private void createWeg(ArrayList<CsvRow> list) {
    for (CsvRow row : list) {
      WegObject createdObject = new WegObject(row);
      this.wegObjects.add(createdObject);
    }
  }

  /** Platforms of a station; the Haltesteig file must have been loaded (getObjekteList). */
  public List<HaltesteigObject> getHaltesteige(String dhid) {
    return haltesteigList.stream().filter(o -> dhid.equals(o.getHST_ID())).collect(Collectors.toList());
  }

  /**
   * Elements along a platform (stop signs, sections, stairs, roof ...), ordered from the start of
   * the platform; loaded with the platforms (getObjekteList "Haltesteig"). A few elements in the
   * dataset name no platform: they are shown if the station has only this one platform and the
   * platform has no elements of its own.
   */
  public List<BahnsteigelementObject> getBahnsteigelemente(HaltesteigObject platform) {
    String station = platform.getHST_ID();
    List<BahnsteigelementObject> elements = bahnsteigelementObjects.stream()
        .filter(e -> platform.getID().equals(e.getSteigId()))
        .collect(Collectors.toList());
    boolean onlyPlatform = station != null
        && haltesteigList.stream().filter(o -> station.equals(o.getHST_ID())).count() == 1;
    if (elements.isEmpty() && onlyPlatform) {
      elements = bahnsteigelementObjects.stream()
          .filter(e -> e.getSteigId() == null && station.equals(e.getHST_ID()))
          .collect(Collectors.toList());
    }
    elements.sort(Comparator.comparingInt(BahnsteigelementObject::getNummer));
    return elements;
  }

  /** Toilets of a station; the Toilette file must have been loaded (getObjekteList). */
  public List<ToiletteObject> getToiletten(String dhid) {
    return toiletteObjects.stream().filter(o -> dhid.equals(o.getHST_ID())).collect(Collectors.toList());
  }

  public ObservableList<InfoObject> getHaltestelleList(String searchString) {
    ObservableList<InfoObject> info = FXCollections.observableArrayList();
    String search =
        searchString == null ? "" : searchString.replaceAll("\\p{C}", "").trim().toLowerCase();
    // several words narrow the search: "Lauffen Rathaus" finds the stop Rathaus in Lauffen
    String[] words = search.isEmpty() ? new String[0] : search.split("\\s+");
    for (HaltestelleObject foundObject : this.haltestelleList) {
      if (matchesAllWords(foundObject, search, words)) {
        info.add(new InfoObject(foundObject.getID(), foundObject.getHST_Name(),
            foundObject.getDistrict(), foundObject.getTown(), foundObject.getFotoStatus()));
      }
    }
    return info;
  }

  /**
   * True if the whole search text, or else each of its words, is found in the name, town, part
   * of town or district of the station.
   */
  static boolean matchesAllWords(HaltestelleObject station, String search, String[] words) {
    if (search.isEmpty() || matches(station, search)) {
      return true;
    }
    if (words.length < 2) {
      return false;
    }
    for (String word : words) {
      if (!matches(station, word)) {
        return false;
      }
    }
    return true;
  }

  private static boolean matches(HaltestelleObject station, String lowerCaseSearch) {
    return containsIgnoreCase(station.getTown(), lowerCaseSearch)
        || containsIgnoreCase(station.getOrtsteil(), lowerCaseSearch)
        || containsIgnoreCase(station.getHST_Name(), lowerCaseSearch)
        || containsIgnoreCase(station.getDistrict(), lowerCaseSearch);
  }

  private static boolean containsIgnoreCase(String text, String lowerCaseSearch) {
    return text != null && text.toLowerCase().contains(lowerCaseSearch);
  }

  public ObservableList<InfoObject> getObjekteList(String dhid, String type) {
    ObservableList<InfoObject> info = FXCollections.observableArrayList();
    switch (type) {
      case "Haltesteig" -> {
        if (haltesteigList.isEmpty()) {
          createHaltesteig(readCsv("BFRK_Haltesteig.csv"));
        }
        if (bahnsteigelementObjects.isEmpty()) {
          // shown with their platform, see getBahnsteigelemente
          createBahnsteigelement(readCsv("BFRK_Bahnsteigelement.csv"));
        }
        for (HaltesteigObject foundObject : this.haltesteigList) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Aufzug" -> {
        if (aufzugObjectList.isEmpty()) {
          createAufzug(readCsv("BFRK_Aufzug.csv"));
        }
        for (AufzugObject foundObject : this.aufzugObjectList) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Engstelle" -> {
        if (engstelleObjectList.isEmpty()) {
          createEngstelle(readCsv("BFRK_Engstelle.csv"));
        }
        for (EngstelleObject foundObject : this.engstelleObjectList) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Fahrkartenautomat" -> {
        if (fahrkartenautomatObjects.isEmpty()) {
          createFahrkartenautomat(readCsv("BFRK_Fahrkartenautomat.csv"));
        }
        for (FahrkartenautomatObject foundObject : this.fahrkartenautomatObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Fahrradanlage" -> {
        if (fahrradanlageObjects.isEmpty()) {
          createFahrradanlage(readCsv("BFRK_Fahrradanlage.csv"));
        }
        for (FahrradanlageObject foundObject : this.fahrradanlageObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Gleisquerung" -> {
        if (gleisquerungObjects.isEmpty()) {
          createGleisquerung(readCsv("BFRK_Gleisquerung.csv"));
        }
        for (GleisquerungObject foundObject : this.gleisquerungObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Informationsstelle" -> {
        if (informationsstelleObjects.isEmpty()) {
          createInformationsstelle(readCsv("BFRK_Informationsstelle.csv"));
        }
        for (InformationsstelleObject foundObject : this.informationsstelleObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Leihradanlage" -> {
        if (leihradanlageObjects.isEmpty()) {
          createLeihradanlage(readCsv("BFRK_Leihradanlage.csv"));
        }
        for (LeihradanlageObject foundObject : this.leihradanlageObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Parkplatz" -> {
        if (parkplatzObjects.isEmpty()) {
          createParkplatz(readCsv("BFRK_Parkplatz.csv"));
        }
        for (ParkplatzObject foundObject : this.parkplatzObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Rampe" -> {
        if (rampeObjects.isEmpty()) {
          createRampe(readCsv("BFRK_Rampe.csv"));
        }
        for (RampeObject foundObject : this.rampeObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Rolltreppe" -> {
        if (rolltreppeObjects.isEmpty()) {
          createRollteppe(readCsv("BFRK_Rolltreppe.csv"));
        }
        for (RolltreppeObject foundObject : this.rolltreppeObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Stationsplan" -> {
        if (stationsplanObjects.isEmpty()) {
          createStationsplan(readCsv("BFRK_Stationsplan.csv"));
        }
        for (StationsplanObject foundObject : this.stationsplanObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Taxi" -> {
        if (taxiObjects.isEmpty()) {
          createTaxi(readCsv("BFRK_Taxi.csv"));
        }
        for (TaxiObject foundObject : this.taxiObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Toilette" -> {
        if (toiletteObjects.isEmpty()) {
          createToilette(readCsv("BFRK_Toilette.csv"));
        }
        for (ToiletteObject foundObject : this.toiletteObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Treppe" -> {
        if (treppeObjects.isEmpty()) {
          createTreppe(readCsv("BFRK_Treppe.csv"));
        }
        for (TreppeObject foundObject : this.treppeObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Tuer" -> {
        if (tuerObjects.isEmpty()) {
          createTuer(readCsv("BFRK_Tuer.csv"));
        }
        for (TuerObject foundObject : this.tuerObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Verkaufsstelle" -> {
        if (verkaufsstelleObjects.isEmpty()) {
          createVerkaufsstelle(readCsv("BFRK_Verkaufsstelle.csv"));
        }
        for (VerkaufsstelleObject foundObject : this.verkaufsstelleObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Weg" -> {
        if (wegObjects.isEmpty()) {
          createWeg(readCsv("BFRK_Weg.csv"));
        }
        for (WegObject foundObject : this.wegObjects) {
          if (dhid.equals(foundObject.getHST_ID())) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      default -> {
        throw new IllegalArgumentException("Value not known: "+type);
      }
    }
    return info;
  }

  /** Reads a CSV file of the dataset, e.g. "BFRK_Aufzug.csv"; empty if it is not available. */
  private ArrayList<CsvRow> readCsv(String fileName) {
    if (!kind.hasFile(fileName)) {
      return new ArrayList<>();
    }
    try {
      DatasetCache.Result result = dataset.read(fileName);
      dataLastModified = Math.max(dataLastModified, result.lastModified());
      if (result.offline()) {
        offline = true;
      }
      return parseCsv(new ByteArrayInputStream(result.content()));
    } catch (IOException e) {
      System.out.println("Datensatz konnte nicht geladen werden: " + fileName);
      e.printStackTrace();
      return new ArrayList<>();
    }
  }

  /**
   * When the NVBW last changed the data: the newest Last-Modified date of the CSV files loaded so
   * far, or null if the server did not send one.
   */
  public Instant getDataLastModified() {
    long lastModified = dataLastModified;
    return lastModified > 0 ? Instant.ofEpochMilli(lastModified) : null;
  }

  /** True if saved data had to be used because the NVBW server could not be reached. */
  public boolean isOffline() {
    return offline;
  }

  /** Parses an NVBW CSV file: the first line is the header, blank lines are skipped. */
  static ArrayList<CsvRow> parseCsv(InputStream inputStream) throws IOException {
    ArrayList<CsvRow> rows = new ArrayList<>();
    Map<String, Integer> header = null;
    try (BufferedReader br =
        new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
      String line;
      while ((line = br.readLine()) != null) {
        if (header == null) {
          header = CsvRow.parseHeader(line);
        } else if (!line.isBlank()) {
          rows.add(CsvRow.parse(header, line));
        }
      }
    }
    return rows;
  }

  private InfoObject createInfoObject(String id, String text) {
    return new InfoObject(id, Objects.requireNonNullElse(text, "Objektbezeichnung fehlt in Datensatz"));
  }
}
