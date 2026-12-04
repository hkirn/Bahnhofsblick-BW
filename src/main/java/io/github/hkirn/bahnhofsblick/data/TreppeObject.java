package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class TreppeObject extends ObjectTemplate {
  private int anzahlStufen;
  private int hoeheStufen;
  private boolean handlaufLinks;
  private boolean handlaufRechts;
  private boolean handlaufMittig;
  private boolean fahrradrinne;
  private String verbindungsfunktion;
  private String foto;

  public TreppeObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  private void setVariables(CsvRow row) {
    this.anzahlStufen = convertToInt(row.get("AnzahlStufen"));
    this.hoeheStufen = convertToInt(row.get("Stufenhoehe_cm"));
    this.handlaufLinks = convertToBool(row.get("Handlauf_links"));
    this.handlaufRechts = convertToBool(row.get("Handlauf_rechts"));
    this.handlaufMittig = convertToBool(row.get("Handlauf_mittig"));
    this.fahrradrinne = convertToBool(row.get("Fahrradrille"));
    this.verbindungsfunktion = convertToNull(row.get("Verbindungsfunktion"));
    this.foto = convertToNull(row.get("Treppe_Foto"));
    this.fotoToShow = this.foto;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Anzahl Stufen", "" + this.anzahlStufen));
    info.add(new InfoObject("Höhe Stufen", "" + this.hoeheStufen));
    info.add(new InfoObject("Handlauf links", boolToString(this.handlaufLinks)));
    info.add(new InfoObject("Handlauf rechts", boolToString(this.handlaufRechts)));
    info.add(new InfoObject("Handlauf mittig", boolToString(this.handlaufMittig)));
    info.add(new InfoObject("Fahrradrinne", boolToString(this.fahrradrinne)));
    info.add(new InfoObject("Verbindungsfunktion", this.verbindungsfunktion));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Treppe", this.foto));
    return link;
  }

  public String getDescription() {
    return this.verbindungsfunktion;
  }
}
