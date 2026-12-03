package com.prog.station.nvbwobjectcreator;

import com.prog.station.InfoObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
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
  private final ArrayList<TreppeObject> treppeObjects = new ArrayList<>();
  private final ArrayList<TuerObject> tuerObjects = new ArrayList<>();
  private final ArrayList<VerkaufsstelleObject> verkaufsstelleObjects = new ArrayList<>();
  private final ArrayList<WegObject> wegObjects = new ArrayList<>();
  private final String urlNvbw = "https://www.nvbw.de/fileadmin/user_upload/service/open_data/haltestellen/SPNV/";
  public static int pseudoIdCounter;

  public StationManager() {
    pseudoIdCounter = 1000;
    createHaltestellen(readCsv(urlNvbw + "BFRK_Haltestelle.csv"));
    HaltestelleDataAdder haltesteigDataAdder = new HaltestelleDataAdder(haltestelleList);
    haltesteigDataAdder.addInformation();
  }

  public HaltestelleObject searchById(String id) {
    for (HaltestelleObject haltestelleObject : haltestelleList) {
      if (haltestelleObject.getID().equals(id)) {
        //System.out.println("Haltestelle found");
        return haltestelleObject;
      }
    }
    throw new NoSuchElementException("Haltestelle: " + id + " not found");
  }

  public HaltesteigObject searchHaltesteigById(String id) {
    for (HaltesteigObject haltesteigObject : haltesteigList) {
      if (haltesteigObject.getID().equals(id)) {
        return haltesteigObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public AufzugObject searchAufzugById(String id) {
    for (AufzugObject aufzugObject : aufzugObjectList) {
      if (aufzugObject.getID().equals(id)) {
        return aufzugObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public EngstelleObject searchEngstelleById(String id) {
    for (EngstelleObject engstelleObject : engstelleObjectList) {
      if (engstelleObject.getID().equals(id)) {
        return engstelleObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public FahrkartenautomatObject searchFahrkartenautomatById(String id) {
    for (FahrkartenautomatObject foundObject : fahrkartenautomatObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public FahrradanlageObject searchFahrradanlageById(String id) {
    for (FahrradanlageObject foundObject : fahrradanlageObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public GleisquerungObject searchGleisquerungById(String id) {
    for (GleisquerungObject foundObject : gleisquerungObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public InformationsstelleObject searchInformationsstelleById(String id) {
    for (InformationsstelleObject foundObject : informationsstelleObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public LeihradanlageObject searchLeihradanlageById(String id) {
    for (LeihradanlageObject foundObject : leihradanlageObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public ParkplatzObject searchParkplatzById(String id) {
    for (ParkplatzObject foundObject : parkplatzObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public RampeObject searchRampeById(String id) {
    for (RampeObject foundObject : rampeObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public RolltreppeObject searchRolltreppeById(String id) {
    for (RolltreppeObject foundObject : rolltreppeObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public StationsplanObject searchStationsplanById(String id) {
    for (StationsplanObject foundObject : stationsplanObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public TaxiObject searchTaxiById(String id) {
    for (TaxiObject foundObject : taxiObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public ToiletteObject searchToiletteById(String id) {
    for (ToiletteObject foundObject : toiletteObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public TreppeObject searchTreppeById(String id) {
    for (TreppeObject foundObject : treppeObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + " not found");
  }

  public TuerObject searchTuerById(String id) {
    for (TuerObject foundObject : tuerObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public VerkaufsstelleObject searchVerkaufsstelleById(String id) {
    for (VerkaufsstelleObject foundObject : verkaufsstelleObjects) {
      if (foundObject.getID().equals(id)) {
        return foundObject;
      }
    }
    throw new NoSuchElementException("Object: " + id + "not found");
  }

  public WegObject searchWegById(String id) {
    for (WegObject foundObject : wegObjects) {
      if (foundObject.getID().equals(id)) {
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

  public ObservableList<InfoObject> getHaltestelleList(String searchString) {
    ObservableList<InfoObject> info = FXCollections.observableArrayList();
    if (searchString==null){
    for (HaltestelleObject foundObject : this.haltestelleList) {
      info.add(new InfoObject(foundObject.getID(), foundObject.getHST_Name(),
              foundObject.getDistrict(),foundObject.getTown(),foundObject.getFotoStatus()));
    }}
    else if (searchString!=null){
      searchString = searchString.replaceAll("\\p{C}", "").toLowerCase();
      for (HaltestelleObject foundObject : this.haltestelleList) {
      if ((foundObject.getTown().toLowerCase().matches(searchString+"(.*)"))||
              (foundObject.getTown().toLowerCase().matches("(.*)"+searchString+"(.*)")) ||
              (foundObject.getHST_Name().toLowerCase().matches(searchString+"(.*)"))||
        (foundObject.getHST_Name().toLowerCase().matches("(.*)"+searchString+"(.*)"))){
        info.add(new InfoObject(foundObject.getID(), foundObject.getHST_Name(),
                foundObject.getDistrict(),foundObject.getTown(), foundObject.getFotoStatus()));
    }}}
    return info;
  }

  public ObservableList<InfoObject> getObjekteList(String dhid, String type) {
    ObservableList<InfoObject> info = FXCollections.observableArrayList();
    switch (type) {
      case "Haltesteig" -> {
        if (haltesteigList.isEmpty()) {
          createHaltesteig(readCsv(urlNvbw + "BFRK_Haltesteig.csv"));
        }
        for (HaltesteigObject foundObject : this.haltesteigList) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Aufzug" -> {
        if (aufzugObjectList.isEmpty()) {
          createAufzug(readCsv(urlNvbw + "BFRK_Aufzug.csv"));
        }
        for (AufzugObject foundObject : this.aufzugObjectList) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Engstelle" -> {
        if (engstelleObjectList.isEmpty()) {
          createEngstelle(readCsv(urlNvbw + "BFRK_Engstelle.csv"));
        }
        for (EngstelleObject foundObject : this.engstelleObjectList) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Fahrkartenautomat" -> {
        if (fahrkartenautomatObjects.isEmpty()) {
          createFahrkartenautomat(readCsv(urlNvbw + "BFRK_Fahrkartenautomat.csv"));
        }
        for (FahrkartenautomatObject foundObject : this.fahrkartenautomatObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Fahrradanlage" -> {
        if (fahrradanlageObjects.isEmpty()) {
          createFahrradanlage(readCsv(urlNvbw + "BFRK_Fahrradanlage.csv"));
        }
        for (FahrradanlageObject foundObject : this.fahrradanlageObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Gleisquerung" -> {
        if (gleisquerungObjects.isEmpty()) {
          createGleisquerung(readCsv(urlNvbw + "BFRK_Gleisquerung.csv"));
        }
        for (GleisquerungObject foundObject : this.gleisquerungObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Informationsstelle" -> {
        if (informationsstelleObjects.isEmpty()) {
          createInformationsstelle(readCsv(urlNvbw + "BFRK_Informationsstelle.csv"));
        }
        for (InformationsstelleObject foundObject : this.informationsstelleObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Leihradanlage" -> {
        if (leihradanlageObjects.isEmpty()) {
          createLeihradanlage(readCsv(urlNvbw + "BFRK_Leihradanlage.csv"));
        }
        for (LeihradanlageObject foundObject : this.leihradanlageObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Parkplatz" -> {
        if (parkplatzObjects.isEmpty()) {
          createParkplatz(readCsv(urlNvbw + "BFRK_Parkplatz.csv"));
        }
        for (ParkplatzObject foundObject : this.parkplatzObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Rampe" -> {
        if (rampeObjects.isEmpty()) {
          createRampe(readCsv(urlNvbw + "BFRK_Rampe.csv"));
        }
        for (RampeObject foundObject : this.rampeObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Rolltreppe" -> {
        if (rolltreppeObjects.isEmpty()) {
          createRollteppe(readCsv(urlNvbw + "BFRK_Rolltreppe.csv"));
        }
        for (RolltreppeObject foundObject : this.rolltreppeObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Stationsplan" -> {
        if (stationsplanObjects.isEmpty()) {
          createStationsplan(readCsv(urlNvbw + "BFRK_Stationsplan.csv"));
        }
        for (StationsplanObject foundObject : this.stationsplanObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Taxi" -> {
        if (taxiObjects.isEmpty()) {
          createTaxi(readCsv(urlNvbw + "BFRK_Taxi.csv"));
        }
        for (TaxiObject foundObject : this.taxiObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Toilette" -> {
        if (toiletteObjects.isEmpty()) {
          createToilette(readCsv(urlNvbw + "BFRK_Toilette.csv"));
        }
        for (ToiletteObject foundObject : this.toiletteObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Treppe" -> {
        if (treppeObjects.isEmpty()) {
          createTreppe(readCsv(urlNvbw + "BFRK_Treppe.csv"));
        }
        for (TreppeObject foundObject : this.treppeObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Tuer" -> {
        if (tuerObjects.isEmpty()) {
          createTuer(readCsv(urlNvbw + "BFRK_Tuer.csv"));
        }
        for (TuerObject foundObject : this.tuerObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Verkaufsstelle" -> {
        if (verkaufsstelleObjects.isEmpty()) {
          createVerkaufsstelle(readCsv(urlNvbw + "BFRK_Verkaufsstelle.csv"));
        }
        for (VerkaufsstelleObject foundObject : this.verkaufsstelleObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
            info.add(createInfoObject(foundObject.getID(), foundObject.getDescription()));
          }
        }
      }
      case "Weg" -> {
        if (wegObjects.isEmpty()) {
          createWeg(readCsv(urlNvbw + "BFRK_Weg.csv"));
        }
        for (WegObject foundObject : this.wegObjects) {
          if (foundObject.getHST_ID().equals(dhid)) {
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

  private ArrayList<CsvRow> readCsv(String url) {
    ArrayList<CsvRow> listToReturn = new ArrayList<>();
    Map<String, Integer> header = null;
    URLConnection nvbwConnect = null;
    try {
      URL nvbw = new URL(url);
      nvbwConnect = nvbw.openConnection();
    } catch (MalformedURLException e) {
      e.printStackTrace();
      System.out.println("URL malformed");
    } catch (IOException e) {
      e.printStackTrace();
      System.out.println("loading problems");
    }
    try {
      assert nvbwConnect != null;
      try (BufferedReader br =
          new BufferedReader(
              new InputStreamReader(nvbwConnect.getInputStream(), StandardCharsets.UTF_8))) {
        String line;
        while ((line = br.readLine()) != null) {
          if (header == null) {
            header = CsvRow.parseHeader(line);
          } else if (!line.isBlank()) {
            listToReturn.add(CsvRow.parse(header, line));
          }
        }
      }
    } catch (FileNotFoundException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }
    return listToReturn;
  }

  private InfoObject createInfoObject(String id, String text) {
    return new InfoObject(id, Objects.requireNonNullElse(text, "Objektbezeichnung fehlt in Datensatz"));
  }
}
