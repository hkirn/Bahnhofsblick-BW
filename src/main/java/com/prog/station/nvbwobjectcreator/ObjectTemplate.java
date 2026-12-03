package com.prog.station.nvbwobjectcreator;

import com.prog.station.InfoObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import static com.prog.station.nvbwobjectcreator.StationManager.pseudoIdCounter;

public class ObjectTemplate {
  private String ID;
  private String HST_DHID;
  private String HST_Name;
  private String Datenquelle;
  private String Datenstatus;
  private double Longitude;
  private double Latitude;
  private String Koordinatenquelle;
  private String OSM_ID;
  protected String fotoToShow;

  /** Reads the columns that every NVBW object dataset has. */
  protected void setCommonVariables(CsvRow row) {
    this.ID = convertToNull(row.get("ID"));
    this.HST_DHID = convertToNull(row.get("HST_DHID"));
    this.HST_Name = convertToNull(row.get("HST_Name"));
    this.Datenquelle = convertToNull(row.get("Datenquelle"));
    this.Datenstatus = convertToNull(row.get("Datenstatus"));
    this.Longitude = convertToDouble(row.get("Longitude"));
    this.Latitude = convertToDouble(row.get("Latitude"));
    if (this.Longitude == 0 || this.Latitude == 0) {
      this.Longitude = 0;
      this.Latitude = 0;
    }
    this.Koordinatenquelle =
        convertToNull(row.get("Koordinatenqualität", "Koordinatenquelle"));
    this.OSM_ID = convertToNull(row.get("OSM_ID"));
  }

  protected ObservableList<InfoObject> getInfoTemplate() {
    ObservableList<InfoObject> info = FXCollections.observableArrayList();
    info.add(new InfoObject("ID", this.ID));
    info.add(new InfoObject("Name", HST_Name));
    info.add(new InfoObject("Datenquelle", Datenquelle));
    info.add(new InfoObject("Datenstatus", Datenstatus));
    info.add(new InfoObject("GPS-Position", convertToPosString(getPos())));
    info.add(new InfoObject("Koordinatenquelle", Koordinatenquelle));
    info.add(new InfoObject("OSM-ID", OSM_ID));
    return info;
  }

  public String getID() {
    return this.ID;
  }

  public String getHST_ID() {
    return this.HST_DHID;
  }

  public String getHST_Name() {
    return this.HST_Name;
  }

  public double[] getPos() {
    return new double[] {this.Latitude, this.Longitude};
  }

  public String getFotoToShow() {
    if (fotoToShow != null) {
      return fotoToShow;
    } else return getPosLink(getPos());
  }

  protected String getPosLink(double[] pos) {
    if (pos[0] == 0) {
      return null;
    } else {
      double posOffset = 0.001;
      return "https://www.openstreetmap.org/export/embed.html?bbox="
          + (pos[1] - posOffset)
          + ","
          + (pos[0] - posOffset)
          + ","
          + (pos[1] + posOffset)
          + ","
          + (pos[0] + posOffset)
          + "&layer=mapnik&marker="
          + pos[0]
          + ","
          + pos[1];
    }
  }

  protected boolean convertToBool(String stringToCovert) {
    if (stringToCovert == null) {
      return false;
    }
    String value = stringToCovert.trim().toLowerCase();
    return value.equals("ja") || value.equals("true");
  }

  protected String convertToNull(String stringToConvert) {
    if ((stringToConvert == null) || (stringToConvert.trim().equals(""))) {
      return null;
    } else {
      return stringToConvert;
    }
  }

  protected String boolToString(Boolean boolToConvert) {
    if (boolToConvert) {
      return "Ja";
    } else {
      return "Nein";
    }
  }

  protected double convertToDouble(String toConvert) {
    if (convertToNull(toConvert) == null) {
      return 0;
    }
    try {
      return Double.parseDouble(toConvert.trim().replace(",", "."));
    } catch (NumberFormatException e) {
      System.out.println("Kein Zahlenwert in Datensatz " + ID + ": " + toConvert);
      return 0;
    }
  }

  protected int convertToInt(String toConvert) {
    return (int) convertToDouble(toConvert);
  }

  protected String convertToPosString(double[] pos) {
    if (pos[0] == 0) {
      return null;
    } else return pos[0] + " : " + pos[1];
  }

  protected String[] getIdAsArray(String id) {
    String[] idStringArray = id.split(":");
    return idStringArray;
  }

  protected boolean isIdArrayStringValid(String[] idArrayToCheck) {
    if (idArrayToCheck.length < 5) {
      //System.out.println("zu kurz...");
      return false;
    }
    int tempId = 9999;
    try {
      tempId = Integer.parseInt(idArrayToCheck[4]);
    } catch (NumberFormatException e) {
      return true;
    }
    return tempId < 1000;
  }

  protected void fixIdIfWrong() {
    if (isIdArrayStringValid(getIdAsArray(this.ID)) == false) {
      String fixedId = this.ID + ":0:" + pseudoIdCounter;
      pseudoIdCounter++;
      this.ID = fixedId;
    }
  }
}
