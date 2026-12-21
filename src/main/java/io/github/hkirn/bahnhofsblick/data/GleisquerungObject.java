package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class GleisquerungObject extends ObjectTemplate {
  private int breiteCm;
  private String verbindungsfunktion;
  private String fotoQuerung;
  private String fotoWeg1;
  private String fotoWeg2;

  public GleisquerungObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.breiteCm = convertToInt(row.get("Breite_cm"));
    this.verbindungsfunktion = convertToNull(row.get("Verbindungsfunktion"));
    this.fotoQuerung = convertToNull(row.get("Foto"));
    this.fotoWeg1 = convertToNull(row.get("Weg1_Foto"));
    this.fotoWeg2 = convertToNull(row.get("Weg2_Foto"));
    this.fotoToShow = this.fotoQuerung;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Funktion", verbindungsfunktion));
    info.add(new InfoObject("Breite in cm", "" + breiteCm));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMap", getPosLink(getPos())));
    link.add(new LinkObject("Foto Gleisquerung", fotoQuerung));
    link.add(new LinkObject("Foto Weg zur Gleisquerung 1", fotoWeg1));
    link.add(new LinkObject("Foto Weg zur Gleisquerung 2", fotoWeg2));
    return link;
  }

  public String getDescription() {
    return verbindungsfunktion;
  }
}
