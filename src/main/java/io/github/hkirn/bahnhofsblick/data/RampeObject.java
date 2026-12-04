package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class RampeObject extends ObjectTemplate {
  private int laengeCm;
  private int breiteCm;
  private double laengsneigungProzent;
  private double querneigungProzent;
  private String verbindungsfunktion;
  private String fotoRampe;
  private String fotoRichtung1;
  private String fotoRichtung2;

  public RampeObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.laengeCm = convertToInt(row.get("Laenge_cm"));
    this.breiteCm = convertToInt(row.get("Breite_cm"));
    this.laengsneigungProzent = convertToDouble(row.get("Laengsneigung_prozent"));
    this.querneigungProzent = convertToDouble(row.get("Querneigung_prozent"));
    this.verbindungsfunktion = convertToNull(row.get("Verbindungsfunktion"));
    this.fotoRampe = convertToNull(row.get("Rampe_Foto"));
    this.fotoRichtung1 = convertToNull(row.get("Richtung1_Foto"));
    this.fotoRichtung2 = convertToNull(row.get("Richtung2_Foto"));
    this.fotoToShow = this.fotoRampe;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Länge in cm", "" + this.laengeCm));
    info.add(new InfoObject("Breite in cm", "" + this.breiteCm));
    info.add(new InfoObject("Längsneigung %", "" + this.laengsneigungProzent));
    info.add(new InfoObject("Querneigung %", "" + this.querneigungProzent));
    info.add(new InfoObject("Verbindungsfunktion", "" + this.verbindungsfunktion));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Rampe", fotoRampe));
    link.add(new LinkObject("Foto Rampe in eine Richtung", fotoRichtung1));
    link.add(new LinkObject("Foto Rampe in andere Richtung", fotoRichtung2));
    return link;
  }

  public String getDescription() {
    return verbindungsfunktion;
  }
}
