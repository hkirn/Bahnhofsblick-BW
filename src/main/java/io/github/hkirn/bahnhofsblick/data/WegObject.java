package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class WegObject extends ObjectTemplate {
  private String wegart;
  private int laengeCm;
  private int breiteCm;
  private double laengsneigung;
  private double querneigung;
  private int hoehe;
  private boolean beleuchtet;
  private String ueberdacht;
  private String verbindungsfunktion;
  private String foto;
  private String fotoRichtung1;
  private String fotoRichtung2;

  public WegObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.wegart = convertToNull(row.get("Wegart"));
    this.laengeCm = convertToInt(row.get("Laenge_cm"));
    this.breiteCm = convertToInt(row.get("Breite_cm"));
    this.laengsneigung = convertToDouble(row.get("Laengsneigung_Prozent"));
    this.querneigung = convertToDouble(row.get("Querneigung_Prozent"));
    this.hoehe = convertToInt(row.get("lichteHöhe_cm"));
    this.beleuchtet = convertToBool(row.get("beleuchtet"));
    this.ueberdacht = convertToNull(row.get("überdacht"));
    this.verbindungsfunktion = convertToNull(row.get("Verbindungsfunktion"));
    this.foto = convertToNull(row.get("Foto"));
    this.fotoRichtung1 = convertToNull(row.get("Richtung1_Foto"));
    this.fotoRichtung2 = convertToNull(row.get("Richtung2_Foto"));
    this.fotoToShow = this.foto;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Wegart", this.wegart));
    info.add(new InfoObject("Länge in cm", "" + this.laengeCm));
    info.add(new InfoObject("Länge in m", "" + (this.laengeCm / 100)));
    info.add(new InfoObject("Breite in cm", "" + this.breiteCm));
    info.add(new InfoObject("Längsneigung %", "" + this.laengsneigung));
    info.add(new InfoObject("Querneigung %", "" + this.querneigung));
    info.add(new InfoObject("Höhe in cm", "" + this.hoehe));
    info.add(new InfoObject("Beleuchtet", boolToString(this.beleuchtet)));
    info.add(new InfoObject("Überdacht", ""+(this.ueberdacht)));
    info.add(new InfoObject("Verbindungsfunktion", this.verbindungsfunktion));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Weg", this.foto));
    link.add(new LinkObject("Foto in Richtung 1", this.fotoRichtung1));
    link.add(new LinkObject("Foto in Richtung 2", this.fotoRichtung2));
    return link;
  }

  public String getDescription() {
    return wegart + " - " + verbindungsfunktion;
  }
}
