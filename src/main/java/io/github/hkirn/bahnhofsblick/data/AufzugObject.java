package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class AufzugObject extends ObjectTemplate {
  private int tuerweiteInCm;
  private int kabinenbreiteInCm;
  private int kabinenlaengeInCm;
  private String verbindungsfunktion;
  private String fotoAufzug;
  private String fotoAufzugId;
  private String fotoStoerungskontakt;
  private String fotoEbene1;
  private String fotoEbene2;
  private String fotoEbene3;

  public AufzugObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.tuerweiteInCm = convertToInt(row.get("Tuerweite_cm"));
    this.kabinenbreiteInCm = convertToInt(row.get("Kabinenbreite_cm"));
    this.kabinenlaengeInCm = convertToInt(row.get("Kabinenlaenge_cm"));
    this.verbindungsfunktion = convertToNull(row.get("Verbindungsfunktion"));
    this.fotoAufzug = convertToNull(row.get("Aufzug_Foto"));
    this.fotoAufzugId = convertToNull(row.get("Aufzug_ID_Foto"));
    this.fotoStoerungskontakt = convertToNull(row.get("Aufzug_Stoerungkontakt_Foto"));
    this.fotoEbene1 = convertToNull(row.get("Aufzug_Ebene1_Foto"));
    this.fotoEbene2 = convertToNull(row.get("Aufzug_Ebene2_Foto"));
    this.fotoEbene3 = convertToNull(row.get("Aufzug_Ebene3_Foto"));
    this.fotoToShow = this.fotoAufzug;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Türweite in cm", "" + this.tuerweiteInCm));
    info.add(new InfoObject("Kabinenbreite in cm", "" + this.kabinenbreiteInCm));
    info.add(new InfoObject("Kabinenlaenge in cm", "" + this.kabinenlaengeInCm));
    info.add(new InfoObject("Verbindungsfunktion", this.verbindungsfunktion));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Aufzug", fotoAufzug));
    link.add(new LinkObject("Foto Aufzug-Id", fotoAufzugId));
    link.add(new LinkObject("Foto Störungskontaktdaten", fotoStoerungskontakt));
    link.add(new LinkObject("Foto Aufzug Ebene 1", fotoEbene1));
    link.add(new LinkObject("Foto Aufzug Ebene 2", fotoEbene2));
    link.add(new LinkObject("Foto Aufzug Ebene 3", fotoEbene3));
    return link;
  }

  public String getDescription() {
    return verbindungsfunktion;
  }
}
