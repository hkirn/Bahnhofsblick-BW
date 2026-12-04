package io.github.hkirn.bahnhofsblick.data;

import io.github.hkirn.bahnhofsblick.model.InfoObject;
import io.github.hkirn.bahnhofsblick.model.LinkObject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class FahrradanlageObject extends ObjectTemplate {
  private String anlagentyp;
  private int stellplatzzahl;
  private boolean ueberdacht;
  private boolean beleuchtet;
  private boolean kostenpflichtig;
  private String notizKostenpflichtig;
  private boolean wegZurAnlageAnfahrbar;
  private String notizen;
  private String fotoAnlage;
  private String fotoWegzurAnlage;
  private String fotoHindernissZufahrt;
  private String fotoBesonderheiten;

  public FahrradanlageObject(CsvRow row) {
    setCommonVariables(row);
    setVariables(row);
    //System.out.println(this + "angelegt");
  }

  public String getDescription() {
    return anlagentyp;
  }

  private void setVariables(CsvRow row) {
    this.anlagentyp = convertToNull(row.get("Anlagentyp"));
    this.stellplatzzahl = convertToInt(row.get("Stellplatzanzahl"));
    this.ueberdacht = convertToBool(row.get("ueberdacht"));
    this.beleuchtet = convertToBool(row.get("beleuchtet"));
    this.kostenpflichtig = convertToBool(row.get("kostenpflichtig"));
    this.notizKostenpflichtig = convertToNull(row.get("Notiz_kostenpflichtig"));
    this.wegZurAnlageAnfahrbar = convertToBool(row.get("WegZurAnlage_anfahrbar"));
    this.notizen = convertToNull(row.get("Notizen"));
    this.fotoAnlage = convertToNull(row.get("Anlage_Foto"));
    this.fotoWegzurAnlage = convertToNull(row.get("WegzurAnlage_Foto"));
    this.fotoHindernissZufahrt = convertToNull(row.get("Hinderniszufahrt_Foto"));
    this.fotoBesonderheiten = convertToNull(row.get("Besonderheiten_Foto"));
    this.fotoToShow = this.fotoAnlage;
  }

  public ObservableList<InfoObject> getInfo() {
    ObservableList<InfoObject> info = getInfoTemplate();
    info.add(new InfoObject("Anzahl Stellplätze", "" + stellplatzzahl));
    info.add(new InfoObject("Anlagentyp", this.anlagentyp));
    info.add(new InfoObject("Überdacht", boolToString(ueberdacht)));
    info.add(new InfoObject("Beleuchtet", boolToString(beleuchtet)));
    info.add(new InfoObject("Kostenpflichtig", boolToString(kostenpflichtig)));
    info.add(new InfoObject("Notiz kostenpflichtig", notizKostenpflichtig));
    info.add(new InfoObject("Weg zu Anlage anfahrbar", boolToString(wegZurAnlageAnfahrbar)));
    info.add(new InfoObject("Notizen", notizen));
    return info;
  }

  public ObservableList<LinkObject> getLink() {
    ObservableList<LinkObject> link = FXCollections.observableArrayList();
    link.add(new LinkObject("Objektposition OpenStreetMaps", getPosLink(getPos())));
    link.add(new LinkObject("Foto Anlage", fotoAnlage));
    link.add(new LinkObject("Weg zur Anlage", fotoWegzurAnlage));
    link.add(new LinkObject("Foto Hinderniss Zufahrt", fotoHindernissZufahrt));
    link.add(new LinkObject("Foto Besonderheiten", fotoBesonderheiten));
    return link;
  }
}
